package com.supnum.td1.soap.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
        "servers"
})
@XmlRootElement(name = "getAllServersResponse")
public class GetAllServersResponse {

    @XmlElement(name = "servers", required = true)
    protected List<Server> servers;

    public List<Server> getServers() {
        if (servers == null) {
            servers = new ArrayList<>();
        }
        return this.servers;
    }
}
