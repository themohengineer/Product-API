package org.M7M.app.controller;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
public class HomeController {


    @GetMapping("")
    public String index(@CookieValue(value = "name",
            defaultValue = "My Friend") String x) {
        return "Hello !!!" + x;
    }


    //___________________________________________________________________________
    //Example for Servlet

    @GetMapping("serv")
    public String serv(HttpServletRequest request) {
        String agent=request.getHeader("sec-ch-ua-platform");
        return "Hello bbbbbbbb";
    }


}
