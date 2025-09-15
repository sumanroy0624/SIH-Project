package com.sih.project.controllers;


import com.sih.project.entities.BinInfo;
import com.sih.project.services.BinService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/bins")
public class SmartBinController {
    @Autowired
    private BinService binService;
    @PostMapping("/register")
    public ResponseEntity<?>registerBins(@RequestBody BinInfo bin){
        binService.registerBin(bin);
        return new ResponseEntity<>("Bin registered successfully", HttpStatus.CREATED);
    }

    @PutMapping("/fill-level")
    public ResponseEntity<?>updateFillLevel(@RequestBody BinInfo bin){
        try{
            return ResponseEntity.ok(binService.updateFillLevel(bin.getBinId(),bin.getFillLevel()));
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/status/{binId}")
    public ResponseEntity<?> getBinStatus(@PathVariable Long binId){
        try {
            return ResponseEntity.ok(binService.getBinStatus(binId));
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(e.getMessage(),e.getStatusCode());
        }

    }
}
