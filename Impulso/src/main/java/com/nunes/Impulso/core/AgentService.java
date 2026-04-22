package com.nunes.Impulso.core;

import com.nunes.Impulso.domain.goal.GoalFeature;
import com.nunes.Impulso.exeptions.busines.user.UserNotFound;
import com.nunes.Impulso.repository.GoalFeatureRepository;
import com.nunes.Impulso.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AgentService {

    @Autowired
    private NeuralAgent neuralAgent;

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private GoalFeatureRepository goalFeatureRepository;

    public String processAction (UUID userId) {
        GoalFeature goalFeature = goalFeatureRepository.findByUserId(userId);

        if (goalFeature == null) {
            throw new UserNotFound("User not found");
        }

        double[] inputs = new double[6];

        inputs[0] = goalFeature.getDifficulty();
        inputs[1] = Math.min(1.0, goalFeature.getEmaFailure());
        inputs[2] = goalFeature.getEmaConsistency();
        inputs[3] = goalFeature.getEmaEnergy();
        inputs[4] = goalFeature.getSuccessRate();
        inputs[5] = Math.min(1.0, goalFeature.getEmaCurrentStreak());

        double[] predictResult = neuralAgent.startAgent(inputs);

        for (int i = 0; i < 5; i++) {
            if (predictResult[i] >= 1.0) {
                switch (i) {
                    case 0 :
                        goalFeature.setLastInterventionType("Enthusiastic Celebration");
                        break;
                    case 1 :
                        goalFeature.setLastInterventionType("Gentle Nudge");
                        break;
                    case 2 :
                        goalFeature.setLastInterventionType("Aggressive Challenge");
                        break;
                    case 3 :
                        goalFeature.setLastInterventionType("Empathic Support");
                        break;
                    case 4 :
                        goalFeature.setLastInterventionType("Quiet Mode");
                        break;
                }
            }
        }

        return null;
    }

    public void processLearn () {
        double[][] inputsTrain = {
                // --- Perfil: Estrela (Variações) ---
                {0.95, 0.9, 1.0, 0.0, 0.95, 0.05}, // Super constante
                {0.88, 0.8, 0.9, 0.1, 0.85, 0.15}, // Estrela com leve oscilação
                {1.0, 0.95, 0.98, 0.0, 1.0, 0.0},  // Usuário perfeito
                {0.85, 0.75, 0.9, 0.12, 0.8, 0.2}, // Estrela "humana"

                // --- Perfil: Oscilante (Variações) ---
                {0.3, 0.5, 0.4, 0.5, 0.4, 0.6},    // Oscilante tentando subir
                {0.4, 0.3, 0.6, 0.4, 0.3, 0.4},    // Oscilante com energia baixa
                {0.5, 0.6, 0.3, 0.5, 0.5, 0.7},    // Oscilante com horários irregulares
                {0.25, 0.45, 0.55, 0.55, 0.4, 0.5},// Oscilante clássico

                // --- Perfil: Procrastinador/Intervenção (Variações) ---
                {0.05, 0.1, 0.1, 0.9, 0.05, 0.95}, // Desistência iminente
                {0.15, 0.3, 0.2, 0.7, 0.2, 0.8},   // Procrastinador com raros picos
                {0.2, 0.1, 0.4, 0.85, 0.1, 0.7},   // Perfil muito apático
                {0.1, 0.05, 0.05, 0.95, 0.0, 1.0}, // Inativo total

                // --- Perfil: Recuperação (Tendência positiva - Apoio/Desafio) ---
                {0.6, 0.7, 0.75, 0.3, 0.6, 0.2},   // Melhorando a constância
                {0.55, 0.65, 0.8, 0.35, 0.5, 0.1}, // Focado em voltar à rotina
                {0.7, 0.8, 0.7, 0.2, 0.7, 0.3},    // Quase virando Estrela

                // --- Perfil: Sinal de Alerta (Tendência negativa - Lembrete/Apoio) ---
                {0.7, 0.6, 0.5, 0.4, 0.6, 0.4},    // Começando a falhar
                {0.65, 0.5, 0.45, 0.45, 0.5, 0.5}, // Queda de energia visível
                {0.5, 0.4, 0.3, 0.6, 0.4, 0.8},    // Mudança brusca de horário

                // --- Perfil: Platô (Frequente, mas baixa energia - Desafio) ---
                {0.8, 0.4, 0.8, 0.2, 0.8, 0.2},    // No automático, precisa de desafio
                {0.75, 0.35, 0.85, 0.25, 0.75, 0.1} // Robótico, baixa vibração
        };

        double[][] targetsTrain = {
                {1.0, 0.0, 0.0, 0.0, 0.0}, // Celebração (Estrela)
                {1.0, 0.0, 0.0, 0.0, 0.0}, // Celebração (Estrela)
                {1.0, 0.0, 0.0, 0.0, 0.0}, // Celebração (Estrela)
                {1.0, 0.0, 0.0, 0.0, 0.0}, // Celebração (Estrela)

                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Oscilante)
                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Oscilante)
                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Oscilante)
                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Oscilante)

                {0.0, 0.0, 0.0, 0.0, 1.0}, // Intervenção (Procrastinador)
                {0.0, 0.0, 0.0, 0.0, 1.0}, // Intervenção (Procrastinador)
                {0.0, 0.0, 0.0, 0.0, 1.0}, // Intervenção (Procrastinador)
                {0.0, 0.0, 0.0, 0.0, 1.0}, // Intervenção (Procrastinador)

                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Recuperação)
                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Recuperação)
                {0.0, 0.0, 1.0, 0.0, 0.0}, // Desafio (Quase Estrela)

                {0.0, 0.0, 0.0, 1.0, 0.0}, // Lembrete (Sinal de Alerta)
                {0.0, 1.0, 0.0, 0.0, 0.0}, // Apoio (Sinal de Alerta)
                {0.0, 0.0, 0.0, 1.0, 0.0}, // Lembrete (Sinal de Alerta)

                {0.0, 0.0, 1.0, 0.0, 0.0}, // Desafio (Platô)
                {0.0, 0.0, 1.0, 0.0, 0.0}  // Desafio (Platô)
        };

        neuralAgent.loadFromDataBase();

        for (int epoch = 0; epoch <= 1500; epoch++) {
            System.out.println("Epoch: " + epoch);
            for (int i = 0; i < inputsTrain.length; i++) {
                neuralAgent.startLean(inputsTrain[i], targetsTrain[i]);
            }
        }

        neuralAgent.saveToDataBase();
    }
}
