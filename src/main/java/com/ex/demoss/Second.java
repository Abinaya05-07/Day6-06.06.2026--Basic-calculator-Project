package com.ex.demoss;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//public class Second {
    //@GetMapping("/myhtml")
    //@ResponseBody
   // public String sayHello() {
      //  return "<h1>syl ma</h1>"
    //            +
  //              "<p>I am abi</p>";
//    }
//}
@RestController
public class Second {
    @GetMapping("/myhtml")
    public String sayHello() {
        return "<h1 style='color:red' >WE THE LEADER</h1>"
                +
                "<p>K. Annamalai is an Indian politician and former Indian Police Service (IPS) officer known for his leadership, discipline, and commitment\n" +
                "to public service. Born on June 4, 1984, in Karur district, Tamil Nadu, he completed his engineering degree and later earned a management \n" +
                "degree before clearing the UPSC Civil Services Examination. As an IPS officer, he served in Karnataka and gained recognition for his honesty, \n" +
                "dedication, and effective policing, which earned him the nickname \"Singham\" among many supporters. After voluntarily resigning from the police\n" +
                "service, he entered public life with the aim of contributing to society through politics. He joined the Bharatiya Janata Party and quickly \n" +
                "emerged as a prominent leader in Tamil Nadu due to his straightforward communication, strong organizational skills, and focus on issues such \n" +
                "as good governance, transparency, youth empowerment, and development.</p>"
                +
                 "<img src='/we%20the%20leader.png' width='400' height='300'>"
                +
                 "<img src=\"https://miro.medium.com/1*laP08Y34rm7CnzdGruH2lw.jpeg\" "
                + "alt=\"Annamalai IPS\" "
                + "width=\"400\" "
                + "height=\"300\">";
    }


}

