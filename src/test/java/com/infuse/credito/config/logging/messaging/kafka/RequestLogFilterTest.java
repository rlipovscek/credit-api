package com.infuse.credito.config.logging.messaging.kafka;

import com.infuse.credito.config.logging.messaging.dto.AppLogEvent;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.slf4j.MDC;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RequestLogFilterTest {

    @AfterEach
    void cleanMdc() {
        MDC.clear();
    }

    @Test
    void doFilterInternal_shouldPublishEvent_withForwardedForIp_andClearMdc() throws ServletException, IOException {
        KafkaLogPublisher publisher = mock(KafkaLogPublisher.class);
        RequestLogFilter filter = new RequestLogFilter(publisher);

        var req = mock(jakarta.servlet.http.HttpServletRequest.class);
        var res = mock(jakarta.servlet.http.HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(req.getHeader("X-Forwarded-For")).thenReturn("203.0.113.10, 10.0.0.1");
        when(req.getRemoteAddr()).thenReturn("198.51.100.55");
        when(req.getMethod()).thenReturn("GET");
        when(req.getRequestURI()).thenReturn("/api/creditos/7891011");

        ArgumentCaptor<AppLogEvent> eventCaptor = ArgumentCaptor.forClass(AppLogEvent.class);

        filter.doFilter(req, res, chain);

        verify(chain, times(1)).doFilter(req, res);
        verify(publisher, times(1)).publish(eventCaptor.capture());
        verifyNoMoreInteractions(publisher);

        AppLogEvent event = eventCaptor.getValue();
        assertNotNull(event);
        assertNotNull(event.timestamp());
        assertEquals("203.0.113.10", event.ip());
        assertEquals("GET", event.method());
        assertEquals("/api/creditos/7891011", event.path());
        assertEquals("INFO", event.level());

        assertTrue(MDC.getCopyOfContextMap() == null || MDC.getCopyOfContextMap().isEmpty());
    }

    @Test
    void doFilterInternal_shouldPublishEvent_withRemoteAddr_whenNoForwardedHeader() throws ServletException, IOException {
        KafkaLogPublisher publisher = mock(KafkaLogPublisher.class);
        RequestLogFilter filter = new RequestLogFilter(publisher);

        var req = mock(jakarta.servlet.http.HttpServletRequest.class);
        var res = mock(jakarta.servlet.http.HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(req.getHeader("X-Forwarded-For")).thenReturn(null);
        when(req.getRemoteAddr()).thenReturn("198.51.100.55");
        when(req.getMethod()).thenReturn("POST");
        when(req.getRequestURI()).thenReturn("/api/creditos/credito/123456");

        ArgumentCaptor<AppLogEvent> eventCaptor = ArgumentCaptor.forClass(AppLogEvent.class);

        filter.doFilter(req, res, chain);

        verify(publisher).publish(eventCaptor.capture());

        AppLogEvent event = eventCaptor.getValue();
        assertEquals("198.51.100.55", event.ip());
        assertEquals("POST", event.method());
        assertEquals("/api/creditos/credito/123456", event.path());
        assertEquals("INFO", event.level());
    }

    @Test
    void doFilterInternal_shouldStillPublishEvent_whenChainThrowsException_andClearMdc() throws IOException, ServletException {
        KafkaLogPublisher publisher = mock(KafkaLogPublisher.class);
        RequestLogFilter filter = new RequestLogFilter(publisher);

        var req = mock(jakarta.servlet.http.HttpServletRequest.class);
        var res = mock(jakarta.servlet.http.HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(req.getHeader("X-Forwarded-For")).thenReturn("203.0.113.99");
        when(req.getRemoteAddr()).thenReturn("198.51.100.55");
        when(req.getMethod()).thenReturn("GET");
        when(req.getRequestURI()).thenReturn("/boom");

        doThrow(new ServletException("fail")).when(chain).doFilter(req, res);

        ArgumentCaptor<AppLogEvent> eventCaptor = ArgumentCaptor.forClass(AppLogEvent.class);

        assertThrows(ServletException.class, () -> filter.doFilter(req, res, chain));

        verify(publisher, times(1)).publish(eventCaptor.capture());

        AppLogEvent event = eventCaptor.getValue();
        assertEquals("203.0.113.99", event.ip());
        assertEquals("GET", event.method());
        assertEquals("/boom", event.path());
        assertEquals("INFO", event.level());

        assertTrue(MDC.getCopyOfContextMap() == null || MDC.getCopyOfContextMap().isEmpty());
    }
}
