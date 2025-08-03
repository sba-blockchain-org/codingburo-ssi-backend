package dev.sba.codingburossibackend.controllers;

import dev.sba.codingburossibackend.model.Holder;
import dev.sba.codingburossibackend.model.Issuer;
import dev.sba.codingburossibackend.services.HolderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/holder")
@CrossOrigin(origins = "*")
public class HolderController {
    HolderService holderService;
    public HolderController(HolderService holderService) {
        this.holderService = holderService;
    }

    @PostMapping
    public Holder save(@RequestBody Holder holder){
        return holderService.save(holder);
    }
    @GetMapping("/{id}")
    public Holder findById(@PathVariable Long id){
        return holderService.findById(id);
    }

    @GetMapping("")
    public List<Holder> findAll(){
        return holderService.findAll();
    }
}
