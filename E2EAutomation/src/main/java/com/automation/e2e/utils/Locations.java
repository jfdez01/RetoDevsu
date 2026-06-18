package com.automation.e2e.utils;

public enum Locations {
    USER_DIR("user.dir"),
    CONFIG_PROPERTIES("//src//test//resources//config.properties"),
    JSON_USERS("//json//users.json"),
    JSON_MENUS("//json//menu.json");

    private String msn;

    private Locations(String msn) {

        this.msn = msn;
    }

    public String getMsn() {

        return msn;
    }
}
