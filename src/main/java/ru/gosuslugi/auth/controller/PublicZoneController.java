package ru.gosuslugi.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicZoneController {

    @GetMapping("/api/public")
    public String publicZone() {
        return "Пользователь находится в АВТОРИЗИРОВАННОЙ зоне";
    }
}
