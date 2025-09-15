package com.sih.project.services;


import com.sih.project.entities.BinInfo;
import com.sih.project.repositories.BinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Component
public class BinService {
    @Autowired
    private BinRepository binRepository;

    public void registerBin(BinInfo bin){
       binRepository.save(bin);
    }
    @Transactional
    public BinInfo updateFillLevel(Long id, Double fillLevel){
       BinInfo bin=binRepository.findById(id)
               .orElseThrow(()->new RuntimeException("Bin Not Found with bin id : "+id));
       bin.setFillLevel(fillLevel);
       bin.setStatus(fillLevel>80 ? "FUll":"NEEDS_COLLECTION");
       return bin;
    }

    public String getBinStatus(Long id){
        return binRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Bin Not Found with bin id : "+id))
                .getStatus();
    }





}
