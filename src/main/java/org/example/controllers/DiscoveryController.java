package org.example.controllers;

import org.example.dto.CourseDTO;
import org.example.service.CourseDiscoveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DiscoveryController {

    @Autowired
    private CourseDiscoveryService discoveryService;

    @GetMapping("/discover")
    public List<CourseDTO> discover(@RequestParam(defaultValue = "db") String source) {
        return discoveryService.discover(source);
    }
}

