package org.M7M.app.aspect;


import jakarta.servlet.http.HttpServletRequest;
import lombok.SneakyThrows;
import net.M7M.dto.user.PermissionDto;
import net.M7M.dto.user.UserDto;
import org.M7M.app.annotation.CheckPermission;
import org.M7M.app.filter.JwtFilter;
import org.M7M.app.model.APIResponse;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
public class PermissionAspect {


    private final HttpServletRequest request;


    public PermissionAspect(HttpServletRequest request) {
        this.request = request;
    }


    @SneakyThrows
    @Around("@annotation(checkPermission)")
    public Object checkUserPermission(
            ProceedingJoinPoint joinPoint,
            CheckPermission checkPermission) {
        UserDto user = (UserDto) request.getAttribute(JwtFilter.CURRENT_USER);
        if (user == null) {
            return APIResponse
                    .builder()
                    .message("Please Login First !")
                    .status(HttpStatus.FORBIDDEN)
                    .build();
        }

        //این کد یک لیست از نام دسترسی‌ها (Permission) را از کاربر جاری استخراج می‌کند.
        List<String> permission = user
                .getRoles()
                .stream().
                flatMap(role -> role.getPermissions()
                        .stream()
                        .map(PermissionDto::getName))
                .toList();
        if (!permission.contains(checkPermission.value())) {
            return APIResponse
                    .builder()
                    .status(HttpStatus.FORBIDDEN)
                    .message("Access Denied !")
                    .build();
        }
        return joinPoint.proceed();
    }


}
