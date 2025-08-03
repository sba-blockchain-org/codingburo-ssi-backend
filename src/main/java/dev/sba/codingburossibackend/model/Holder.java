package dev.sba.codingburossibackend.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Holder {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long holderId;
    private String name;
    private String email;

    @OneToMany(mappedBy = "holder", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Credential> credentials ;





}
