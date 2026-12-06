package Spring.Booat.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import Spring.Booat.Model.StudentEntity;

@NoRepositoryBean
public interface StudentDAO extends JpaRepository<StudentEntity, Integer> {
    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, int id);

    List<StudentEntity> findByDepartmentIgnoreCase(String department);

    List<StudentEntity> findByFeeStatusIgnoreCase(String feeStatus);
}