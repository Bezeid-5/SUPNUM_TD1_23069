package com.supnum.td1.controller;

import com.supnum.td1.model.Server;
import com.supnum.td1.service.ServerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class ServerController {
    
    private final ServerService serverService;
    
    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    // Ajoutez cette méthode pour tester
@GetMapping("/test")
public String test() {
    return "API Server is working! Timestamp: " + System.currentTimeMillis();
}
    
    // POST /api/servers - Créer un serveur
    @PostMapping
    public ResponseEntity<Server> createServer(@RequestBody Server server) {
        Server newServer = serverService.createServer(server);
        return ResponseEntity.status(HttpStatus.CREATED).body(newServer);
    }
    
    // GET /api/servers - Lister tous les serveurs
    @GetMapping
    public ResponseEntity<List<Server>> listServers() {
        List<Server> servers = serverService.listServers();
        return ResponseEntity.ok(servers);
    }
    
    // PUT /api/servers/{id}/rename - Renommer un serveur
    @PutMapping("/{id}/rename")
    public ResponseEntity<Server> renameServer(
            @PathVariable Long id, 
            @RequestParam String newName) {
        Server server = serverService.renameServer(id, newName);
        return ResponseEntity.ok(server);
    }
    
    // GET /api/servers/{id}/status - Récupérer le statut
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        Boolean status = serverService.getServerStatus(id);
        return ResponseEntity.ok(status);
    }
    
    // PUT /api/servers/{id}/start - Démarrer un serveur
    @PutMapping("/{id}/start")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        Server server = serverService.startServer(id);
        return ResponseEntity.ok(server);
    }
    
    // PUT /api/servers/{id}/stop - Arrêter un serveur
    @PutMapping("/{id}/stop")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        Server server = serverService.stopServer(id);
        return ResponseEntity.ok(server);
    }
    
    // DELETE /api/servers/{id} - Supprimer un serveur
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}