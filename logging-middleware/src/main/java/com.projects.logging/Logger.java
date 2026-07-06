package com.affordmed.logging;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public final class Logger {

    // Affordmed's log server URL — fixed, never changes
    private static final String LOG_API_URL = "http://20.244.56.144/evaluation-service/logs";

    // paste your access_token here after calling /evaluation-service/auth
    private static final String BEARER_TOKEN = "PASTE_YOUR_ACCESS_TOKEN_HERE";

    // one shared HttpClient for all log calls — no need to create a new
    // one every time Logger.log() is called
    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    // private constructor — no one should create a Logger object
    // Logger.log() is called directly as a static method
    private Logger() {}

    /*
     * Call this from anywhere in your app:
     *
     * Logger.log("backend", "info",  "controller", "Received POST /shorturls")
     * Logger.log("backend", "warn",  "service",    "Shortcode collision: abcd1")
     * Logger.log("backend", "error", "handler",    "Validation failed: url is required")
     * Logger.log("backend", "fatal", "handler",    "Unhandled exception: NullPointerException")
     *
     * Allowed values (lowercase only):
     *   stack   → "backend"
     *   level   → "debug" | "info" | "warn" | "error" | "fatal"
     *   package → "controller" | "service" | "repository" | "handler"
     *             "db" | "domain" | "cache" | "cron_job" | "route"
     *             "auth" | "config" | "middleware" | "utils"
     */
    public static void log(String stack, String level, String pkg, String message) {
        try {
            // build the JSON body manually — no external library needed
            String body = String.format(
                    "{\"stack\":\"%s\",\"level\":\"%s\",\"package\":\"%s\",\"message\":\"%s\"}",
                    stack,
                    level,
                    pkg,
                    escapeJson(message)
            );

            // build the HTTP POST request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(LOG_API_URL))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + BEARER_TOKEN)
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            // send the request — we discard the response body
            // we only care that it was sent, not what came back
            client.send(request, HttpResponse.BodyHandlers.discarding());

        } catch (Exception e) {
            // intentionally swallow — if the logging server is down,
            // your app should keep running normally.
            // logging failure must NEVER crash the actual request.
        }
    }

    // escapes special characters in the message so JSON doesn't break
    // example: if message contains a " quote, it becomes \"
    private static String escapeJson(String input) {
        if (input == null) return "";
        return input
                .replace("\\", "\\\\")   // backslash first
                .replace("\"", "\\\"")   // double quote
                .replace("\n", "\\n")    // newline
                .replace("\r", "\\r");   // carriage return
    }
}