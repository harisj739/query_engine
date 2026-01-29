package com.example.segmentengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SegmentEngineApplication {
    public static void main(String[] args) {
        // #region agent log
        writeLog("pre-fix", "H4", "Application main entered", "{\"argsCount\":" + (args == null ? 0 : args.length) + "}");
        // #endregion
        SpringApplication.run(SegmentEngineApplication.class, args);
        // #region agent log
        writeLog("pre-fix", "H4", "Application run invoked", "{\"status\":\"started\"}");
        // #endregion
    }

    private static void writeLog(String runId, String hypothesisId, String message, String dataJson) {
        String payload = String.format(
                "{\"sessionId\":\"debug-session\",\"runId\":\"%s\",\"hypothesisId\":\"%s\",\"location\":\"SegmentEngineApplication.java\",\"message\":\"%s\",\"data\":%s,\"timestamp\":%d}%n",
                runId,
                hypothesisId,
                message.replace("\"", "'"),
                dataJson,
                System.currentTimeMillis()
        );
        try {
            java.nio.file.Path logPath = java.nio.file.Path.of("/Users/hj739/query-project/.cursor/debug.log");
            java.nio.file.Files.createDirectories(logPath.getParent());
            java.nio.file.Files.writeString(
                    logPath,
                    payload,
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.APPEND
            );
        } catch (java.io.IOException ignored) {
        }
    }
}
