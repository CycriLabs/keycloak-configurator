package com.cycrilabs.keycloak.configurator.commands.export.boundary;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;

import org.apache.commons.lang3.StringUtils;
import org.keycloak.representations.idm.ClientRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;

import com.cycrilabs.keycloak.configurator.shared.control.JsonUtil;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;

@ApplicationScoped
public class ClientRoleExporter extends AbstractExporter {
    @Override
    public EntityType getType() {
        return EntityType.CLIENT_ROLE;
    }

    @Override
    protected void exportEntity(final String realmName, final String entityName) {
        if (StringUtils.isNotBlank(configuration.getClient())) {
            keycloak.realm(realmName)
                    .clients()
                    .findByClientId(configuration.getClient())
                    .stream()
                    .findFirst()
                    .ifPresent(client -> exportEntity(realmName, entityName, client));
        } else {
            keycloak.realm(realmName)
                    .clients()
                    .findAll()
                    .forEach(client -> {
                        try {
                            exportEntity(realmName, entityName, client);
                        } catch (final NotFoundException e) {
                            Log.debugf("Client '%s' of realm '%s' has no role '%s'.",
                                    client.getClientId(), realmName, entityName);
                        }
                    });
        }
    }

    private void exportEntity(final String realmName, final String entityName,
            final ClientRepresentation client) {
        final RoleRepresentation entity = keycloak.realm(realmName)
                .clients()
                .get(client.getId())
                .roles()
                .get(entityName)
                .toRepresentation();
        Log.infof("Exporting client role '%s'.", entity.getName());
        writeFile(JsonUtil.toJson(entity), entity.getName(), realmName, client.getClientId());
    }

    @Override
    protected void exportEntities(final String realmName) {
        if (StringUtils.isNotBlank(configuration.getClient())) {
            keycloak.realm(realmName)
                    .clients()
                    .findByClientId(configuration.getClient())
                    .stream()
                    .findFirst()
                    .ifPresent(client -> exportEntities(realmName, client));
        } else {
            keycloak.realm(realmName)
                    .clients()
                    .findAll()
                    .forEach(client -> exportEntities(realmName, client));
        }
    }

    private void exportEntities(final String realmName, final ClientRepresentation client) {
        keycloak.realm(realmName)
                .clients()
                .get(client.getId())
                .roles()
                .list()
                .forEach(entity -> {
                    Log.infof("Exporting client role '%s' for client '%s'.", entity.getName(),
                            client.getClientId());
                    writeFile(JsonUtil.toJson(entity), entity.getName(),
                            realmName, client.getClientId());
                });
    }
}
