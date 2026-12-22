package org.dromara.gateway.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.MapConfigurationPropertySource;
import org.springframework.cloud.gateway.server.mvc.websocket.WebSocketProxyProperties;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GatewayWebSocketPropertiesTest {

    @Test
    void bindsWebSocketProxyEnablementAndAllowedOrigins() {
        var source = new MapConfigurationPropertySource(Map.of(
            "spring.cloud.gateway.server.webmvc.websocket.enabled", "true",
            "spring.cloud.gateway.server.webmvc.websocket.allowed-origins[0]", "https://ui.example.org"
        ));

        var properties = new Binder(source)
            .bind(WebSocketProxyProperties.PREFIX, Bindable.of(WebSocketProxyProperties.class))
            .orElseThrow(() -> new IllegalStateException("WebSocket proxy properties were not bound"));

        assertTrue(properties.isEnabled());
        assertEquals(java.util.List.of("https://ui.example.org"), properties.getAllowedOrigins());
    }
}
