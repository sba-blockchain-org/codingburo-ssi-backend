package dev.sba.codingburossibackend.controllers;

import dev.sba.codingburossibackend.model.Issuer;
import dev.sba.codingburossibackend.services.IssuerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/issuer")
@CrossOrigin(origins = "*")
public class IssuerController {
IssuerService issuerService;
public IssuerController(IssuerService issuerService) {
    this.issuerService = issuerService;
}

@PostMapping
public Issuer save(@RequestBody Issuer issuer){
    return issuerService.save(issuer);
}
@GetMapping("/{id}")
public Issuer findById(@PathVariable Long id){
    return issuerService.findById(id);
}
}
