package com.example.cgpacalculator_api.controller;

import com.example.cgpacalculator_api.DTO.CgpaDto;
import com.example.cgpacalculator_api.DTO.SubjectDto;
import com.example.cgpacalculator_api.model.Subject;
import com.example.cgpacalculator_api.service.CgpaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class CgpaController {

    private final CgpaService cgpaService;

    public CgpaController(CgpaService cgpaService) {
        this.cgpaService = cgpaService;
    }

    @GetMapping("/subjects")
    public List<SubjectDto> getSubject(
            @RequestParam String department,
            @RequestParam int year,
            @RequestParam int semester) {

        return cgpaService.getAllSubjects(department, year, semester);
    }

    @PostMapping("/cgpa/calculate")
    public double calculateCgpa(@RequestBody CgpaDto cgpaDto) {
        return cgpaService.calculateCgpa(cgpaDto);
    }
}




//@CrossOrigin(origins = "http://localhost:5173")
//@RestController
//public class CgpaController {
//
//    private final CgpaService cgpaService;
//
//    public CgpaController(CgpaService cgpaService) {
//        this.cgpaService = cgpaService;
//    }
//
//    @GetMapping("/subjects")
//    public List<SubjectDto> getSubject(@RequestParam String department,
//                                       @RequestParam int year,
//                                       @RequestParam int semester){
//
//        return cgpaService.getAllSubjects(department,year,semester);
//
//    }
//
//    @PostMapping("/cgpa/calculate")
//    public double claculateCgpa(@RequestBody CgpaDto cgpaDto){
//        return cgpaService.calculateCgpa(cgpaDto);
//    }
//}
