package com.supnum.td1.shared.service;

import com.supnum.td1.shared.entity.ServerEntity;  // ← CHANGÉ
import com.supnum.td1.repository.ServerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ServerService {

    private final ServerRepository serverRepository;

    public ServerService(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }

    // Toutes les méthodes utilisent ServerEntity maintenant
    public ServerEntity createServer(ServerEntity server) {
        if (server.getStatus() == null) {
            server.setStatus(false);
        }
        return serverRepository.save(server);
    }

    public List<ServerEntity> listServers() {
        return serverRepository.findAll();
    }

    public ServerEntity renameServer(Long id, String newName) {
        Optional<ServerEntity> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            ServerEntity server = optionalServer.get();
            server.setName(newName);
            return serverRepository.save(server);
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    public Boolean getServerStatus(Long id) {
        Optional<ServerEntity> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            return optionalServer.get().getStatus();
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    public ServerEntity startServer(Long id) {
        Optional<ServerEntity> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            ServerEntity server = optionalServer.get();
            server.setStatus(true);
            return serverRepository.save(server);
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    public ServerEntity stopServer(Long id) {
        Optional<ServerEntity> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            ServerEntity server = optionalServer.get();
            server.setStatus(false);
            return serverRepository.save(server);
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    public void deleteServer(Long id) {
        if (serverRepository.existsById(id)) {
            serverRepository.deleteById(id);
        } else {
            throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
        }
    }

    public ServerEntity getServerById(Long id) {
        return serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec l'id: " + id));
    }
}