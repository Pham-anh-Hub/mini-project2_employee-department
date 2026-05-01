package miniproject2.miniproject2_employeedepartment.service.impl;


import lombok.RequiredArgsConstructor;
import miniproject2.miniproject2_employeedepartment.model.Department;
import miniproject2.miniproject2_employeedepartment.repository.IDepartmentRepository;
import miniproject2.miniproject2_employeedepartment.service.IDepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements IDepartmentService {
    private final IDepartmentRepository departmentRepository;
    @Override
    public List<Department> getDepartmentList() {
        return departmentRepository.findAll();
    }
}
