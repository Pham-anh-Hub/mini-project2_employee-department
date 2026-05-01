package miniproject2.miniproject2_employeedepartment.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import miniproject2.miniproject2_employeedepartment.dto.EmployeeDTO;
import miniproject2.miniproject2_employeedepartment.model.Employee;
import miniproject2.miniproject2_employeedepartment.service.IDepartmentService;
import miniproject2.miniproject2_employeedepartment.service.IEmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final IEmployeeService employeeService;
    private final IDepartmentService departmentService;

    @GetMapping("/list")
    public String getAllList(
            Model model,
            @RequestParam(name = "search", defaultValue = "") String searchKey,
            @PageableDefault(
                    page = 0,
                    size = 5,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ){
        Page<Employee> employees = employeeService.getEmployeeWithSearch(pageable, searchKey);
        model.addAttribute("page", employees.getNumber());
        model.addAttribute("pageSize", employees.getSize());
        model.addAttribute("totalPages", employees.getTotalPages());
        model.addAttribute("employeeList", employees.getContent());
        model.addAttribute("search", searchKey);
        return "view_employees";
    }

    @GetMapping("/view-add")
    public String viewAdd(
            Model model
    ){
        model.addAttribute("employeeDTO", new EmployeeDTO());
        model.addAttribute("departmentList", departmentService.getDepartmentList());
        return "form-add";
    }

    @PostMapping("/handle-add")
    public String onAdd(
            @Valid @ModelAttribute(name = "employeeDTO") EmployeeDTO employeeDTO,
            BindingResult bindingResult,
            Model model
    ){
        if (bindingResult.hasErrors()){
            model.addAttribute("employeeDTO", employeeDTO);
            return "form-add";
        }
        employeeService.save(employeeDTO);
        return "redirect:/employee/list";

    }

}
