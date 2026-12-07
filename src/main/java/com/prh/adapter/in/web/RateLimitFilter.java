package com.prh.adapter.in.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Simple fixed-window limiter per IP.
 * TODO: behind Cloudflare/proxy, read the real client IP header; also clean old entries.
 */
@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final int maxRequests;
    private final long windowMs;
    private final Map<String, long[]> hits = new ConcurrentHashMap<>(); // [windowStart, count]

    public RateLimitFilter(@Value("${prh.rate-limit.max-requests}") int maxRequests,
                           @Value("${prh.rate-limit.window-seconds}") long windowSeconds) {
        this.maxRequests = maxRequests;
        this.windowMs = windowSeconds * 1000;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        if (!req.getRequestURI().startsWith("/api/")) {
            chain.doFilter(req, res);
            return;
        }
        long now = System.currentTimeMillis();
        long[] w = hits.compute(req.getRemoteAddr(),
                (k, v) -> (v == null || now - v[0] > windowMs) ? new long[]{now, 1} : new long[]{v[0], v[1] + 1});
        if (w[1] > maxRequests) {
            res.setStatus(429);
            res.getWriter().write("Too many requests");
            return;
        }
        chain.doFilter(req, res);
    }
}
