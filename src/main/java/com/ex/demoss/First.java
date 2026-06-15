package com.ex.demoss;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController

public class First {
    @GetMapping("/hello")
    public String display(){
        return "hello";
    }
    @GetMapping("/hi/sylvia charley")
    public String sayhi(){
        return "hi sam";
    }
    @GetMapping("/hello/{name}")
    public String sayname(@PathVariable String name){
        return "Hi "+name;
    }
    @GetMapping("/name/{name1}")
    public String sayname2(@PathVariable String name1){
        String n= name1.toLowerCase();
        if(n.equals("abinaya")) return"This is my name";
        else return "This is not my name";
    }
    @GetMapping("/added/{num1}/{num2}")
    public Integer sayadd(@PathVariable Integer num1,@PathVariable Integer num2){
        int sum = num1+num2;
        return sum;
    }
    @GetMapping("/calc/add/{num1}/{num2}")
    public String sayadd2(@PathVariable Integer num1,@PathVariable Integer num2){
        int sum = num1+num2;
        return "Addition:"+sum;
    }
    @GetMapping("/calc/oddeven/{num1}/{num2}")
    public String sayodd(@PathVariable Integer num1,@PathVariable Integer num2){
        int sum = num1+num2;
        if(sum%2==0) return"Sum:even";
        else
        return "Sum:odd";
    }
    @GetMapping("/calc/subtract/{num1}/{num2}")
    public String saysub(@PathVariable Integer num1,@PathVariable Integer num2){
        int sub = num1-num2;
        return "Subtraction:"+sub;
    }
    @GetMapping("/calc/multiple/{num1}/{num2}")
    public String saymul(@PathVariable Integer num1,@PathVariable Integer num2){
        int mul = num1*num2;
        return "Multiplication:"+mul;
    }
    @GetMapping("/calc/quotient/{num1}/{num2}")
    public String quo(@PathVariable Integer num1,@PathVariable Integer num2){
        int divide = num1/num2;
        return "Division:"+divide;
    }
    @GetMapping("/calc/remainder/{num1}/{num2}")
    public String rem(@PathVariable Integer num1,@PathVariable Integer num2){
        int modulo = num1%num2;
        return "Modulo division:"+modulo;
    }
    @GetMapping("/climate/{num1}")
    public String climate(@PathVariable Integer num1){
        if(num1<0)  return"Shivering";
        else if (0<=num1&&num1<=15) return"Chill";
        else if (15<num1&&num1<=24) return"Happy";
        else if (24<num1&&num1<=30) return"Towards hot";
        else if (30<num1&&num1<=32) return"Hotter";
        else return"OMG";
    }
    @GetMapping("/intro/{name}/{city}/{course}")
    public String intro(@PathVariable String name,@PathVariable String city,@PathVariable String course){
        return"Hello,I am"+name+",from"+city+",welcome to"+course;
    }

}
