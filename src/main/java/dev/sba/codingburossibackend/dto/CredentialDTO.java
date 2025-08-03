package dev.sba.codingburossibackend.dto;

import dev.sba.codingburossibackend.model.Holder;
import dev.sba.codingburossibackend.model.Issuer;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CredentialDTO {
    private Long id;
private long holderId;
private long issuerId;
private String credName;
    private String credType;
    private LocalDateTime credEarnedDate;
    private LocalDateTime vcExpiryDate;
    private LocalDateTime vcIssueDate;


    private byte[] txHash;
}
