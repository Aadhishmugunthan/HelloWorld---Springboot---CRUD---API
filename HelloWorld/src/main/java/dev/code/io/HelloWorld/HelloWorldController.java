package dev.code.io.HelloWorld;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//Representational state transfer(Rest)
public class  HelloWorldController {
    @GetMapping("/H")
    String Helloworld(){
        return "Hello world";
    }

}
