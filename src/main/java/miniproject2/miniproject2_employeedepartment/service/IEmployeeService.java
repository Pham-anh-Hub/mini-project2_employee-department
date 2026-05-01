package miniproject2.miniproject2_employeedepartment.service;

import miniproject2.miniproject2_employeedepartment.dto.EmployeeDTO;
import miniproject2.miniproject2_employeedepartment.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IEmployeeService {

    Page<Employee> getEmployeeWithSearch(Pageable pageable, String search);

    Employee getEmployeeById(Long id);

    void save(EmployeeDTO employeeDTO);

    void deleteEmployee(Long id);
}
