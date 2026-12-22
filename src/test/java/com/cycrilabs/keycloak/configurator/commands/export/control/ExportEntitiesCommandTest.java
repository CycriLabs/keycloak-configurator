package com.cycrilabs.keycloak.configurator.commands.export.control;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.cycrilabs.keycloak.configurator.KeycloakTestServer;
import com.cycrilabs.keycloak.configurator.shared.control.JsonUtil;

import tools.jackson.databind.JsonNode;

import io.quarkus.test.junit.main.Launch;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;

@QuarkusMainTest
class ExportEntitiesCommandTest {
    private static boolean configured;

    @TempDir
    Path output;

    @BeforeEach
    void setUp(final QuarkusMainLauncher launcher) {
        if (!configured) {
            KeycloakTestServer.configure(launcher);
            configured = true;
        }
    }

    @Test
    @Launch(value = "export-entities", exitCode = 2)
    void shouldError_MissingParameters(final LaunchResult result) {
        Assertions.assertTrue(result.getErrorOutput().contains("Missing required options"));
    }

    @Test
    void shouldExportAllEntityTypesOfRealm(final QuarkusMainLauncher launcher) throws IOException {
        export(launcher, "-r", "realm-a");

        final Set<String> files = exportedFiles();
        Assertions.assertTrue(files.contains("realm-a/realms/realm-a.json"));
        Assertions.assertTrue(files.contains("realm-a/clients/blog.json"));
        Assertions.assertTrue(files.contains("realm-a/client-roles/blog/posts-create.json"));
        Assertions.assertTrue(files.contains("realm-a/realm-roles/blog-administration.json"));
        Assertions.assertTrue(files.contains("realm-a/groups/cycrilabs.json"));
        Assertions.assertTrue(files.contains("realm-a/users/alice@maildrop.cc.json"));
        Assertions.assertTrue(files.stream().anyMatch(f -> f.startsWith("realm-a/components/")));
    }

    @Test
    void shouldExportContentOfEntities(final QuarkusMainLauncher launcher) {
        export(launcher, "-r", "realm-a");

        final JsonNode realm = read("realm-a/realms/realm-a.json");
        Assertions.assertEquals("realm-a", realm.path("realm").asString());
        // the server rejects the realm on import if this property is named differently
        Assertions.assertEquals(600, realm.path("oauth2DeviceCodeLifespan").asInt());
        Assertions.assertEquals("blog",
                read("realm-a/clients/blog.json").path("clientId").asString());
        Assertions.assertEquals("posts-create",
                read("realm-a/client-roles/blog/posts-create.json").path("name").asString());
    }

    @Test
    void shouldOnlyExportGivenEntityType(final QuarkusMainLauncher launcher) throws IOException {
        export(launcher, "-r", "realm-a", "-t", "client");

        final Set<String> files = exportedFiles();
        Assertions.assertTrue(files.contains("realm-a/clients/blog.json"));
        Assertions.assertTrue(files.contains("realm-a/clients/account.json"));
        Assertions.assertTrue(files.stream().allMatch(f -> f.startsWith("realm-a/clients/")));
    }

    @Test
    void shouldOnlyExportGivenEntity(final QuarkusMainLauncher launcher) throws IOException {
        export(launcher, "-r", "realm-a", "-t", "client", "-n", "blog");

        Assertions.assertEquals(Set.of("realm-a/clients/blog.json"), exportedFiles());
    }

    @Test
    void shouldOnlyExportRolesOfGivenClient(final QuarkusMainLauncher launcher)
            throws IOException {
        export(launcher, "-r", "realm-a", "-t", "client-role", "-c", "blog");

        final Set<String> files = exportedFiles();
        Assertions.assertTrue(files.contains("realm-a/client-roles/blog/posts-create.json"));
        Assertions.assertTrue(
                files.stream().allMatch(f -> f.startsWith("realm-a/client-roles/blog/")));
    }

    private void export(final QuarkusMainLauncher launcher, final String... options) {
        final LaunchResult result = KeycloakTestServer.launch(launcher, "export-entities",
                Stream.concat(Stream.of("-o", output.toString()), Stream.of(options))
                        .toArray(String[]::new));
        Assertions.assertEquals(0, result.exitCode());
    }

    private Set<String> exportedFiles() throws IOException {
        try (Stream<Path> files = Files.walk(output)) {
            return files.filter(Files::isRegularFile)
                    .map(file -> output.relativize(file).toString().replace('\\', '/'))
                    .collect(Collectors.toSet());
        }
    }

    private JsonNode read(final String file) {
        return JsonUtil.readTree(JsonUtil.loadJsonFromPath(output.resolve(file)));
    }
}
