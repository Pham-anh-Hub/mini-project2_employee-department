package miniproject2.miniproject2_employeedepartment.service.impl;

import lombok.RequiredArgsConstructor;
import miniproject2.miniproject2_employeedepartment.dto.EmployeeDTO;
import miniproject2.miniproject2_employeedepartment.model.Department;
import miniproject2.miniproject2_employeedepartment.model.Employee;
import miniproject2.miniproject2_employeedepartment.repository.IDepartmentRepository;
import miniproject2.miniproject2_employeedepartment.repository.IEmployeeRepository;
import miniproject2.miniproject2_employeedepartment.service.IEmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {
    private final IEmployeeRepository employeeRepository;
    private final IDepartmentRepository departmentRepository;

    @Override
    public Page<Employee> getEmployeeWithSearch(Pageable pageable, String search) {
        if(search == null){
            return employeeRepository.findAll(pageable);
        }
        return employeeRepository.getEmployeesWithSearch(search, pageable);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.getReferenceById(id);
    }

    @Override
    public void save(EmployeeDTO employeeDTO) {
        // 1. Khởi tạo Entity Employee
        Employee employee = new Employee();

        // Nếu là update, gán lại ID cũ
        if (employeeDTO.getId() != null) {
            employee.setId(employeeDTO.getId());
        }

        employee.setName(employeeDTO.getName());
        employee.setAge(employeeDTO.getAge());
        employee.setStatus(employeeDTO.getStatus());

        // 2. Xử lý chuyển đổi và lưu file Avatar
        MultipartFile file = employeeDTO.getAvatar();
        if (file != null && !file.isEmpty()) {
            try {
                String path = "D:\\JavaWeb App\\PTIT_CNTT1_IT210_Sessions\\PTIT_CNTT1_IT210_Session15\\MiniProject2_EmployeeDepartment\\src\\main\\resources\\static\\images\\";
                // Tạo tên file duy nhất bằng timestamp
                String originalFileName = file.getOriginalFilename();

                // Tạo tên file duy nhất
                String fileName = System.currentTimeMillis() + "_" + originalFileName;

                // Lưu file
                file.transferTo(new File(path + fileName));;

                // Lưu tên file vào cột avatar trong database
                employee.setAvatar(fileName);

            } catch (IOException e) {
                throw new RuntimeException(e.getMessage());
            }
        }

        // 3. Ánh xạ Department dựa trên ID
        if (employeeDTO.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(employeeDTO.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng ban với ID: " + employeeDTO.getDepartmentId()));
            employee.setDepartment(dept);
        }

        // 4. Lưu đối tượng Employee xuống database
        employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {

    }
}
