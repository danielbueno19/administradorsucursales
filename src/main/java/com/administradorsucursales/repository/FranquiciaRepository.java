package com.administradorsucursales.repository;

import com.administradorsucursales.model.Franquicia;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface FranquiciaRepository extends ReactiveMongoRepository<Franquicia, String> {
}
