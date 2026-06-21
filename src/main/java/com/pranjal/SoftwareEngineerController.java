package com.pranjal;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/softwareeng")
public class SoftwareEngineerController {
    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping("/print")
    public List<SoftwareEngineer> print(){
        return softwareEngineerService.getAllSoftwareEngineers();
    }

    @PostMapping("/print")
    public void addNewSoftwareEng(@RequestBody SoftwareEngineer softwareEngineer){
        softwareEngineerService.insertNewEng(softwareEngineer);
    }
    @GetMapping("{id}")
    public SoftwareEngineer getEngineerById(@PathVariable Integer id){
        return softwareEngineerService.getEngineerById(id);
    }
}
