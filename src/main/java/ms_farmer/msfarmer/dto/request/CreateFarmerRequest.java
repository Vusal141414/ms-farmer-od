package ms_farmer.msfarmer.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Data
@FieldDefaults(level= PRIVATE)
public class CreateFarmerRequest{
    @NotBlank(message = "Ad boş ola bilməz")
    @Size(min = 3, max = 50, message = "Ad 3–50 simvol arası olmalıdır")
    String name;
    @NotBlank(message = "Rayon boş ola bilməz")
    @Size(min = 3, max = 50, message = "Rayon 3–50 simvol arası olmalıdır")
    String region;
}
