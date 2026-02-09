package com.example.cgpacalculator_api.service;

import com.example.cgpacalculator_api.DTO.CgpaDto;
import com.example.cgpacalculator_api.DTO.GradeDto;
import com.example.cgpacalculator_api.DTO.SubjectDto;
import com.example.cgpacalculator_api.model.Department;
import com.example.cgpacalculator_api.model.Subject;
import com.example.cgpacalculator_api.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CgpaService {

    private final DepartmentRepository departmentRepository;

    public CgpaService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // 🔹 GET SUBJECTS API
    public List<SubjectDto> getAllSubjects(String departmentName, int year, int semester) {

        Department dept = departmentRepository.findByDepartmentName(departmentName);

        if (dept == null) return List.of();

        return dept.getSubjects().stream()
                .filter(s -> s.getYear() == year
                        && s.getSemester() == semester
                        && s.getCredits() > 0)
                .map(s -> new SubjectDto(
                        s.getSubjectCode(),
                        s.getSubjectName(),
                        s.getCredits()))
                .toList();
    }

    // 🔹 CGPA CALCULATION
    public double calculateCgpa(CgpaDto cgpaDto) {

        Department dept = departmentRepository
                .findByDepartmentName(cgpaDto.departmentName());

        if (dept == null) {
            throw new RuntimeException("Department not found");
        }

        double totalCredits = 0;
        double totalPoints = 0;

        for (GradeDto g : cgpaDto.grades()) {

            Subject subject = dept.getSubjects().stream()
                    .filter(s -> s.getSubjectCode().equals(g.subjectCode())
                            && s.getYear() == cgpaDto.year()
                            && s.getSemester() == cgpaDto.semester())
                    .findFirst()
                    .orElseThrow(() ->
                            new RuntimeException("Subject not found: " + g.subjectCode()));

            int credits = subject.getCredits();
            int gradePoint = mapGrade(g.grade());

            totalCredits += credits;
            totalPoints += credits * gradePoint;
        }

        return totalCredits == 0 ? 0 : totalPoints / totalCredits;
    }

    // 🔹 Grade Mapping
    public int mapGrade(String grade) {
        return switch (grade.toUpperCase()) {
            case "O" -> 10;
            case "A+" -> 9;
            case "A" -> 8;
            case "B+" -> 7;
            case "B" -> 6;
            case "C" -> 5;
            default -> 0;
        };
    }
}








//package com.example.cgpacalculator_api.service;
//
//import com.example.cgpacalculator_api.DTO.CgpaDto;
//import com.example.cgpacalculator_api.DTO.GradeDto;
//import com.example.cgpacalculator_api.DTO.SubjectDto;
//import com.example.cgpacalculator_api.model.Subject;
//import com.example.cgpacalculator_api.repository.DepartmentRepository;
//import com.example.cgpacalculator_api.repository.SubjectRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class CgpaService {
//
//    private final SubjectRepository subjectRepository;
//    private final DepartmentRepository departmentRepository;
//
//    public CgpaService(SubjectRepository subjectRepository, DepartmentRepository departmentRepository) {
//        this.subjectRepository = subjectRepository;
//        this.departmentRepository = departmentRepository;
//    }
//
//    public List<SubjectDto> getAllSubjects(String department, int year, int semester) {
//        List<Subject> subjects = subjectRepository.findByDepartmentIdAndYearAndSemester(
//                departmentRepository.findByDepartmentName(department).getId(),year,semester);
//        return subjects.stream()
//                .map(s -> new SubjectDto(
//                        s.getId(),
//                        s.getSubjectName(),
//                        s.getCredits()))
//                .toList();
//    }
//
//    public double calculateCgpa(CgpaDto cgpaDto) {
//        List<GradeDto> grades = cgpaDto.grades();
//        double totalPoints = 0;
//        double totalCredits = 0;
//        for (GradeDto g : grades) {
//            Subject subject = subjectRepository.findById(g.subjectId()).get();
//            int credits = subject.getCredits();
//            int gradePoint = mapGrade(g.grade());
//
//            totalPoints += gradePoint * credits;
//            totalCredits += credits;
//        }
//        return (totalPoints/totalCredits);
//    }
//
//    public int mapGrade(String grade){
//        switch (grade){
//            case "O":
//                return 10;
//            case "A+":
//                return 9;
//            case "A":
//                return 8;
//            case "B+":
//                return 7;
//            case "B":
//                return 6;
//            case "C":
//                return 5;
//            default:
//                return 0;
//        }
//    }
//}
