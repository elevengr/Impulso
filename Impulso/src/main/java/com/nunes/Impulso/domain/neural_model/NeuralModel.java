package com.nunes.Impulso.domain.neural_model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.util.UUID;

@Table(name = "neural_model_ledger")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NeuralModel {

    @Id
    @GeneratedValue
    private UUID id;

    private String version;

    //@Convert(converter = DoubleMatrixConvert.class)
    @JdbcTypeCode(SqlTypes.JSON)
    private double[][] weightsIH;

    //@Convert(converter = DoubleMatrixConvert.class)
    @JdbcTypeCode(SqlTypes.JSON)
    private double[][] weightsHO;

    //@Convert(converter = DoubleArrayConvert.class)
    @JdbcTypeCode(SqlTypes.JSON)
    private double[] biasesH;

    //@Convert(converter = DoubleArrayConvert.class)
    @JdbcTypeCode(SqlTypes.JSON)
    private double[] biasesO;

    private Timestamp createdAt;
    private boolean isActive;
}