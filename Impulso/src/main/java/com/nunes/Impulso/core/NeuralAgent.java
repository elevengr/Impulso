package com.nunes.Impulso.core;

import com.nunes.Impulso.domain.neural_model.NeuralModel;
import com.nunes.Impulso.repository.NeuralModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.sql.Timestamp;
import java.util.Arrays;

@Service
public class NeuralAgent {
    private double [][] weightsIH;
    private double [][] weightsHO;
    private double [] biasH;
    private double [] biasO;
    private final double [] hiddenLearning;
    private String version;

    @Autowired
    private NeuralModelRepository neuralModelRepository;

    public NeuralAgent() {
        this.weightsIH = new double[6][10];
        this.weightsHO = new double[10][5];
        this.biasH = new double[10];
        this.biasO = new double[5];
        this.hiddenLearning = new double[10];
        this.version = "";
    }

    public double[] startAgent (double[] input) {
        double[] result = new double[0];

        try {
            loadFromDataBase();
            result = predict(input);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        return result;
    }

    public void startLean (double[] inputs, double[] targets) {
        functionLearn(inputs, targets);
        System.out.println("Inputs: " + Arrays.toString(inputs));
        System.out.println("Targets: " + Arrays.toString(targets));
        System.out.println("weightsI after: " + Arrays.deepToString(weightsIH));
        System.out.println("weightsHO after: " + Arrays.deepToString(weightsHO));
    }

    public void loadFromDataBase () {
        NeuralModel neuralModel = neuralModelRepository.findAll()
                .stream()
                .filter(NeuralModel::isActive)
                .findFirst()
                .orElse(null);

        if (neuralModel == null) {
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 10; j ++) {
                    weightsIH[i][j] = Math.random();
                }
            }

            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 5; j++) {
                    weightsHO[i][j] = Math.random();
                }
            }

            for (int i = 0; i < 10; i ++) {
                biasH[i] = Math.random();
            }

            for (int i = 0; i < 5; i++) {
                biasO[i] = Math.random();
            }
        } else {
            weightsIH = neuralModel.getWeightsIH();
            weightsHO = neuralModel.getWeightsHO();
            biasH = neuralModel.getBiasesH();
            biasO = neuralModel.getBiasesO();
            version = neuralModel.getVersion();
        }
    }

    public void saveToDataBase () {
        NeuralModel neuralModel = new NeuralModel();

        neuralModelRepository.findAll().forEach(m -> {
            if (m.isActive()) {
                m.setActive(false);
                neuralModelRepository.save(m);
            }
        });

        if (version == null || version.trim().isEmpty()) {
            version = "0.0";
        }

        double numericVersion = Double.parseDouble(version) + 0.1;
        String newVersion = String.format("%.1f", numericVersion).replace(",", ".");

        System.out.println("Nova versão gerada: " + newVersion);

        neuralModel.setVersion(newVersion);
        neuralModel.setWeightsIH(weightsIH);
        neuralModel.setWeightsHO(weightsHO);
        neuralModel.setBiasesH(biasH);
        neuralModel.setBiasesO(biasO);
        neuralModel.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        neuralModel.setActive(true);

        neuralModelRepository.save(neuralModel);
    }

//    private void saveToBinaryFile (double[][] weights, double[] biases,String version) throws IOException {
//
//        String fileName = "neural_model-v" + version + ".bin";
//
//        try (DataOutputStream dos = new DataOutputStream(
//                new BufferedOutputStream(
//                        new FileOutputStream(fileName)
//                )
//        )) {
//            dos.writeUTF(version);
//
//            dos.writeInt(weights.length);
//            dos.writeInt(weights[0].length);
//
//            for (double[] row : weights) {
//                for (double val : row) {
//                    dos.writeDouble(val);
//                }
//            }
//
//            dos.writeInt(biases.length);
//
//            for (double bias : biases) {
//                dos.writeDouble(bias);
//            }
//        }
//
//    }
//
//    private void loadFromBinaryFile (String version) throws IOException {
//        try (DataInputStream dis = new DataInputStream(
//            new BufferedInputStream(
//                    new FileInputStream("neural_model.bin")
//            )
//        )) {
//            int rowsIH = dis.readInt();
//            int colsIH = dis.readInt();
//
//            for (int i = 0; i < rowsIH; i++) {
//                for (int j = 0; j < colsIH; j++) {
//                    weightsIH[i][j] = dis.readDouble();
//                }
//            }
//
//            int biasHLength = dis.readInt();
//
//            for (int i = 0; i < biasHLength; i++) {
//                biasH[i] = dis.readDouble();
//            }
//        }
//    }

    private void functionLearn (double[] inputs, double[] targets) {
        double[] distanceTargetOutput = new double[5];
        double[] distanceTargetHidden = new double[10];
        double learningRate = 0.01;
        double[] predictResult = predict(inputs);

        for (int i = 0; i < 5; i++) {
            distanceTargetOutput[i] = targets[i] - predictResult[i];
        }

        for (int i = 0; i < 10; i++) {
            if (hiddenLearning[i] <= 0.0) continue;
            for (int j = 0; j < 5; j++) {
                distanceTargetHidden[i] += distanceTargetOutput[j] * weightsHO[i][j];
            }
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                if (hiddenLearning[i] <= 0.0) continue;

                double adjustedWeight = learningRate * distanceTargetOutput[j] * hiddenLearning[i];
                weightsHO[i][j] += adjustedWeight;
            }
        }

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                if (hiddenLearning[j] <= 0.0) continue;

                double adjustedWeight = learningRate * distanceTargetHidden[j] * inputs[i];
                weightsIH[i][j] += adjustedWeight;
            }
        }

        System.out.println("Distance Target Output: " + Arrays.toString(distanceTargetOutput));
        System.out.println("Distance Target Hidden: " + Arrays.toString(distanceTargetHidden));
        System.out.println("Predict Result: " + Arrays.toString(predictResult));
        System.out.println("Hidden Learning: " + Arrays.toString(hiddenLearning));
        System.out.println("Weights IH: " + Arrays.deepToString(weightsIH));
        System.out.println("Weights HO: " + Arrays.deepToString(weightsHO));
        System.out.println("learningRate" + learningRate);
    }

    private double[] predict(double[] inputs) {

        // Layer Hidden
        double[] hidden = new double[10];
        for (int i = 0; i < 10; i++) {
            double soma = biasH[i];
            for (int j = 0; j < 6; j++) {
                soma += inputs[j] * weightsIH[j][i];
            }

            System.out.println("Hidden: " + soma);

            hidden[i] = Math.max(0.0, soma);
            hiddenLearning[i] = hidden[i];
        }

        // Layer Output
        double[] outputs = new double[5];
        for (int i = 0; i < 5; i++) {
            double soma = biasO[i];
            for (int j = 0; j < 10; j++) {
                soma += hidden[j] * weightsHO[j][i];
            }

            outputs[i] = soma;
        }
        double[] result = softmax(outputs);
        System.out.println("Result: " + Arrays.toString(result));
        return result;
    }

    private double[] softmax (double[] z) {
        double[] result = new double[z.length];
        double sum = 0.0;
        for (double val : z) { sum += Math.exp(val); }
        for (int i = 0; i < z.length; i++) {
            result[i] = Math.exp(z[i]) / sum;
        }
        return result;
    }
}
