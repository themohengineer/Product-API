package net.M7M.dto.user;


import jakarta.persistence.*;
import lombok.*;
import net.M7M.dataaccess.entity.user.Permission;
import net.M7M.dataaccess.entity.user.Role;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoleDto {
    private Long id;
    private String name;
    private String description;
    private Set<PermissionDto> permissions;

}
