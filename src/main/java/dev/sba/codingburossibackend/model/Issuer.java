package dev.sba.codingburossibackend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Issuer {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long issuerId;
    private String name;
    private String email;
    private String description;

    @OneToMany(mappedBy = "issuer", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Credential> credentials ;




}
