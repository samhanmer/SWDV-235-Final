package edu.cwi;

import io.javalin.security.RouteRole; // Simply put the only two roles in the DB here

public enum AppRole implements RouteRole {
    CUSTOMER,
    ADMIN
}
