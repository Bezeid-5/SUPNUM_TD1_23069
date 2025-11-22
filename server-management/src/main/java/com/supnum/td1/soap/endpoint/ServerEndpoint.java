package com.supnum.td1.soap.endpoint;

import com.supnum.td1.shared.entity.ServerEntity;
import com.supnum.td1.shared.service.ServerService;
import com.supnum.td1.soap.model.CreateServerRequest;
import com.supnum.td1.soap.model.CreateServerResponse;
import com.supnum.td1.soap.model.DeleteServerRequest;
import com.supnum.td1.soap.model.DeleteServerResponse;
import com.supnum.td1.soap.model.GetAllServersRequest;
import com.supnum.td1.soap.model.GetAllServersResponse;
import com.supnum.td1.soap.model.GetServerRequest;
import com.supnum.td1.soap.model.GetServerResponse;
import com.supnum.td1.soap.model.GetServerStatusRequest;
import com.supnum.td1.soap.model.GetServerStatusResponse;
import com.supnum.td1.soap.model.RenameServerRequest;
import com.supnum.td1.soap.model.RenameServerResponse;
import com.supnum.td1.soap.model.Server;
import com.supnum.td1.soap.model.StartServerRequest;
import com.supnum.td1.soap.model.StartServerResponse;
import com.supnum.td1.soap.model.StopServerRequest;
import com.supnum.td1.soap.model.StopServerResponse;
import org.springframework.stereotype.Component;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@Component
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.td1/soap";

    private final ServerService serverService;

    public ServerEndpoint(ServerService serverService) {
        this.serverService = serverService;
        System.out.println("=== SERVER ENDPOINT CONSTRUCTEUR ===");
        System.out.println("Namespace: " + NAMESPACE_URI);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        System.out.println("=== CREATE SERVER ENDPOINT APPELE ===");
        System.out.println("Nom: " + request.getName());
        System.out.println("IP: " + request.getIpAddress());

        CreateServerResponse response = new CreateServerResponse();

        try {
            ServerEntity serverEntity = new ServerEntity();
            serverEntity.setName(request.getName());
            serverEntity.setIpAddress(request.getIpAddress());
            serverEntity.setStatus(false);

            ServerEntity savedEntity = serverService.createServer(serverEntity);
            System.out.println("Serveur créé avec ID: " + savedEntity.getId());

            Server serverSoap = new Server();
            serverSoap.setId(savedEntity.getId());
            serverSoap.setName(savedEntity.getName());
            serverSoap.setIpAddress(savedEntity.getIpAddress());
            serverSoap.setStatus(savedEntity.getStatus());

            response.setServer(serverSoap);

        } catch (Exception e) {
            System.out.println("ERREUR: " + e.getMessage());
            throw new RuntimeException("Erreur création serveur: " + e.getMessage());
        }

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerRequest")
    @ResponsePayload
    public GetServerResponse getServer(@RequestPayload GetServerRequest request) {
        ServerEntity serverEntity = serverService.getServerById(request.getId());
        GetServerResponse response = new GetServerResponse();
        response.setServer(toSoapServer(serverEntity));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllServersRequest")
    @ResponsePayload
    public GetAllServersResponse listServers(@RequestPayload GetAllServersRequest request) {
        GetAllServersResponse response = new GetAllServersResponse();
        serverService.listServers().forEach(entity -> response.getServers().add(toSoapServer(entity)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        ServerEntity updated = serverService.renameServer(request.getId(), request.getNewName());
        RenameServerResponse response = new RenameServerResponse();
        response.setServer(toSoapServer(updated));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        ServerEntity started = serverService.startServer(request.getId());
        StartServerResponse response = new StartServerResponse();
        response.setServer(toSoapServer(started));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        ServerEntity stopped = serverService.stopServer(request.getId());
        StopServerResponse response = new StopServerResponse();
        response.setServer(toSoapServer(stopped));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        serverService.deleteServer(request.getId());
        DeleteServerResponse response = new DeleteServerResponse();
        response.setSuccess(true);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getServerStatus(@RequestPayload GetServerStatusRequest request) {
        Boolean status = serverService.getServerStatus(request.getId());
        GetServerStatusResponse response = new GetServerStatusResponse();
        response.setStatus(status);
        return response;
    }

    private Server toSoapServer(ServerEntity entity) {
        Server serverSoap = new Server();
        serverSoap.setId(entity.getId());
        serverSoap.setName(entity.getName());
        serverSoap.setIpAddress(entity.getIpAddress());
        serverSoap.setStatus(entity.getStatus());
        return serverSoap;
    }
}