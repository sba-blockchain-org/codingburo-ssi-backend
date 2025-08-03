package dev.sba.codingburossibackend.services;

import dev.sba.codingburossibackend.dto.CredentialDTO;
import dev.sba.codingburossibackend.helper.Utility;
import dev.sba.codingburossibackend.model.Credential;
import dev.sba.codingburossibackend.model.Holder;
import dev.sba.codingburossibackend.model.Issuer;
import dev.sba.codingburossibackend.repositories.CredentialRepository;
import dev.sba.codingburossibackend.repositories.HolderRepository;
import dev.sba.codingburossibackend.repositories.IssuerRepository;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;

@Service
public class CredentialService {
    CredentialRepository credentialRepository;
    HolderRepository holderRepository;
    IssuerRepository issuerRepository;
    public CredentialService(CredentialRepository credentialRepository,  HolderRepository holderRepository, IssuerRepository issuerRepository) {
        this.credentialRepository = credentialRepository;
        this.holderRepository = holderRepository;
        this.issuerRepository = issuerRepository;
    }

    public Credential findById(Long id) {
        return credentialRepository.findById(id).orElse(null);
    }

    public Credential save(CredentialDTO credentialDTO) {
        Credential credential = new Credential();
        credential.setId(credentialDTO.getId());
        Holder holder = new Holder();
        holder.setHolderId(credentialDTO.getHolderId());
        credential.setHolder(holder);
        Issuer issuer = new Issuer();
        issuer.setIssuerId(credentialDTO.getIssuerId());
        credential.setIssuer(issuer);
        credential.setCredName(credentialDTO.getCredName());
        credential.setCredType(credentialDTO.getCredType());
        credential.setTxHash(Utility.getHash(credential.getCredName()));
        credential.setCredEarnedDate(credentialDTO.getCredEarnedDate());
        credential.setVcIssueDate(credentialDTO.getVcIssueDate());
        credential.setVcExpiryDate(credentialDTO.getVcExpiryDate());
        Credential saved = credentialRepository.save(credential);
        return saved;
    }
}
