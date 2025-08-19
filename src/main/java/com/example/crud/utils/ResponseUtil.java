package com.example.crud.utils;

import com.fasterxml.jackson.databind.util.JSONPObject;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

@Service
public class ResponseUtil {

    public String changeResponse(ResponseEntity res){

        JSONArray jsonArray= new JSONArray();

        JSONObject response =new JSONObject();
        int status= res.getStatusCode().value();
        response.put("status",status);
        if(status==200) {
            response.put("data", res.getBody());
            response.put("success", true);
        }
        else {
            response.put("error", res.getBody());
            response.put("success", false);
        }
        jsonArray.put(response);
        return jsonArray.toString();
    }
}
