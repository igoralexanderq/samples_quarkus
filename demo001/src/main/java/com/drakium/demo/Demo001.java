package com.drakium.demo;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/demo001")
public class Demo001 {

    @GET
    @Produces({MediaType.TEXT_PLAIN})
    public String hello() {
        return "Hello RESTEasy";
    }
}
