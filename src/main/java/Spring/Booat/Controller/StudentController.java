package Spring.Booat.Controller;

import Spring.Booat.Service.StudentService;
import Spring.Booat.Model.StudentEntity;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // 1. Add Student
    @PostMapping
    public ResponseEntity<StudentEntity> addStudent(
            @Valid @RequestBody StudentEntity student) {

        return ResponseEntity.status(201).body(service.addStudent(student));
    }

    // 2. Get All Students
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    // 3. Get Student By ID
    @GetMapping("/{id}")
    public StudentEntity getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // 4. Update Student
    @PutMapping("/{id}")
    public StudentEntity updateStudent(
            @PathVariable int id,
            @Valid @RequestBody StudentEntity student) {

        return service.updateStudent(id, student);
    }

    // 5. Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {

        service.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    // 6. Get Students By Department
    @GetMapping("/department/{department}")
    public List<StudentEntity> getStudentsByDepartment(
            @PathVariable String department) {

        return service.getStudentsByDepartment(department);
    }

    // 7. Get Students By Fee Status
    @GetMapping("/fee-status/{status}")
    public List<StudentEntity> getStudentsByFeeStatus(
            @PathVariable String status) {

        return service.getStudentsByFeeStatus(status);
    }
}