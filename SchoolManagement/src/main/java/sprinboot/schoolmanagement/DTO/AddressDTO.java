package sprinboot.schoolmanagement.DTO;

import jakarta.persistence.Column;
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
public class AddressDTO {

    private Integer teacher_Id;

    @NotEmpty(message = "area is required")
    @Size(min = 3, message = "area length at least 3 character")
    private String area;

    @NotEmpty(message = "street is required")
    @Size(min = 2, max = 60, message = "street length 2-60")
    private String street;

    @NotNull(message = "buildingNumber is required")
    @Positive(message = "buildingNumber must be positive")
    private Integer buildingNumber;
}
