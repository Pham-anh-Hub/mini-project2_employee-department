package miniproject2.miniproject2_employeedepartment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeDTO {

    private Long id;

    @NotNull(message = "Vui lòng nhập tên nhân viên")
    @NotBlank(message = "Vui lòng không để trống tên nhân viên")
    private String name;

    @NotNull(message = "Vui lòng không nhập tuổi nhân viên")
    @Min(value = 18, message = "Nhân viên phải đủ 18 tuổi trở lên")
    private int age;

    @NotNull(message = "Avatar không được để trống")
    private MultipartFile avatar;

    @Pattern(regexp = "ACTIVE|INACTIVE", message = "Trạng thái chỉ được là ACTIVE hoặc INACTIVE")
    private String status;

    @NotNull(message = "Vui lòng chọn một phòng ban")
    private Long departmentId;
}
