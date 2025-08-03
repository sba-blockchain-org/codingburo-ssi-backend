package dev.sba.codingburossibackend.services;

import dev.sba.codingburossibackend.model.Holder;
import dev.sba.codingburossibackend.repositories.HolderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HolderService {
    HolderRepository holderRepository;
    public HolderService(HolderRepository holderRepository) {
        this.holderRepository = holderRepository;
    }
    public Holder save(Holder holder) {
        return holderRepository.save(holder);
    }

    public Holder findById(Long id) {
        return holderRepository.findById(id).orElse(null);
    }



    public Holder findByName(String issuerName) {
        return holderRepository.findByName(issuerName);
    }

    public List<Holder> findAll() {
        return holderRepository.findAll();
    }

    public void deleteById(Long id) {
        holderRepository.deleteById(id);
    }
}
