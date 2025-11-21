package com.supnum.td1.shared.service;


import com.supnum.td1.model.Server;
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

    // Créer un serveur
    public Server createServer(Server server) {
        // S'assurer que le statut est false par défaut si non spécifié
        if (server.getStatus() == null) {
            server.setStatus(false);
        }
        return serverRepository.save(server);
    }

    // Lister tous les serveurs
    public List<Server> listServers() {
        return serverRepository.findAll();
    }

    // Renommer un serveur
    public Server renameServer(Long id, String newName) {
        Optional<Server> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            Server server = optionalServer.get();
            server.setName(newName);
            return serverRepository.save(server);
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    // Récupérer le statut
    public Boolean getServerStatus(Long id) {
        Optional<Server> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            return optionalServer.get().getStatus();
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    // Démarrer un serveur
    public Server startServer(Long id) {
        Optional<Server> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            Server server = optionalServer.get();
            server.setStatus(true); // true = démarré
            return serverRepository.save(server);
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    // Arrêter un serveur
    public Server stopServer(Long id) {
        Optional<Server> optionalServer = serverRepository.findById(id);
        if (optionalServer.isPresent()) {
            Server server = optionalServer.get();
            server.setStatus(false); // false = arrêté
            return serverRepository.save(server);
        }
        throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
    }

    // Supprimer un serveur
    public void deleteServer(Long id) {
        if (serverRepository.existsById(id)) {
            serverRepository.deleteById(id);
        } else {
            throw new RuntimeException("Serveur non trouvé avec l'id: " + id);
        }
    }

    // Méthode supplémentaire pour récupérer par ID
    public Server getServerById(Long id) {
        return serverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serveur non trouvé avec l'id: " + id));
    }
}