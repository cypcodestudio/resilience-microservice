package com.cypcode.resilience_microservice.service;

import com.cypcode.resilience_microservice.configuration.IBackEndFeignClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ResilientServiceImpl {

    @Autowired
    private IBackEndFeignClient backEndFeignClient;

    public String create(){
        try{
            ResponseEntity<String> response = backEndFeignClient.create();
            if(response.getStatusCode().is2xxSuccessful()){
                return response.getBody();
            }
        }catch (Exception e){
            log.error("Create failed: {}", e.getMessage());
        }
        return null;
    }

    public String read(){
        try{
            ResponseEntity<String> response = backEndFeignClient.read();
            if(response.getStatusCode().is2xxSuccessful()){
                return response.getBody();
            }
        }catch (Exception e){
            log.error("Read failed: {}", e.getMessage());
        }
        return null;
    }
}
