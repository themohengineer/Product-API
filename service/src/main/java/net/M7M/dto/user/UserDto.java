package net.M7M.dto.user;


import jakarta.persistence.*;
import lombok.*;
import net.M7M.dataaccess.entity.user.Role;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String username;
    private String mobile;
    private String firstName;
    private String LastName;
    private String password;
    private String email;
    private LocalDateTime registerDate;
    private Boolean enable = true;
    private Set<RoleDto> roles;

}
