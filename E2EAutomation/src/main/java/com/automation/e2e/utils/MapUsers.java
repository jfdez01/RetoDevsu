package com.automation.e2e.utils;

import com.automation.e2e.models.Users;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MapUsers {
    PropertiesJson json = new PropertiesJson();
    Users users = new Users();
    private static final Logger LOGGER = LoggerFactory.getLogger(MapUsers.class);
    private static final String USER_ADMIN = "userAdmin";
    private static final String PASS_ADMIN = "passwordAdmin";

    public Users init() {
        try {
            users.setUserAdmin(json.getJson(USER_ADMIN, Locations.JSON_USERS.getMsn()));
            users.setPasswordAdmin(json.getJson(PASS_ADMIN, Locations.JSON_USERS.getMsn()));

        } catch (Exception e) {
            LOGGER.error("SEE THE JSON");
        }

        return users;
    }


}
