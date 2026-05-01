package miniproject2.miniproject2_employeedepartment.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employees")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "age")
    private int age;

    @Column(name = "avatar")
    private String avatar;

    @Column(name = "status")
    private String status;

    // ManyToOne: nhiều nhân viên thuộc về một phòng ban
    @ManyToOne
    @JoinColumn(name = "department_id") // Tên cột khóa ngoại trong DB
    private Department department;

}
