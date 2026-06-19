package net.M7M.dto.user;

import jakarta.persistence.*;
import lombok.*;
import net.M7M.dataaccess.entity.user.Permission;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PermissionDto {
    private Long id;
    private String name;
    private String description;
    private PermissionDto parent;



}
