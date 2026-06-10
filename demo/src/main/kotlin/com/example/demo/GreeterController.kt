package com.example.demo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/greeter")
class GreeterController {
    @GetMapping("/hello")
    open fun hello(@RequestParam name: String): HelloResponse{
        return HelloResponse("Hello $name")
    }
}