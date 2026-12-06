package Spring.Booat.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import Spring.Booat.Model.StudentEntity;
import Spring.Booat.Repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentEntity addStudent(StudentEntity student) {
        if (repository.existsByEmail(student.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }
        return repository.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    public StudentEntity getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));
    }

    public StudentEntity updateStudent(int id, StudentEntity student) {
        StudentEntity existing = getStudentById(id);

        if (repository.existsByEmailAndIdNot(student.getEmail(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists");
        }

        existing.setStudentName(student.getStudentName());
        existing.setEmail(student.getEmail());
        existing.setPhoneNumber(student.getPhoneNumber());
        existing.setDepartment(student.getDepartment());
        existing.setYear(student.getYear());
        existing.setAdmissionDate(student.getAdmissionDate());
        existing.setFeeStatus(student.getFeeStatus());

        return repository.save(existing);
    }

    public void deleteStudent(int id) {
        StudentEntity student = getStudentById(id);
        repository.delete(student);
    }

    public List<StudentEntity> getStudentsByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<StudentEntity> getStudentsByFeeStatus(String status) {
        return repository.findByFeeStatusIgnoreCase(status);
    }
}
