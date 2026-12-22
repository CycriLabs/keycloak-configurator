package com.cycrilabs.keycloak.configurator.commands.export.control;

import java.util.Comparator;
import java.util.List;

import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.RealmRepresentation;

import com.cycrilabs.keycloak.configurator.commands.export.boundary.AbstractExporter;
import com.cycrilabs.keycloak.configurator.commands.export.entity.ExportEntitiesCommandConfiguration;
import com.cycrilabs.keycloak.configurator.shared.control.EntityTypeConverter;
import com.cycrilabs.keycloak.configurator.shared.control.KeycloakOptions;
import com.cycrilabs.keycloak.configurator.shared.entity.EntityType;

import io.quarkus.logging.Log;
import picocli.CommandLine;

@CommandLine.Command(name = "export-entities", mixinStandardHelpOptions = true)
public class ExportEntitiesCommand implements Runnable {
    private static final String REALM_MASTER = "master";

    @CommandLine.Mixin
    KeycloakOptions keycloakOptions;
    @CommandLine.Option(names = { "-r", "--realm" },
            description = "Realm name to export entities from. If not provided, all realms except 'master' are exported.")
    String realm;
    @CommandLine.Option(names = { "-c", "--client" },
            description = "Client name to export entities from.")
    String client;
    @CommandLine.Option(names = { "-t", "--entity-type" },
            description = "Entity type to export. If not provided, all entities of the realm & client are exported.",
            converter = EntityTypeConverter.class)
    EntityType entityType;
    @CommandLine.Option(names = { "-n", "--entity-name" },
            description = "Name of the entity to export. If not provided, all entities of the given type are exported.")
    String entityName;
    @CommandLine.Option(names = { "-o", "--output" }, defaultValue = "./",
            description = "Output directory for generate files.")
    String outputDirectory;

    @Inject
    ExportEntitiesCommandConfiguration configuration;
    @Inject
    Keycloak keycloak;
    @Inject
    Instance<AbstractExporter> exporters;

    @Override
    public void run() {
        if (configuration.getEntityType() != null) {
            Log.infof("Exporting entities of type '%s' only.",
                    configuration.getEntityType().getName());
        } else {
            Log.infof("Exporting all entities.");
        }

        final List<AbstractExporter> sortedExporters = exporters.stream()
                .sorted(Comparator.comparingInt(AbstractExporter::getPriority))
                .toList();
        for (final String realmName : getRealmNames()) {
            sortedExporters.forEach(exporter -> exporter.export(realmName));
        }
    }

    private List<String> getRealmNames() {
        // the name of a realm already identifies the realm to export
        if (configuration.getEntityType() == EntityType.REALM
                && configuration.getEntityName() != null) {
            return List.of(configuration.getEntityName());
        }
        if (configuration.getRealmName() != null) {
            return List.of(configuration.getRealmName());
        }
        return keycloak.realms()
                .findAll()
                .stream()
                .map(RealmRepresentation::getRealm)
                .filter(realmName -> !REALM_MASTER.equals(realmName))
                .toList();
    }
}
