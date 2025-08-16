package sprinboot.schoolmanagement.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 3, message = "name cannot be less than 3 character")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @NotNull(message = "Age cannot be null")
    @Min(value = 18, message = "Age cannot be less than 18")
    @Column(columnDefinition = "int")
    private Integer age;

    @Email(message = "must be valid email")
    @Column(columnDefinition = "varchar(20) not null")
    private String email;


    @NotNull(message = "salary cannot be null")
    @PositiveOrZero(message = "Salary cannot be negative")
    @Column(columnDefinition = "double")
    private Double salary;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;
}
