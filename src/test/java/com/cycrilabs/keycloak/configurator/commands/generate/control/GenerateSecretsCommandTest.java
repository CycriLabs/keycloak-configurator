package com.cycrilabs.keycloak.configurator.commands.generate.control;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.cycrilabs.keycloak.configurator.KeycloakTestServer;

import io.quarkus.test.junit.main.Launch;
import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;
import io.quarkus.test.junit.main.QuarkusMainTest;

@Order(2)
@QuarkusMainTest
class GenerateSecretsCommandTest {
    @Test
    @Launch(value = "rotate-secrets", exitCode = 2)
    public void shouldError_MissingParameters(final LaunchResult result) {
        Assertions.assertTrue(result.getErrorOutput().contains("Missing required options"));
    }

    @Test
    public void shouldRotateSecrete(final QuarkusMainLauncher launcher) {
        KeycloakTestServer.configure(launcher);
        final LaunchResult result = KeycloakTestServer.launch(launcher, "rotate-secrets",
                "-r", "realm-a");

        Assertions.assertEquals(0, result.exitCode());
        Assertions.assertTrue(result.getOutput().contains("Generated secrets for 1 clients"));
    }
}
