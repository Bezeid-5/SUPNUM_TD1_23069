package com.supnum.td1.repository;

import com.supnum.td1.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository  // ← Ajoutez cette annotation
public interface ServerRepository extends JpaRepository<Server, Long> {
    Optional<Server> findByName(String name);
    Optional<Server> findByIpAddress(String ipAddress);
    boolean existsByName(String name);
    boolean existsByIpAddress(String ipAddress);
}