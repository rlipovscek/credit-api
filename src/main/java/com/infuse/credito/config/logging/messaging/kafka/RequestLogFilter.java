package com.infuse.credito.config.logging.messaging.kafka;

import com.infuse.credito.config.logging.messaging.dto.AppLogEvent;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
//@ConditionalOnProperty(prefix = "app.events", name = "enabled", havingValue = "true", matchIfMissing = true)
public class RequestLogFilter extends OncePerRequestFilter {

    private final KafkaLogPublisher publisher;

    public RequestLogFilter(KafkaLogPublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest req,
            HttpServletResponse res,
            FilterChain chain
    ) throws ServletException, IOException {

        final String ip = extractClientIp(req);
        final String method = req.getMethod();
        final String path = req.getRequestURI();

        try {
            MDC.put("ip", ip);
            MDC.put("method", method);
            MDC.put("path", path);

            chain.doFilter(req, res);

        } finally {
            publisher.publish(new AppLogEvent(
                    Instant.now(),
                    ip,
                    method,
                    path,
                    "INFO"
            ));

            MDC.clear();
        }
    }

    private String extractClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
