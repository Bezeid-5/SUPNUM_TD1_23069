package com.supnum.td1.repository;

import com.supnum.td1.shared.entity.ServerEntity;  // ← CHANGÉ
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ServerRepository extends JpaRepository<ServerEntity, Long> {  // ← ServerEntity
    Optional<ServerEntity> findByName(String name);  // ← ServerEntity
    Optional<ServerEntity> findByIpAddress(String ipAddress);  // ← ServerEntity
    boolean existsByName(String name);
    boolean existsByIpAddress(String ipAddress);
}