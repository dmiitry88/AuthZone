package ru.gosuslugi.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoAuthZoneController {

    @GetMapping("/api/secure")
    public String secureZone() {
        return "Пользователь находится в НЕАВТОРИЗИРОВАННОЙ зоне";
    }
}
