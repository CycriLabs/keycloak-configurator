package com.cycrilabs.keycloak.configurator.commands.export.boundary;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;

import org.keycloak.admin.client.Keycloak;

import com.cycrilabs.keycloak.configurator.commands.export.entity.ExportEntitiesCommandConfiguration;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;

public abstract class AbstractExporter {
    @Inject
    protected ExportEntitiesCommandConfiguration configuration;
    @Inject
    protected Keycloak keycloak;

    public void writeFile(final String fileContent, final String name, final String realm) {
        writeFile(fileContent, name, realm, "");
    }

    public void writeFile(final String fileContent, final String name, final String realm,
            final String client) {
        final Path targetFile =
                Path.of(configuration.getOutputDirectory(), realm, getType().getDirectory(), client,
                        name + ".json");
        try {
            Files.createDirectories(targetFile.getParent());
            Files.writeString(targetFile, fileContent, StandardCharsets.UTF_8);
        } catch (final IOException e) {
            Log.errorf(e, "Failed to write file '%s'.", targetFile.toString());
        }
    }

    /**
     * Exports the configured entities of the given realm.
     *
     * @param realmName
     *         name of the realm to export from
     */
    public void export(final String realmName) {
        Log.infof("Executing exporter '%s' for realm '%s'.", getClass().getSimpleName(),
                realmName);

        if (configuration.getEntityType() != null && configuration.getEntityType() != getType()) {
            Log.infof("Skipping exporter '%s' for export type '%s'.", getClass().getSimpleName(),
                    configuration.getEntityType());
            return;
        }

        if (configuration.getEntityName() != null) {
            exportEntityIfExists(realmName, configuration.getEntityName());
        } else {
            exportEntities(realmName);
        }
    }

    private void exportEntityIfExists(final String realmName, final String entityName) {
        try {
            exportEntity(realmName, entityName);
        } catch (final NotFoundException e) {
            // when searching all realms, the entity does not have to exist in each of them, but a
            // realm that is requested by its name must exist
            if (configuration.getRealmName() != null || getType() == EntityType.REALM) {
                throw e;
            }
            Log.infof("Realm '%s' has no %s '%s'.", realmName, getType().getName(), entityName);
        }
    }

    public int getPriority() {
        return getType().getPriority();
    }

    public abstract EntityType getType();

    protected abstract void exportEntity(String realmName, String entityName);

    protected abstract void exportEntities(String realmName);
}
