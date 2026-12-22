package com.cycrilabs.keycloak.configurator.commands.export.boundary;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;

import org.keycloak.admin.client.resource.UsersResource;

import com.cycrilabs.keycloak.configurator.shared.control.JsonUtil;
import com.cycrilabs.keycloak.configurator.shared.control.PagingUtil;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;

@ApplicationScoped
public class UserExporter extends AbstractExporter {
    @Override
    public EntityType getType() {
        return EntityType.USER;
    }

    @Override
    protected void exportEntity(final String realmName, final String entityName) {
        keycloak.realm(realmName)
                .users()
                .search(entityName)
                .forEach(user -> {
                    Log.infof("Exporting user '%s'.", user.getUsername());
                    writeFile(JsonUtil.toJson(user), user.getUsername(), realmName);
                });
    }

    @Override
    protected void exportEntities(final String realmName) {
        try {
            final UsersResource users = keycloak.realm(realmName).users();
            PagingUtil.listAll(users::list)
                    .forEach(user -> {
                        Log.infof("Exporting user '%s'.", user.getUsername());
                        writeFile(JsonUtil.toJson(user), user.getUsername(), realmName);
                    });
        } catch (final WebApplicationException e) {
            // if the user export fails, log the error and continue
            // this may be the case when e.g. testing local with an incomplete LDAP configuration
            Log.error("Error exporting users", e);
        }
    }
}
