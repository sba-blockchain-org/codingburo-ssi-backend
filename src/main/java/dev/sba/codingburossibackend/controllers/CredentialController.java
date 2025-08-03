package dev.sba.codingburossibackend.controllers;

import dev.sba.codingburossibackend.dto.CredentialDTO;
import dev.sba.codingburossibackend.model.Credential;
import dev.sba.codingburossibackend.model.Holder;
import dev.sba.codingburossibackend.services.CredentialService;
import dev.sba.codingburossibackend.services.HolderService;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/cred")
@CrossOrigin(origins = "*")
public class CredentialController {
    CredentialService credentialService;
    public CredentialController(CredentialService CredentialService) {
        this.credentialService = CredentialService;
    }

    @PostMapping
    public Credential save(@RequestBody CredentialDTO credentialDTO)  {

        Credential saved = credentialService.save(credentialDTO);
        System.out.println("Credential saved: " + saved);
        return saved;
    }

    @GetMapping("/{id}")
    public Credential findById(@PathVariable Long id){
        return credentialService.findById(id);
    }
}
