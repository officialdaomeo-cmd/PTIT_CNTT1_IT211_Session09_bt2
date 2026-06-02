package org.example.bai2ss09.controller;


import lombok.RequiredArgsConstructor;
import org.example.bai2ss09.entity.DiscountRequest;
import org.example.bai2ss09.service.DemoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
@RequiredArgsConstructor
public class DemoController {

    private final DemoService demoService;

    @PostMapping("/discount")
    public String applyDiscount(@RequestBody DiscountRequest request) {

        return demoService.applyDiscount(
                request.getUserId(),
                request.getCode()
        );

    }

}