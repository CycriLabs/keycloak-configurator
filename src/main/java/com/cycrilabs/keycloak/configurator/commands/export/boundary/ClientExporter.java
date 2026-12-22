package com.cycrilabs.keycloak.configurator.commands.export.boundary;

import jakarta.enterprise.context.ApplicationScoped;

import com.cycrilabs.keycloak.configurator.shared.control.JsonUtil;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;

@ApplicationScoped
public class ClientExporter extends AbstractExporter {
    @Override
    public EntityType getType() {
        return EntityType.CLIENT;
    }

    @Override
    protected void exportEntity(final String realmName, final String entityName) {
        keycloak.realm(realmName)
                .clients()
                .findAll()
                .stream()
                .filter(client -> client.getClientId().equals(entityName))
                .forEach(client -> {
                    Log.infof("Exporting client '%s'.", client.getClientId());
                    writeFile(JsonUtil.toJson(client), client.getClientId(), realmName);
                });
    }

    @Override
    protected void exportEntities(final String realmName) {
        keycloak.realm(realmName)
                .clients()
                .findAll()
                .forEach(client -> {
                    Log.infof("Exporting client '%s'.", client.getClientId());
                    writeFile(JsonUtil.toJson(client), client.getClientId(), realmName);
                });
    }
}
