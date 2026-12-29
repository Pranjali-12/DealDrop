package project.dealdrop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestSellerDto {

    @NotBlank(message = "Seller type is required")
    private String sellerType;

    @NotBlank(message = "Seller category is required")
    private String sellerCategory;

    @NotBlank(message = "Reason is required")
    @Size(min = 10, max = 500, message = "Reason must be between 10 and 500 characters")
    private String sellerReason;
}
