package com.Irving.system_monitor.websocket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@Component
public class MetricsWebSocketHandler extends TextWebSocketHandler {

    // Colección thread-safe para almacenar las conexiones activas
    private final Set<WebSocketSession> sessions = new CopyOnWriteArraySet<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        // Se ejecuta cuando un nuevo cliente se conecta

        sessions.add(session);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        // Se ejecuta cuando el cliente se desconecta o cierra la página
        sessions.remove(session);
    }

    // Método personalizado para enviar el JSON a todos los clientes
    public void broadcast(String payload) {
        for (WebSocketSession session : sessions) {
            if (session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(payload));
                } catch (IOException e) {
                    // Si falla el envío a un cliente específico, lo removemos
                    sessions.remove(session);
                }
            }
        }
    }
}
