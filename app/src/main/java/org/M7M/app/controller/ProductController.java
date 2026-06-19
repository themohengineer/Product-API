package org.M7M.app.controller;

import jakarta.transaction.Transactional;
import net.M7M.dto.product.ProductDto;
import net.M7M.service.product.ProductService;
import org.M7M.app.model.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService service;
    // Final !!!!

    @Autowired
    public ProductController(ProductService service) {
        this.service = service;
    }


    //1_ url: http://127.0.0.1:8080/api/product/all

    //2_ New Link : https://127.0.0.1/api/product/all
    // For HTTPS !!!

    //3_ Last Link :  https://mywebsite.com/api/product/all
    // For Editing the Hots File in Windows
    //@RequestMapping(value = "all", method = RequestMethod.GET)
    @GetMapping(value = "all")
    public List<ProductDto> getAll() {
        //return "Hello Mohmmad";
        return service.readAll();
    }

    //http://127.0.0.1:8080/api/product/getById?KID=1
    @GetMapping(value = "getById")
    public ProductDto getById(@RequestParam(value = "KID") Long id) {
        //return "Hello Mohmmad";
        return service.read(id);
    }


    //http://127.0.0.1:8080/api/product/1
    @GetMapping("{id}")
    public ProductDto getById2(@PathVariable Long id) {
        //return "Hello Mohmmad";
        return service.read(id);
    }


    @Transactional
    @PostMapping("add")
    public ProductDto add(@RequestBody ProductDto product) {
        try {
            return service.create(product);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ______________________________________________________________________________________
    // For API Response Example


    // url: http://127.0.0.1:8080/api/product/all
    //@RequestMapping(value = "all", method = RequestMethod.GET)
    @GetMapping(value = "all2")
    public APIResponse<List<ProductDto>> getAll2() {
        return APIResponse.<List<ProductDto>>builder()
                .data(service.readAll())
                .status(HttpStatus.OK)
                .message("")
                .build();
    }
    //نکته: برای متدهای post و... هم میتوان این APIResponse  را انجام داد. !!!
    // این کار را کردیم برای همان قسمت catch در ترای کش تابع زیر

    @Transactional
    @PostMapping("add2")
    public APIResponse<ProductDto> add2(@RequestBody ProductDto product) {
        try {
            return APIResponse.<ProductDto>builder()
                    .data(service.create(product))
                    .status(HttpStatus.OK)
                    .build();
        } catch (Exception e) {
            return APIResponse.<ProductDto>builder()
                    .data(null)
                    .message(e.getMessage())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
    //___________________________________________________________________

    //کد پایین برای ادامه findBySKUEqualsIgnoreCase میباشد.
    @GetMapping("sku/{sku}")
    public APIResponse<ProductDto> getBySKU(
            @PathVariable(value = "sku") String sku) {
        return APIResponse.<ProductDto>builder()
                .data(service.readBySKU(sku))
                .status(HttpStatus.OK)
                .message("")
                .build();
    }

//کد زیر برای ادامه عملی که وقتی بخواهیم کوعری خاصی بنویسیم در ریپازیتوری
//    http://127.0.0.1:8080/api/product/brand?s=app
    @GetMapping("brand")
    public APIResponse<List<ProductDto>> getByBrand(
            @RequestParam("s") String brand) {
        return APIResponse.<List<ProductDto>>builder()
                .data(service.readByBrand(brand))
                .status(HttpStatus.OK)
                .message("")
                .build();
    }


}
