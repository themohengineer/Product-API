package org.M7M.app.controller.panel;


import jakarta.servlet.http.HttpServletRequest;
import net.M7M.dto.user.PermissionDto;
import net.M7M.dto.user.UserDto;
import net.M7M.service.user.UserService;
import org.M7M.app.annotation.CheckPermission;
import org.M7M.app.filter.JwtFilter;
import org.M7M.app.model.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/panel/user")
public class UserPanelController {


    private final UserService userService;

    @Autowired
    public UserPanelController(UserService userService) {

        this.userService = userService;
    }



    //http://127.0.0.1:8080/api/panel/user/test/1
    @GetMapping("/test/{id}")//فقط برای تست
    public UserDto testGetById(@PathVariable Long id) {

        return userService.getUserById(id);
    }




    //http://127.0.0.1:8080/api/panel/user/1
    @CheckPermission("info_user")
    @GetMapping("{id}")
    public APIResponse<UserDto> getById(
            @PathVariable("id") Long id,
            HttpServletRequest request
    )
    {
        return APIResponse
                .<UserDto>builder()
                .status(HttpStatus.OK)
                .data(userService.getUserById(id))
                .build();
    }





}
