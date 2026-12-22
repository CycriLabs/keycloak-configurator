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

    @Test
    void shouldOnlyExportGivenRealm(final QuarkusMainLauncher launcher) throws IOException {
        export(launcher, "-r", "realm-a");

        Assertions.assertEquals(Set.of("realm-a"), exportedRealms());
    }

    @Test
    void shouldExportAllRealmsExceptMaster_NoRealmGiven(final QuarkusMainLauncher launcher)
            throws IOException {
        export(launcher);

        final Set<String> files = exportedFiles();
        Assertions.assertTrue(files.contains("realm-a/realms/realm-a.json"));
        Assertions.assertTrue(files.contains("realm-a/clients/blog.json"));
        Assertions.assertTrue(files.contains("realm-a/users/alice@maildrop.cc.json"));
        Assertions.assertTrue(files.contains("realm-b/realms/realm-b.json"));
        Assertions.assertTrue(files.contains("realm-b/clients/projects.json"));
        Assertions.assertTrue(
                files.contains("realm-b/client-roles/projects/projects-create.json"));
        Assertions.assertTrue(files.contains("realm-b/users/bob@maildrop.cc.json"));
        Assertions.assertFalse(exportedRealms().contains("master"));
    }

    @Test
    void shouldExportMaster_RealmGivenExplicitly(final QuarkusMainLauncher launcher)
            throws IOException {
        export(launcher, "-r", "master", "-t", "realm");

        Assertions.assertEquals(Set.of("master/realms/master.json"), exportedFiles());
    }

    @Test
    void shouldExportGivenEntityOfAllRealms_EntityIsMissingInSomeRealms(
            final QuarkusMainLauncher launcher) throws IOException {
        export(launcher, "-t", "realm-role", "-n", "projects-administration");

        Assertions.assertEquals(Set.of("realm-b/realm-roles/projects-administration.json"),
                exportedFiles());
    }

    @Test
    void shouldExportGivenClientRole_RoleIsMissingInSomeClients(
            final QuarkusMainLauncher launcher) throws IOException {
        export(launcher, "-r", "realm-a", "-t", "client-role", "-n", "posts-create");

        Assertions.assertEquals(Set.of("realm-a/client-roles/blog/posts-create.json"),
                exportedFiles());
    }

    @Test
    void shouldOnlyExportGivenRealm_RealmGivenAsEntityName(final QuarkusMainLauncher launcher)
            throws IOException {
        export(launcher, "-t", "realm", "-n", "realm-b");

        Assertions.assertEquals(Set.of("realm-b/realms/realm-b.json"), exportedFiles());
    }

    @Test
    void shouldFail_GivenRealmDoesNotExist(final QuarkusMainLauncher launcher)
            throws IOException {
        final LaunchResult result = KeycloakTestServer.launch(launcher, "export-entities", "-r",
                "realm-unknown", "-o", output.toString());

        Assertions.assertEquals(1, result.exitCode());
        Assertions.assertEquals(Set.of(), exportedFiles());
    }

    @Test
    void shouldFail_RealmGivenAsEntityNameDoesNotExist(final QuarkusMainLauncher launcher) {
        final LaunchResult result = KeycloakTestServer.launch(launcher, "export-entities", "-t",
                "realm", "-n", "realm-unknown", "-o", output.toString());

        Assertions.assertEquals(1, result.exitCode());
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

    private Set<String> exportedRealms() throws IOException {
        return exportedFiles().stream()
                .map(file -> file.substring(0, file.indexOf('/')))
                .collect(Collectors.toSet());
    }

    private JsonNode read(final String file) {
        return JsonUtil.readTree(JsonUtil.loadJsonFromPath(output.resolve(file)));
    }
}
