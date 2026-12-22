package com.cycrilabs.keycloak.configurator.commands.configure.control;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.cycrilabs.keycloak.configurator.KeycloakTestServer;

import io.quarkus.test.junit.main.Launch;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;

@Order(1)
@QuarkusMainTest
class ConfigureCommandTest {
    @Test
    @Launch(value = "configure", exitCode = 2)
    public void shouldError_MissingParameters(final LaunchResult result) {
        Assertions.assertTrue(result.getErrorOutput().contains("Missing required options"));
    }

    @Test
    public void shouldConfigureRealms(final QuarkusMainLauncher launcher) {
        final LaunchResult result = KeycloakTestServer.launch(launcher, "configure",
                "-c", "./src/test/resources/configuration");

        Assertions.assertEquals(0, result.exitCode());
        final String output = result.getOutput();
        Assertions.assertTrue(output.contains("Executing importer 'RealmImporter'"));
        Assertions.assertTrue(output.contains("Executing importer 'ComponentImporter'"));
        Assertions.assertTrue(output.contains("Executing importer 'ClientScopeMappingImporter'"));
        Assertions.assertTrue(output.contains(
                "Added realm roles [blog-administration] to the scope of client 'blog' of realm 'realm-a'."));
        Assertions.assertTrue(output.contains(
                "Added client roles [view-users] of client 'realm-management' to the scope of client 'blog' of realm 'realm-a'."));
    }
}
