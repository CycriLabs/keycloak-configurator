package com.cycrilabs.keycloak.configurator.shared.control;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.quarkus.runtime.annotations.RegisterForReflection;

/**
 * Pins the property names of {@link org.keycloak.representations.idm.RealmRepresentation} whose
 * accessors start with several uppercase letters. Jackson 3 derives 'OAuth2DeviceCodeLifespan'
 * from them, but the server only knows 'oauth2DeviceCodeLifespan' and rejects unknown properties
 * with HTTP 400.
 */
@RegisterForReflection
interface RealmRepresentationMixIn {
    @JsonProperty("oauth2DeviceCodeLifespan")
    Integer getOAuth2DeviceCodeLifespan();

    @JsonProperty("oauth2DevicePollingInterval")
    Integer getOAuth2DevicePollingInterval();
}
