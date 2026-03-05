package com.filesizecalculator;

import java.io.*;
import java.nio.file.Files;
import java.util.*;

public class FileAnalyzer {

    public static Map<String, String> analyzeFile(File file) throws IOException {

        Map<String, String> result = new HashMap<>();

        // File Size
        long bytes = file.length();
        double kb = bytes / 1024.0;
        double mb = kb / 1024.0;

        String size;
        if (mb >= 1) {
            size = String.format("%.2f MB", mb);
        } else {
            size = String.format("%.2f KB", kb);
        }

        result.put("size", size);

        // Read content (Only works properly for .txt files)
        String content = new String(Files.readAllBytes(file.toPath()));

        result.put("characters", String.valueOf(content.length()));

        String[] words = content.trim().split("\\s+");
        int wordCount = content.trim().isEmpty() ? 0 : words.length;

        result.put("words", String.valueOf(wordCount));

        // Longest word
        String longest = "";
        int totalLength = 0;

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
            totalLength += word.length();
        }

        result.put("longest", longest);
        result.put("average",
                wordCount == 0 ? "0"
                        : String.format("%.2f", (double) totalLength / wordCount));

        return result;
    }
}