package com.example.crud.repository;

import com.example.crud.model.CRUDModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CRUDRepository extends MongoRepository<CRUDModel,String> {

    @Query("{username:?0}")
    Optional<CRUDModel> findByUserName(String username);

}
