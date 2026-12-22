package com.cycrilabs.keycloak.configurator;

import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;

import io.quarkus.test.junit.main.LaunchResult;
import io.quarkus.test.junit.main.QuarkusMainLauncher;

/**
 * The Keycloak server the command tests run against. It is started by {@code cli.sh --start}.
 * <p>
 * The tests modify the server. Set the environment variable {@code KC_PORT}, which the
 * docker-compose.yml uses as well, if another Keycloak already runs on port 8080.
 */
public final class KeycloakTestServer {
    public static final String URL =
            "http://localhost:" + System.getenv().getOrDefault("KC_PORT", "8080");

    private KeycloakTestServer() {
    }

    /**
     * Launches the given command with the connection options of the test server.
     */
    public static LaunchResult launch(final QuarkusMainLauncher launcher, final String command,
            final String... options) {
        return launcher.launch(Stream.concat(
                Stream.of(command, "-s", URL, "-u", "keycloak", "-p", "root"),
                Stream.of(options)).toArray(String[]::new));
    }

    /**
     * Imports the test configuration, so that a test does not depend on the execution order.
     */
    public static void configure(final QuarkusMainLauncher launcher) {
        final LaunchResult result =
                launch(launcher, "configure", "-c", "./src/test/resources/configuration");
        Assertions.assertEquals(0, result.exitCode());
    }
}
