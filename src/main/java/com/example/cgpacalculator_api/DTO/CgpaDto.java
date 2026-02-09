package com.example.cgpacalculator_api.DTO;

import java.util.List;

public record CgpaDto(
        String departmentName, int year, int semester, List<GradeDto> grades
){
    public CgpaDto(String departmentName, int year, int semester, List<GradeDto> grades) {
        this.departmentName = departmentName;
        this.year = year;
        this.semester = semester;
        this.grades = grades;
    }
}
