package project.dealdrop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import project.dealdrop.entity.User;

@Data
@AllArgsConstructor
public class LoginResponseDto {
    private User user;
    private String token;
}
