
package com.example.project.Controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.project.Model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    ArrayList<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(101,"Rahul",21,"Male","CSE","rahul@gmail.com",85.5));
        students.add(new Student(102,"Priya",20,"Female","ECE","priya@gmail.com",92.0));
        students.add(new Student(103,"Arun",22,"Male","CSE","arun@gmail.com",78.5));
        students.add(new Student(104,"Sneha",21,"Female","IT","sneha@gmail.com",88.0));
    }

    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        for(Student s : students) {
            if(s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }

    @GetMapping("/department")
    public List<Student> getByDepartment(@RequestParam String name) {
        return students.stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(name))
                .toList();
    }

    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {
        return students.stream()
                .filter(s -> s.getStudentName().equalsIgnoreCase(name))
                .toList();
    }

    @GetMapping("/filter")
    public List<Student> filterByMarks(@RequestParam double minMarks) {
        return students.stream()
                .filter(s -> s.getMarks() >= minMarks)
                .toList();
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        for(Student s : students) {
            if(s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }
        students.add(student);
        return "Student added successfully";
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for(Student s : students) {
            if(s.getStudentId() == id) {
                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for(Student s : students) {
            if(s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }

    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }

    @GetMapping("/above90")
    public List<Student> above90() {
        return students.stream()
                .filter(s -> s.getMarks() > 90)
                .toList();
    }

    @GetMapping("/filterByDepartmentGender")
    public List<Student> filterByDepartmentGender(@RequestParam String department, @RequestParam String gender) {
        return students.stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department) && s.getGender().equalsIgnoreCase(gender))
                .toList();
    }

    @GetMapping("/topper")
    public Student getTopper() {
        return students.stream()
                .max((s1, s2) -> Double.compare(s1.getMarks(), s2.getMarks()))
                .orElse(null);
    }

    @GetMapping("/average")
    public double averageMarks() {
        return students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0.0);
    }
}
