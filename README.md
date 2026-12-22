# Keycloak Configurator

The Keycloak Configurator allows to __configure__ Keycloak based on a set of
realms, clients, client-roles, etc. represented by JSON files (configuration-as-code).
In addition, it allows to __export secrets__ of all clients of a given realm based
on a set of provided secret templates.
Furthermore, it is possible to __export the configuration__ of Keycloak back to JSON
files, and to __diff__ a Keycloak instance against the local configuration without
modifying the server.

All communication happens via the
[Keycloak REST API](https://www.keycloak.org/docs-api/latest/rest-api/index.html).
Internally, it is done via the
[Quarkus Keycloak Java Admin Client](https://quarkus.io/guides/security-keycloak-admin-client).

## Versions

The configurator supports the following Keycloak API.

| Tool Version | Quarkus Version | Keycloak Admin Client Version |
|--------------|-----------------|-------------------------------|
| 3.0.x        | 3.24.5          | 26.0.6                        |
| 3.1.x        | 3.29.4          | 26.0.7                        |
| 3.2.x        | 3.29.4          | 26.0.7                        |
| 3.3.x        | 3.34.1          | 26.0.8                        |
| 3.4.x        | 3.34.1          | 26.0.8                        |
| 3.5.x        | 3.34.1          | 26.0.8                        |
| 3.6.x        | 4.0.2.1         | 26.0.13                       |

Previous to version 3.x, the Keycloak version itself is tracked:

| Tool Version | Quarkus Version | Keycloak Version |
|--------------|-----------------|------------------|
| 1.0.x        | 3.6.3           | 23.0.0           |
| 1.1.x        | 3.6.8           | 23.0.0           |
| 1.2.x        | 3.8.1           | 23.0.7           |
| 1.3.x        | 3.9.2           | 23.0.7           |
| 1.4.x        | 3.9.2           | 23.0.7           |
| 1.5.x        | 3.15.1          | 25.0.6           |
| 2.0.x        | 3.19.1          | 26.1.3           |
| 2.1.x        | 3.19.1          | 26.1.3           |

## Usage

The configurator prints out the help when executed with `-h` or `--help`. It
lists all commands that are available. Currently, five commands are supported:

* `configure` - Configures a Keycloak instance with a set of realms, clients, client-roles, etc.
* `diff` - Reports all differences between a Keycloak instance and the local configuration
* `export-secrets` - Exports secrets of all clients of the given realm
* `rotate-secrets` - Rotates secrets of all clients of the given realm
* `export-entities` - Exports entities of the given realm or all realms, optionally filtered by type or name

Each command supports a set of options that can be listed by executing it with `-h` or `--help`.

### Sub-Command `configure`

The `configure` sub-command allows to configure a Keycloak instance based on a set
of realms, clients, client-roles, etc. JSON configuration files. Each file represents
an entity of the Keycloak REST API. The following directory structure is expected:

```
├── configuration
│   ├── realm-a
│   │   ├── realms
│   │   │   ├── realm-a.json
│   │   ├── client-scopes
│   │   │   ├── client-scope-a.json
│   │   ├── clients
│   │   │   ├── client-a.json
│   │   ├── client-roles
│   │   │   ├── client-a
│   │   │   │   ├── role-a.json
│   │   ├── realm-roles
│   │   │   ├── realm-role-a.json
│   │   ├── service-account-client-roles
│   │   │   ├── service-account-client-a
│   │   │   │   ├── role-a.json
│   │   ├── groups
│   │   │   ├── ...
│   │   ├── users
│   │   │   ├── ...
│   │   ├── service-account-realm-roles
│   │   │   ├── service-account-client-a
│   │   │   │   ├── realm-role-a.json
│   │   ├── components
│   │   │   ├── ...
│   │   ├── client-scope-mappings
│   │   │   ├── client-a
│   │   │   │   ├── scope-mappings.json
│   ├── realm-b
│   │   ├── realms
│   │   │   ├── realm-b.json
│   │   ├── clients
│   │   ├── ...
```

The directory may contain multiple subdirectories. Each subdirectory
represents one realm to be imported together with the respective configuration.
All directories containing one of the keywords shown above are treated as
configuration input.

Alternatively, a flat-file structure can be used. In this case, all configuration
files are placed in the same directory. The configurator then imports all files
in the directory. The respective entity type is determined based on the file name.
Type and name are separated by an underscore (`_`). For example:

```
├── configuration
│   ├── realm-a
│   │   ├── realms_realm-a.json
│   │   ├── client-scopes_client-scope-a.json
│   │   ├── clients_client-a.json
│   │   ├── client-roles_client-a_role-a.json
│   │   ├── realm-roles_realm-role-a.json
│   │   ├── service-account-client-roles_service-account-client-a_role-a.json
│   │   ├── groups_group-a.json
│   │   ├── users_user-a.json
│   │   ├── service-account-realm-roles_service-account-client-a_realm-role-a.json
│   │   ├── components_component-a.json
│   │   ├── client-scope-mappings_client-a_scope-mappings.json
│   ├── realm-b
│   │   ├── realms_realm-b.json
│   │   ├── clients_client-b.json
│   │   ├── ...
```

The following table lists all required and optional options of the `configure`
sub-command:

| Option                | Required | Description                                                                                       |
|-----------------------|----------|---------------------------------------------------------------------------------------------------|
| `-s`, `--server`      | yes      | The URL of the Keycloak server.                                                                   |
| `-u`, `--username`    | yes      | The username of the Keycloak admin user.                                                          |
| `-p`, `--password`    | yes      | The password of the Keycloak admin user. Can be omitted and read in via user input.               |
| `-c`, `--config`      | yes      | The path to the directory containing the configuration files.                                     |
| `-t`, `--entity-type` | no       | Allows to import only on specific entity type. Requires all prerequisites to be imported already. |
| `--flat-files`        | no       | Imports configuration files from a flat file directory structure.                                 |
| `--exit-on-error`     | no       | Exits the application directly when a configuration command error occurs.                         |

The following table lists all supported entity types and the corresponding directory
identifier to identifier configuration source directories:

| Entity Type                   | Directory identifier           | Description                            |
|-------------------------------|--------------------------------|----------------------------------------|
| `realm`                       | `realms`                       | A realm.                               |
| `client-scope`                | `client-scopes`                | A client scope.                        |
| `client`                      | `clients`                      | A client.                              |
| `client-role`                 | `client-roles`                 | A client role.                         |
| `realm-role`                  | `realm-roles`                  | A realm role.                          |
| `service-account-client-role` | `service-account-client-roles` | A service account client role mapping. |
| `group`                       | `groups`                       | A group.                               |
| `user`                        | `users`                        | A user.                                |
| `service-account-realm-role`  | `service-account-realm-roles`  | A service account realm role mapping.  |
| `component`                   | `components`                   | A component, e.g. LDAP provider.       |
| `client-scope-mapping`        | `client-scope-mappings`        | The scope mappings of a client.        |

Entities are imported as listed in the table above.

#### Client scope mappings

Client scope mappings define which roles a client may put into its tokens when
`fullScopeAllowed` is `false` (in the admin console: Clients → client → Client scopes →
dedicated scope → Scope). The client is taken from the directory name (nested structure)
or from the second part of the file name (flat structure). A file lists realm roles and
client roles, the latter keyed by the client id of the client that owns the roles:

```json
{
    "realm": [
        "realm-role-a"
    ],
    "client": {
        "realm-management": [
            "view-users",
            "manage-users"
        ]
    }
}
```

Mappings are only added, never removed. Roles or clients that cannot be found are reported
as errors.

The `configure`-command allows expanding a given set of variables. The following set
of variables is supported:

| Variable | Description                                                                                                                                        |
|----------|----------------------------------------------------------------------------------------------------------------------------------------------------|
| `env`    | A map of environment variables that start with the prefix `kcc`. The key of the map is the environment variable name based on Microprofile schema. |

To access environment variables, they must be prefixed with `kcc`. For example, to access
the environment variable `KCC_LDAP_BIND_PW=password`, the following can be used:

```json
{
    "type": "password",
    "value": "$env.KCC_LDAP_BIND_PW"
}
```

### Sub-Command `export-secrets`

The `export-secrets` sub-command allows to export secrets of all clients of the
given realm. The secrets are exported based on a set of provided secret templates.

The following table lists all required and optional options of the `export-secrets`
sub-command:

| Option               | Required | Description                                                                               |
|----------------------|----------|-------------------------------------------------------------------------------------------|
| `-s`, `--server`     | yes      | The URL of the Keycloak server.                                                           |
| `-u`, `--username`   | yes      | The username of the Keycloak admin user.                                                  |
| `-p`, `--password`   | yes      | The password of the Keycloak admin user. Can be omitted and read in via user input.       |
| `-r`, `--realm`      | yes      | The realm to export the secrets from.                                                     |
| `-c`, `--config`     | yes      | The path to the directory containing the secret templates.                                |
| `-o`, `--output`     | no       | The path to the directory where the secrets are exported to. Defaults to the working dir. |
| `-n`, `--client-ids` | no       | A comma-separated list of client ids to export the secrets from.                          |

The secret templates support expanding a given set of variables. The following set
of variables is supported:

| Variable          | Description                                                                                                                                        |
|-------------------|----------------------------------------------------------------------------------------------------------------------------------------------------|
| `auth_server_url` | The URL of the Keycloak server.                                                                                                                    |
| `realm`           | The realm of the client.                                                                                                                           |
| `client_id`       | The client id of the client.                                                                                                                       |
| `client`          | The Keycloak representation object of the current client being exported.                                                                           |
| `secret`          | The secret of the client.                                                                                                                          |
| `clients`         | The map of Keycloak representation objects of all clients belonging to the realm. The key of the map is the `clientId` of each client.             |
| `env`             | A map of environment variables that start with the prefix `kcc`. The key of the map is the environment variable name based on Microprofile schema. |

Variables must be placed within the secret template as `$variable`. For example:

```properties
QUARKUS_OIDC_CREDENTIALS_SECRET=$secret
```

The `client` variable is the Keycloak representation [ClientRepresentation](https://www.keycloak.org/docs-api/latest/rest-api/#ClientRepresentation).
All fields can be accessed as described in [Velocity References](https://velocity.apache.org/engine/2.3/user-guide.html#references),
for example:

```properties
QUARKUS_OIDC_CREDENTIALS_SECRET=$client.secret
```

To access environment variables, they must be prefixed with `kcc`. For example, to access
the environment variable `KCC_DATABASE_NAME=database`, the following can be used:

```properties
DATASOURCE_JDBC_URL=jdbc:postgresql://$env.KCC_DATABASE_NAME:5432
```

The same approach applies to the `clients` variable. For example, to access the secret
of a different client than the current one, the following can be used:

```properties
QUARKUS_OIDC_CREDENTIALS_SECRET=$secret
QUARKUS_OIDC_IDENTITY_SERVICE_SECRET=$clients["identity-service"].secret
```

The `client_id` variable can be used within the filename of secret templates as well.
In comparison to the usage in templates, the `$` must be omitted.
Each client is exported to a separate file then. Otherwise, multiple clients will
overwrite each other. For example, a possible name could be `client_id-oidc.env`.
If there are two clients, `client-a` and `client-b`, the following files are created:

- `client-a-oidc.env`
- `client-b-oidc.env`

It is possible to provide multiple secret templates at once. The configurator will
generate a file for each client and secret template combination. If a secret template
has the same name as an expanded file would have, this file has precedence. For example,
if the following secrets templates are provided for the clients `client-a` and `client-b`:

- `client-a-oidc.env`
- `client_id-oidc.env`
- `client_id-oidc.json`

The following files are created:

- `client-a-oidc.env` (based on `client-a-oidc.env`)
- `client-b-oidc.env` (based on `client_id-oidc.env`)
- `client-a-oidc.json` (based on `client_id-oidc.json`)
- `client-b-oidc.json` (based on `client_id-oidc.json`)

### Sub-Command `rotate-secrets`

The `rotate-secrets` sub-command allows to rotate secrets of all clients of the
given realm.

The following table lists all required and optional options of the `rotate-secrets`
sub-command:

| Option             | Required | Description                                                                         |
|--------------------|----------|-------------------------------------------------------------------------------------|
| `-s`, `--server`   | yes      | The URL of the Keycloak server.                                                     |
| `-u`, `--username` | yes      | The username of the Keycloak admin user.                                            |
| `-p`, `--password` | yes      | The password of the Keycloak admin user. Can be omitted and read in via user input. |
| `-r`, `--realm`    | yes      | The realm to export the secrets from.                                               |
| `-c`, `--client`   | no       | Optionally, a client can be provided. Only the secret of this client is rotated.    |

### Sub-Command `export-entities`

The `export-entities` sub-command allows to export entities from Keycloak. The following
table lists all required and optional options of the `export-entities` sub-command:

| Option                | Required | Description                                                                                |
|-----------------------|----------|--------------------------------------------------------------------------------------------|
| `-s`, `--server`      | yes      | The URL of the Keycloak server.                                                            |
| `-u`, `--username`    | yes      | The username of the Keycloak admin user.                                                   |
| `-p`, `--password`    | yes      | The password of the Keycloak admin user. Can be omitted and read in via user input.        |
| `-r`, `--realm`       | no       | The realm to export the entities from.                                                     |
| `-c`, `--client`      | no       | The client to export the entities from.                                                    |
| `-t`, `--entity-type` | no       | The type of the entities to export.                                                        |
| `-n`, `--entity-name` | no       | The name of the entity to export.                                                          |
| `-o`, `--output`      | no       | The path to the directory where the entities are exported to. Defaults to the working dir. |

If no realm is provided, all realms except `master` are exported. To export the `master` realm,
provide it explicitly with `-r master`. If no client is provided, all clients
of the given realm are exported. If no entity type is provided, all entity types are exported.
If no entity name is provided, all entities of the given type are exported.

### Sub-Command `diff`

The `diff` sub-command reports all differences between a Keycloak instance and the local
configuration. The server is only read and never modified, which makes the command usable
as a drift check in a pipeline or as a preview before running `configure`.

It reads the same configuration files as the `configure` sub-command and supports both the
nested directory and the flat-file layout. The following table lists all required and
optional options of the `diff` sub-command:

| Option                  | Required | Description                                                                                              |
|-------------------------|----------|----------------------------------------------------------------------------------------------------------|
| `-s`, `--server`        | yes      | The URL of the Keycloak server.                                                                          |
| `-u`, `--username`      | yes      | The username of the Keycloak admin user.                                                                 |
| `-p`, `--password`      | yes      | The password of the Keycloak admin user. Can be omitted and read in via user input.                      |
| `-c`, `--config`        | yes      | The path to the directory containing the configuration files.                                            |
| `-t`, `--entity-type`   | no       | Allows to compare only one specific entity type.                                                         |
| `--flat-files`          | no       | Reads configuration files from a flat file directory structure.                                          |
| `--include-built-ins`   | no       | Also reports Keycloak built-in and auto-generated entities that are not configured locally.              |
| `--ignore-extra`        | no       | An entity that must not be reported when it only exists on the server, e.g. `client:legacy-app`. Repeatable. |

The command reports three kinds of differences:

| Kind               | Meaning                                                                    |
|--------------------|----------------------------------------------------------------------------|
| `MISSING on server` | The entity is configured locally but does not exist on the server.        |
| `~ <field>`        | The entity exists on both sides, but a locally declared field differs.      |
| `EXTRA on server`  | The entity exists on the server but is not configured locally.              |

For example:

```
=== realm-a ===
  client 'blog'
    ~ description: local="The blog" server="Blog"
    ~ redirectUris: only in local: [https://blog.example/*]
  client-role 'blog:posts-create'
    MISSING on server
  EXTRA on server: client 'legacy-app'

3 differences across 3 entities in 1 realm(s). 14 entities checked.
```

The command returns the following exit codes, so that it can be used as a check:

| Exit Code | Meaning                                                                  |
|-----------|--------------------------------------------------------------------------|
| `0`       | The server matches the local configuration.                              |
| `1`       | Differences were found.                                                  |
| `2`       | The command was called incorrectly.                                      |
| `3`       | The server could not be reached, or it rejected the given credentials.    |

Exit code `3` exists so that an unreachable server is not mistaken for a configuration that was
never applied. The command authenticates before it compares anything, because otherwise every
configured entity would be reported as missing on the server.

## Running via docker

The configurator can be run via docker. All container images are available at
[GitHub Container Registry](https://github.com/CycriLabs/keycloak-configurator/pkgs/container/keycloak-configurator).

For example, the following command prints the version of the configurator.
After the version is printed, the container is stopped and removed:

```bash
docker run --rm -it ghcr.io/cycrilabs/keycloak-configurator:latest -V
```

### Running with docker-compose

In case of configuring existing keycloak container in docker-compose. This can be done via this sample setup

```docker-compose
services:
  keycloak:
    image: quay.io/keycloak/keycloak:26.8.4
    environment:
      KC_HTTP_RELATIVE_PATH: auth
      KC_BOOTSTRAP_ADMIN_USERNAME: admin
      KC_BOOTSTRAP_ADMIN_PASSWORD: admin
    command: ["start-dev", "--http-relative-path=auth", "--http-port=5050", "--import-realm","--hostname=localhost"]
    ports:
      - 5050:5050
    volumes:
      - ./../keycloak/setup:/opt/keycloak/data/import:Z

  postgres:
    image: postgres:18-alpine
    ports:
      - "5432:5432"
    environment:
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: password
    volumes:
      - ./postgresql/postgres-init-user-db.sql:/docker-entrypoint-initdb.d/init-users.sql:Z
      
  keycloak-configurator:
    image: ghcr.io/cycrilabs/keycloak-configurator:latest
    volumes:
      - ./export:/output
      - ./export-template:/configuration
    command: [ "export-secrets", "-s", "http://keycloak:5050/auth", "-u", "admin", "-p", "admin", "-c", "/configuration", "-o", "/output", "-r", "default" ]
```

The sample docker-compose file consists of a keycloak running on port `5050`. It connects to postgres database on port `5432`. To configure output directory that is mounted from host machine, the volume is configured. Exporting template files are defined under `./export-template` mounted to `/configuration`.

To execute command defined in [Usage](#Usage), container `keycloak-configurator` needs to provide `command` with mandatory parameters.

After completing the defined command, the container stops. To verify the result, execute command `docker-compose logs keycloak-configurator`

### Providing configuration files

Several sub-commands require configuration files. The configuration files must
be provided to the container. This is done by mounting a volume to a
directory inside the container.

For example, the following command mounts the directory `./keycloak-configuration`
to the directory `/config` inside the container. The configurator is executed with
the `configure` sub-command and the configuration files are read from the
mounted volume `/config`:

```bash
docker run -v ./keycloak-configuration:/config --net="host" --pull=always --rm -it ghcr.io/cycrilabs/keycloak-configurator:latest configure -s http://localhost:4080 -u keycloak -p root -c /config
```

## Troubleshooting

### Mounting volumes on Windows Git Bash

When trying to mount a volume on Windows Git Bash, e.g. the following error may occur:

```
Unmatched arguments from index 11: 'Files/Git/configuration', 'Files/Git/output'
```

This is caused by the `/` in the path. The forward slash must be noted as `//`. For example,
the following command mounts the directory `./secret-templates` and `./keycloak-secrets`
into the container as `/secret-templates` and `/output`. The configurator then
executes the `export-secrets` sub-command:

```bash
docker run \
    --mount type=bind,src="/$(pwd)/secret-templates",target="/secret-templates,readonly" \
    --mount type=bind,src="/$(pwd)/keycloak-secrets",target="/output" \
    --rm -it ghcr.io/cycrilabs/keycloak-configurator:latest export-secrets -s http://localhost:4080 -u keycloak -p root -r default -c //secret-templates -o //output
```

### Adapting the log-level

In same cases, it may be necessary to adapt the log-level of the configurator. This can be done
by appending `-Dquarkus.log.level=DEBUG` to the command. For example, the following command
executes the `export-secrets` sub-command with the log-level set to `INFO`:

```bash
docker run --rm -it ghcr.io/cycrilabs/keycloak-configurator:latest export-secrets -s http://localhost:4080 -u keycloak -p root -r default -c /secret-templates -o /output -Dquarkus.log.level=INFO
```

It is all possible to set the log-level specific to the configurator itself:

```bash
docker run --rm -it ghcr.io/cycrilabs/keycloak-configurator:latest export-secrets -s http://localhost:4080 -u keycloak -p root -r default -c /secret-templates -o /output -Dquarkus.log.category."com.cycrilabs".level=DEBUG
```

### Exporting secrets with JVM container images

When a container with JVM mode is executed to export secrets, the following error may pop up:

```
Failed to write file '/output/client.env'.
```

The application is run with the user `jboss` with ID `185`. Therefore, it is necessary to adapt
the output directory for the secrets to be owned by this user, e.g. for directory `services-env`:

```bash
sudo chown -R 185:185 services-env
```

## Development

The configurator can be started in dev mode using the Quarkus CLI and passing the arguments via `-Dquarkus.args`.
For example, starting the import of a configuration is done as follows:

```bash
mvn quarkus:dev "-Dquarkus.args=configure -s http://localhost:8080 -u keycloak -p root -c ../keycloak-configuration-eam/configuration"
```

Specify the log level via `-Dquarkus.log.level`. For example, to set the log level to `INFO`:

```bash
mvn quarkus:dev "-Dquarkus.args=export-secrets -s http://localhost:8080 -u keycloak -p root -r eam -c ../keycloak-configuration-eam/secret-templates -o out" "-Dquarkus.log.level=INFO"
```

### Running the tests

The tests need a running Keycloak, which they **modify**. Start one with Docker, run the tests and
stop it again:

```bash
./cli.sh --start
mvn verify -Pgithub
./cli.sh --stop
```

If another application already uses the ports 8080 or 5432, set different ones for the containers
and the tests:

```bash
export KC_PORT=18080 DB_PORT=15432
```
