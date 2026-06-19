package org.M7M.app.controller.panel;


import jakarta.servlet.http.HttpServletRequest;
import net.M7M.dto.product.ProductDto;
import net.M7M.dto.user.PermissionDto;
import net.M7M.dto.user.UserDto;
import net.M7M.service.product.ProductService;
import org.M7M.app.annotation.CheckPermission;
import org.M7M.app.filter.JwtFilter;
import org.M7M.app.model.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/panel/product")
public class ProductPanelController {

    private final ProductService productService;


    @Autowired
    public ProductPanelController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("")
    @CheckPermission("add_product")
    public APIResponse<ProductDto> add(@RequestBody ProductDto productDto,
                                       HttpServletRequest request) {

        UserDto user = (UserDto) request.getAttribute(JwtFilter.CURRENT_USER);
        if (user==null){
            return APIResponse
                    .<ProductDto>builder()
                    .message("Please Login First !")
                    .status(HttpStatus.FORBIDDEN)
                    .build();
        }

        //این کد یک لیست از نام دسترسی‌ها (Permission) را از کاربر جاری استخراج می‌کند.
        List<String> permission=user.
                getRoles().
                stream().
                flatMap(role -> role.getPermissions()
                        .stream()
                        .map(PermissionDto::getName))
                .toList();
        if (!permission.contains("add_product")){
            return APIResponse
                    .<ProductDto>builder()
                    .status(HttpStatus.FORBIDDEN)
                    .message("Access Denied !")
                    .build();
        }


        try {
            return APIResponse
                    .<ProductDto>builder()
                    .data(productService.create(productDto))
                    .status(HttpStatus.OK)
                    .build();
        } catch (Exception e) {
            return APIResponse
                    .<ProductDto>builder()
                    .message(e.getMessage())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();

        }
    }


}
