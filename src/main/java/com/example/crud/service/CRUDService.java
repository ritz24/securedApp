package com.example.crud.service;

import com.example.crud.model.CRUDModel;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


public interface CRUDService {

   ResponseEntity savePersonDetails(CRUDModel data);
   ResponseEntity getPersonDetails(String username);
   ResponseEntity getAllDetails();
   ResponseEntity updateDetails(String userId, String username, String email, String location, String contact, String age) ;
   ResponseEntity deletePersonDetails(String userId);
   }
