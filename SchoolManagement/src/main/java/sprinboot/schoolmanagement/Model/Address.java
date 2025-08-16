package sprinboot.schoolmanagement.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {

    @Id
    private Integer id;

    @NotEmpty(message = "area is required")
    @Size(min = 3, message = "area length at least 3 character")
    @Column(columnDefinition = "varchar(30) not null")
    private String area;

    @NotEmpty(message = "street is required")
    @Size(min = 2, max = 60, message = "street length 2-60")
    @Column(columnDefinition = "varchar(60) not null")
    private String street;

    @NotNull(message = "buildingNumber is required")
    @Positive(message = "buildingNumber must be positive")
    @Column(columnDefinition = "int not null")
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher;
}
