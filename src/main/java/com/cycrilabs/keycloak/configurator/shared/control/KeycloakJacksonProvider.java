package com.cycrilabs.keycloak.configurator.shared.control;

import jakarta.ws.rs.core.MediaType;

import org.keycloak.admin.client.jackson3.JacksonProvider3;
import org.keycloak.representations.idm.RealmRepresentation;

import tools.jackson.databind.AnnotationIntrospector;
import tools.jackson.databind.json.JsonMapper;

/**
 * The JSON provider of the Keycloak admin client with corrected property names.
 */
public class KeycloakJacksonProvider extends JacksonProvider3 {
    public KeycloakJacksonProvider() {
        setMapper(getMapper().rebuild()
                .addMixIn(RealmRepresentation.class, RealmRepresentationMixIn.class)
                .build());
    }

    /**
     * The Keycloak representations declare custom (de)serializers by annotations that only the
     * introspector of the admin client understands, e.g. to accept a single string as value of a
     * user attribute. It is not public, so it is taken from the mapper of the admin client.
     *
     * @return the introspector that is required to map Keycloak representations
     */
    static AnnotationIntrospector annotationIntrospector() {
        return new KeycloakJacksonProvider().getMapper()
                .deserializationConfig()
                .getAnnotationIntrospector();
    }

    private JsonMapper getMapper() {
        return locateMapper(Object.class, MediaType.APPLICATION_JSON_TYPE);
    }
}
