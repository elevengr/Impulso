package com.nunes.Impulso.domain.neural_model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import tools.jackson.databind.ObjectMapper;

@Converter
public class DoubleMatrixConvert implements AttributeConverter<double[][], String> {
    private ObjectMapper objectMapper;

    public DoubleMatrixConvert (ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public String convertToDatabaseColumn (double[][] attributes) {
        try {
            return objectMapper.writeValueAsString(attributes);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public double[][] convertToEntityAttribute (String dbData) {
        try {
            return objectMapper.readValue(dbData, double[][].class);
        } catch (Exception e) {
            return null;
        }
    }
}
