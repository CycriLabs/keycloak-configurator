package com.cycrilabs.keycloak.configurator.commands.export.boundary;

import jakarta.enterprise.context.ApplicationScoped;

import org.keycloak.representations.idm.RoleRepresentation;

import com.cycrilabs.keycloak.configurator.shared.control.JsonUtil;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;

@ApplicationScoped
public class RealmRoleExporter extends AbstractExporter {
    @Override
    public EntityType getType() {
        return EntityType.REALM_ROLE;
    }

    @Override
    protected void exportEntity(final String realmName, final String entityName) {
        final RoleRepresentation entity = keycloak.realm(realmName)
                .roles()
                .get(entityName)
                .toRepresentation();
        Log.infof("Exporting realm role '%s'.", entity.getName());
        writeFile(JsonUtil.toJson(entity), entity.getName(), realmName);
    }

    @Override
    protected void exportEntities(final String realmName) {
        keycloak.realm(realmName)
                .roles()
                .list()
                .forEach(entity -> {
                    Log.infof("Exporting realm role '%s'.", entity.getName());
                    writeFile(JsonUtil.toJson(entity), entity.getName(), realmName);
                });
    }
}
