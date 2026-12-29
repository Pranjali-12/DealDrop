package project.dealdrop.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import project.dealdrop.type.SellerRequest;
import project.dealdrop.type.UserRole;

@Data
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private UserRole role;
    private SellerRequest sellerRequest;
}