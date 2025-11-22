package com.supnum.td1.soap.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "server", propOrder = {
    "id",
    "name", 
    "ipAddress",
    "status"
})
public class Server {

    protected Long id;
    
    @XmlElement(required = true)
    protected String name;
    
    @XmlElement(required = true)
    protected String ipAddress;
    
    protected Boolean status;

    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String value) { this.ipAddress = value; }
    
    public Boolean getStatus() { return status; }
    public void setStatus(Boolean value) { this.status = value; }
}