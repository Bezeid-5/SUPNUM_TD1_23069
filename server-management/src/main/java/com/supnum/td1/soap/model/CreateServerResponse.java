package com.supnum.td1.soap.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "server"
})
@XmlRootElement(name = "createServerResponse")
public class CreateServerResponse {

    @XmlElement(required = true)
    protected Server server;

    public Server getServer() { return server; }
    public void setServer(Server value) { this.server = value; }
}