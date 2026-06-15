package com.ex.demoss;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Calc {
    @GetMapping("/calc2/{a}/{b}")
    public String calc(@PathVariable int a,@PathVariable int b){
        StringBuilder sb = new StringBuilder();
        sb.append("Add : ").append(a+b).append("\n");
        sb.append("Sub : ").append(a-b).append("\n");
        sb.append("Mul : ").append(a*b).append("\n");
        if(b!=0){
            sb.append("Div : ").append(a/b).append("\n");
            sb.append("Mod div : ").append(a%b).append("\n");
        }
        else{
            sb.append("Division by zero is not allowed \n");
            sb.append("Modulo Division by zero is not allowed \n");
        }
        return "<pre>"+ sb.toString() +"</pre";
    }
}
