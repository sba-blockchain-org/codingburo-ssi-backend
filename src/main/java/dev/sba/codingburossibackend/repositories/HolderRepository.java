package dev.sba.codingburossibackend.repositories;

import dev.sba.codingburossibackend.model.Holder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HolderRepository extends JpaRepository<Holder, Long> {
    Holder findByName(String holderName);
}
