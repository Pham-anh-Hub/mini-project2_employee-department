package miniproject2.miniproject2_employeedepartment.repository;

import miniproject2.miniproject2_employeedepartment.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDepartmentRepository extends JpaRepository<Department, Long> {
}
