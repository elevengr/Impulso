package com.nunes.Impulso.repository;

import com.nunes.Impulso.domain.neural_model.NeuralModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NeuralModelRepository extends JpaRepository <NeuralModel, UUID> {
}
