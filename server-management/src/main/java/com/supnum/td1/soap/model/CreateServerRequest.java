package com.supnum.td1.soap.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "name",
    "ipAddress"
})
@XmlRootElement(name = "createServerRequest")
public class CreateServerRequest {

    @XmlElement(required = true)
    protected String name;
    
    @XmlElement(required = true)
    protected String ipAddress;

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String value) { this.ipAddress = value; }
}