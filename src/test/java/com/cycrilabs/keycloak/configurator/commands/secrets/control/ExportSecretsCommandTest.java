package com.cycrilabs.keycloak.configurator.commands.secrets.control;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.cycrilabs.keycloak.configurator.KeycloakTestServer;

import io.quarkus.test.junit.main.Launch;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;

@QuarkusMainTest
class ExportSecretsCommandTest {
    private static boolean configured;

    @TempDir
    Path templates;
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
    @Launch(value = "export-secrets", exitCode = 2)
    void shouldError_MissingParameters(final LaunchResult result) {
        Assertions.assertTrue(result.getErrorOutput().contains("Missing required options"));
    }

    @Test
    void shouldResolveVariablesOfTemplate(final QuarkusMainLauncher launcher) throws IOException {
        Files.writeString(templates.resolve("client_id.env"), """
                $realm
                $auth_server_url
                $client_id
                $client.clientId
                $secret
                $clients["blog"].secret
                """);

        exportSecrets(launcher, "-n", "blog");

        final List<String> lines = Files.readAllLines(output.resolve("blog.env"));
        Assertions.assertEquals(List.of("realm-a", KeycloakTestServer.URL, "blog", "blog"),
                lines.subList(0, 4));
        final String secret = lines.get(4);
        Assertions.assertFalse(secret.isBlank());
        Assertions.assertFalse(secret.startsWith("$"));
        Assertions.assertEquals(secret, lines.get(5));
    }

    @Test
    void shouldOnlyExportGivenClients(final QuarkusMainLauncher launcher) throws IOException {
        Files.writeString(templates.resolve("client_id.env"), "$secret");

        exportSecrets(launcher, "-n", "blog");

        Assertions.assertEquals(List.of("blog.env"), exportedFiles());
    }

    @Test
    void shouldPreferTemplateOfClient(final QuarkusMainLauncher launcher) throws IOException {
        Files.writeString(templates.resolve("client_id.env"), "generic");
        Files.writeString(templates.resolve("blog.env"), "specific");

        exportSecrets(launcher);

        Assertions.assertEquals("specific", Files.readString(output.resolve("blog.env")));
    }

    private void exportSecrets(final QuarkusMainLauncher launcher, final String... options) {
        final LaunchResult result = KeycloakTestServer.launch(launcher, "export-secrets",
                Stream.concat(Stream.of("-r", "realm-a", "-c", templates.toString(), "-o",
                        output.toString()), Stream.of(options)).toArray(String[]::new));
        Assertions.assertEquals(0, result.exitCode());
    }

    private List<String> exportedFiles() throws IOException {
        try (Stream<Path> files = Files.list(output)) {
            return files.map(file -> file.getFileName().toString()).sorted().toList();
        }
    }
}
