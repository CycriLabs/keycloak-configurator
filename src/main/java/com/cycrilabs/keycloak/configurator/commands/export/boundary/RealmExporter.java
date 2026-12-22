package com.cycrilabs.keycloak.configurator.commands.export.boundary;

import jakarta.enterprise.context.ApplicationScoped;

import org.keycloak.representations.idm.RealmRepresentation;

import com.cycrilabs.keycloak.configurator.shared.control.JsonUtil;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;

@ApplicationScoped
public class RealmExporter extends AbstractExporter {
    @Override
    public EntityType getType() {
        return EntityType.REALM;
    }

    @Override
    protected void exportEntity(final String realmName, final String entityName) {
        // the name may belong to an entity of another type, e.g. if no entity type is given
        if (realmName.equals(entityName)) {
            exportEntities(realmName);
        }
    }

    @Override
    protected void exportEntities(final String realmName) {
        final RealmRepresentation entity = keycloak.realm(realmName).toRepresentation();
        Log.infof("Exporting realm '%s'.", entity.getRealm());
        writeFile(JsonUtil.toJson(entity), entity.getRealm(), entity.getRealm());
    }
}
