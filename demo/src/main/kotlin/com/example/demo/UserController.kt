/* package com.example.demo

import org.apache.catalina.User
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable


open class UserController (
    private val mapper: UserMapper
){
    @GetMapping("select/{id}")
    open fun select(@PathVariable id : Int) : User? {
        return mapper.selectPrimary
    }
} */