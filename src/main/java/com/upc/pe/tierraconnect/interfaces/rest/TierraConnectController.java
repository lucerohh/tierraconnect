package com.upc.pe.tierraconnect.interfaces.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/greetings")
public class TierraConnectController {

    @GetMapping("{name}")
    public String greeting3(@PathVariable String name) {
        return "Hello " + name + "!, Welcome to Tierra Connect!";
    }
}
