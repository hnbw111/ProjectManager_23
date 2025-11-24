package com.projectmanager.util;

import java.util.UUID;

public class IdGenerator {
    public static String generateProjectId() {
        return "PROJ_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public static String generateTaskId() {
        return "TASK_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}