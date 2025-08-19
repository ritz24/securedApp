package com.example.crud.service;

import com.example.crud.configuration.Commons;
import com.example.crud.model.CRUDModel;
import com.example.crud.repository.CRUDRepository;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class CRUDServiceImplementation implements CRUDService {

    @Autowired
    private CRUDRepository crudRepository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    Logger log = LoggerFactory.getLogger(CRUDServiceImplementation.class);
    
    public ResponseEntity savePersonDetails(CRUDModel data) {
        try {
            String user = data.getUsername();
            Optional<CRUDModel> crudModel = crudRepository.findByUserName(user);
            if (crudModel.isPresent()) {
                log.info("adding user failed since user already exists");
                return new ResponseEntity<>("username already exists.", HttpStatus.FOUND);
            }
            crudRepository.save(data);
            log.info("User is created Successfully");
            kafkaTemplate.send(Commons.topicName,"user: " +data.getUsername()+"is saved successfully");

            return new ResponseEntity("User is created Successfully", HttpStatus.OK);

        } catch (Exception exception) {
            log.error("internal server error");
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity getPersonDetails(String username) {
        try {
            Optional<CRUDModel> crudModel = crudRepository.findByUserName(username);
            if (crudModel.isEmpty()) {
                log.info("finding user failed since user does not exists");
                return new ResponseEntity<>("username does not exists.", HttpStatus.NOT_FOUND);
            }
            JSONObject object = new JSONObject(crudModel.get());
            log.info("get user details for username: "+username+ object);

            return new ResponseEntity(object, HttpStatus.OK);

        } catch (Exception exception) {
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity getAllDetails() {
        try {
            List<CRUDModel> crudModel = crudRepository.findAll();
            if (crudModel.size() == 0) {
                log.info("finding user failed since user does not exists");
                return new ResponseEntity<>("No user in the database", HttpStatus.NOT_FOUND);

            }
            log.info("get user details for all users: "+crudModel);
            return new ResponseEntity(crudModel, HttpStatus.OK);

        } catch (Exception exception) {
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity updateDetails(String userId, String username, String email, String location, String contact, String age) {
        try {
            Optional<CRUDModel> crudModel = crudRepository.findById(userId);
            if (crudModel.isEmpty()) {
                log.info("finding user failed since user does not exists");
                return new ResponseEntity<>("No user in the database", HttpStatus.NOT_FOUND);

            }
            if(username!=null)
                crudModel.get().setUsername(username);
            if(email!=null)
                crudModel.get().setEmailId(email);
            if(location!=null)
                crudModel.get().setLocation(location);
            if(contact!=null)
                crudModel.get().setContact(contact);
            if(age!=null)
                crudModel.get().setAge(Integer.parseInt(age));
            log.info("update user details for user ");
            crudRepository.save(crudModel.get());
            log.info("user details updated for username: "+crudModel.get().getUsername());
            kafkaTemplate.send(Commons.topicName,"user details updated successfully");
            return new ResponseEntity("user details updated successfully", HttpStatus.OK);

        } catch (Exception exception) {
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @Override
    public ResponseEntity deletePersonDetails(String userId) {
        try {
            Optional<CRUDModel> crudModel = crudRepository.findById(userId);
            if (crudModel.isEmpty()) {
                log.info("finding user failed since user does not exists");
                return new ResponseEntity<>("user does not exists.", HttpStatus.NOT_FOUND);
            }
            crudRepository.deleteById(userId);
            log.info("user details for username: "+crudModel.get().getUsername()+" is deleted");
            kafkaTemplate.send(Commons.topicName,"user details for username: "+crudModel.get().getUsername()+" is deleted successfully");
            return new ResponseEntity("user details for username: "+crudModel.get().getUsername()+" is deleted successfully", HttpStatus.OK);

        } catch (Exception exception) {
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}