package com.supnum.td1.rest.controller;

import com.supnum.td1.shared.entity.ServerEntity;  // ← Changé
import com.supnum.td1.shared.service.ServerService; // ← Changé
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

    @GetMapping("/test")
    public String test() {
        return "API Server is working! Timestamp: " + System.currentTimeMillis();
    }
    
    @PostMapping
    public ResponseEntity<ServerEntity> createServer(@RequestBody ServerEntity server) {  // ← ServerEntity
        ServerEntity newServer = serverService.createServer(server);
        return ResponseEntity.status(HttpStatus.CREATED).body(newServer);
    }
    
    @GetMapping
    public ResponseEntity<List<ServerEntity>> listServers() {  // ← ServerEntity
        List<ServerEntity> servers = serverService.listServers();
        return ResponseEntity.ok(servers);
    }
    
    @PutMapping("/{id}/rename")
    public ResponseEntity<ServerEntity> renameServer(  // ← ServerEntity
            @PathVariable Long id, 
            @RequestParam String newName) {
        ServerEntity server = serverService.renameServer(id, newName);
        return ResponseEntity.ok(server);
    }
    
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        Boolean status = serverService.getServerStatus(id);
        return ResponseEntity.ok(status);
    }
    
    @PutMapping("/{id}/start")
    public ResponseEntity<ServerEntity> startServer(@PathVariable Long id) {  // ← ServerEntity
        ServerEntity server = serverService.startServer(id);
        return ResponseEntity.ok(server);
    }
    
    @PutMapping("/{id}/stop")
    public ResponseEntity<ServerEntity> stopServer(@PathVariable Long id) {  // ← ServerEntity
        ServerEntity server = serverService.stopServer(id);
        return ResponseEntity.ok(server);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}