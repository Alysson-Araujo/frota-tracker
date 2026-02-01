package com.alysson.frotatracker.infrastructure.config.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Habilita um broker simples em memória.
        // O Angular vai assinar rotas que começam com "/topic"
        config.enableSimpleBroker("/topic");

        // Prefixo para mensagens que vêm DO cliente PARA o servidor (se houver)
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Define o endpoint de conexão (Handshake inicial)
        // O Angular vai conectar em: http://localhost:8080/ws
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") // Permite CORS (Importante para Angular na porta 4200)
                .withSockJS(); // Habilita fallback se o navegador não suportar WebSocket puro
    }
}