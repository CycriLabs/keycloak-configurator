package com.cycrilabs.keycloak.configurator.shared.control;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.keycloak.representations.idm.ComponentRepresentation;
import org.keycloak.representations.idm.RealmRepresentation;
import org.keycloak.representations.idm.UserRepresentation;

import tools.jackson.databind.JsonNode;

class JsonUtilTest {
    @Test
    void shouldAcceptSingleStringAsAttributeValue() {
        final UserRepresentation user = JsonUtil.fromJson("""
                { "attributes": { "single": "a", "multiple": ["b", "c"] } }
                """, UserRepresentation.class);

        assertEquals(List.of("a"), user.getAttributes().get("single"));
        assertEquals(List.of("b", "c"), user.getAttributes().get("multiple"));
    }

    @Test
    void shouldRoundTripComponentConfig() {
        final ComponentRepresentation component = JsonUtil.fromJson("""
                { "name": "ldap", "config": { "vendor": ["ad"], "priority": ["0", "1"] } }
                """, ComponentRepresentation.class);

        assertEquals("ad", component.getConfig().getFirst("vendor"));
        assertEquals(List.of("0", "1"), JsonUtil.fromJson(JsonUtil.toJson(component),
                ComponentRepresentation.class).getConfig().get("priority"));
    }

    @Test
    void shouldIgnoreUnknownProperties() {
        assertEquals("alice", JsonUtil.fromJson("""
                { "username": "alice", "unknown": 1 }
                """, UserRepresentation.class).getUsername());
    }

    @Test
    void shouldAcceptNullForPrimitiveField() {
        final NullablePrimitive value = JsonUtil.fromJson("""
                { "zulu": null, "alpha": "a" }
                """, NullablePrimitive.class);

        assertEquals(0, value.zulu);
        assertEquals("a", value.alpha);
    }

    @Test
    void shouldKeepDeclarationOrderInOutput() {
        assertEquals("""
                {
                  "zulu" : 0,
                  "alpha" : null
                }""", JsonUtil.toJson(new NullablePrimitive()).replace("\r\n", "\n"));
    }

    @Test
    void shouldUsePropertyNamesOfServerForRealm() {
        final RealmRepresentation realm = JsonUtil.fromJson("""
                { "oauth2DeviceCodeLifespan": 600, "oauth2DevicePollingInterval": 5 }
                """, RealmRepresentation.class);

        assertEquals(600, realm.getOAuth2DeviceCodeLifespan());
        assertEquals(5, realm.getOAuth2DevicePollingInterval());
        final JsonNode json = JsonUtil.toJsonNode(realm);
        assertEquals(600, json.path("oauth2DeviceCodeLifespan").intValue());
        assertFalse(json.has("OAuth2DeviceCodeLifespan"));
    }

    public static class NullablePrimitive {
        public int zulu;
        public String alpha;
    }
}
