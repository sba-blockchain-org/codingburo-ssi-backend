package dev.sba.codingburossibackend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Credential {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "holder_id")
    private Holder holder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "issuer_id", nullable = false)
    private Issuer issuer;

    private String credName;
    private String credType;
    private LocalDateTime credEarnedDate;
    private LocalDateTime vcExpiryDate;
    private LocalDateTime vcIssueDate;

    @Column(columnDefinition = "BINARY(32) NOT NULL") // For SHA-256
    private byte[] txHash;
}
