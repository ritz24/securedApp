package com.example.crud.controller;

import com.example.crud.model.CRUDModel;
import com.example.crud.service.CRUDService;
import com.example.crud.service.KeyCloakIntegration;
import com.example.crud.utils.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restAPI")
public class CRUDController {

    @Autowired
    private CRUDService crudService;

    @Autowired
    private ResponseUtil responseUtil;

    @Autowired
    private KeyCloakIntegration keyCloakIntegration;

    @PostMapping("/users")
    public String saveDetails(@RequestHeader String token, @RequestBody CRUDModel data){
        try {
            boolean isValidToken = keyCloakIntegration.validate(token);
            if (!isValidToken)
                throw new Exception("INVALID_TOKEN");
                ResponseEntity responseEntity = crudService.savePersonDetails(data);
                return responseUtil.changeResponse(responseEntity);

        }
        catch (Exception e){
            return responseUtil.changeResponse(new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR));
        }


    }

    @GetMapping("/user/{username}")
    public String getUsers(@PathVariable("username") String username){
        try {
            ResponseEntity responseEntity = crudService.getPersonDetails(username);
            return responseUtil.changeResponse(responseEntity);
        }
        catch (Exception e){
            return responseUtil.changeResponse(new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR));
        }


    }

    @GetMapping("/users")
    public String getAllUser(){
        try {
            ResponseEntity responseEntity = crudService.getAllDetails();
            return responseUtil.changeResponse(responseEntity);
        }
        catch (Exception e){
            return responseUtil.changeResponse(new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR));
        }


    }

    @PutMapping("/user/{userId}")
    public String getUsers(@PathVariable("userId") String userId,
                           @RequestParam(value = "username",required = false) String username,
                           @RequestParam(value = "email",required = false) String email,
                           @RequestParam(value = "location",required = false) String location,
                           @RequestParam(value = "contact",required = false) String contact,
                           @RequestParam(value = "age",required = false) String age
    ){
        try {
            ResponseEntity responseEntity = crudService.updateDetails(userId,username,email,location,contact,age);
            return responseUtil.changeResponse(responseEntity);
        }
        catch (Exception e){
            return responseUtil.changeResponse(new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR));
        }


    }

    @DeleteMapping("/user/{userId}")
    public String deleteUser(@PathVariable("userId") String userId){
        try {
            ResponseEntity responseEntity = crudService.deletePersonDetails(userId);
            return responseUtil.changeResponse(responseEntity);
        }
        catch (Exception e){
            return responseUtil.changeResponse(new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR));
        }


    }


}
