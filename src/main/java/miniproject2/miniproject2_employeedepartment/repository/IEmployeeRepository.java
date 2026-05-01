package miniproject2.miniproject2_employeedepartment.repository;

import miniproject2.miniproject2_employeedepartment.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("""
    select e from Employee e where
        e.name like concat('%', :search, '%') or
            e.department.name like concat('%', :search, '%')
    """)
    Page<Employee> getEmployeesWithSearch(@Param("search") String search, Pageable pageable);
}
