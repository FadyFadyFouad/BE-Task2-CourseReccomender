package org.example.controllers;

import org.example.dto.AuthorDTO;
import org.example.repositories.AuthorRepository;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorRepository authorRepo;

    @GetMapping("/by-email")
    public ResponseEntity<AuthorDTO> getByEmail(@RequestParam String email) {
        return authorRepo.findByEmail(email)
                .map(author -> {
                    AuthorDTO dto = new AuthorDTO();
                    dto.setId(author.getId());
                    dto.setName(author.getName());
                    dto.setEmail(author.getEmail());
                    dto.setBirthdate(author.getBirthdate());
                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

