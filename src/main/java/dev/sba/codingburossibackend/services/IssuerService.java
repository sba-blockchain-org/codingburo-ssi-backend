package dev.sba.codingburossibackend.services;

import dev.sba.codingburossibackend.repositories.IssuerRepository;
import dev.sba.codingburossibackend.model.Issuer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssuerService {
    IssuerRepository issuerRepository;

    public IssuerService(IssuerRepository issuerRepository) {
        this.issuerRepository = issuerRepository;
    }
    public Issuer findById(Long id) {
        return issuerRepository.findById(id).orElse(null);
    }

    public Issuer findByName(String issuerName) {
        return issuerRepository.findByName(issuerName);
    }

    public List<Issuer> findAll() {
        return issuerRepository.findAll();
    }

    public void deleteById(Long id) {
        issuerRepository.deleteById(id);
    }
    public Issuer save(Issuer issuer) {
        return issuerRepository.save(issuer);
    }
}
