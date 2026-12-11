package org.txf.baxianmstemplateservice.controller;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.txf.baxianmstemplateservice.dto.ValidationUserDTO;

@RestController
@RequestMapping("/test/vd")
@Validated
public class TestValidatorException {
    @RequestMapping("/f1")
    public int t1(@RequestBody @Validated ValidationUserDTO userDTO) {
        return 1;
    }

    @RequestMapping("/f2")
    public int t2(@NotBlank String name, @Min(value = 0, message = "年龄不能小于0岁")int age){
        System.out.println(name);
        System.out.println(age);
        return 1;
    }

    @GetMapping("/f3/{name}/{email}")
    public int t3(@PathVariable("name") @NotBlank String name,
                  @PathVariable("email") @Size(min=5, max=10, message = "长度必须在5~10之间") String email) {
        System.out.println(name);
        System.out.println(email);
        return 1;
    }
}
