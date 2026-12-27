package com.imgto.lowercase;

/** Nest-safe guard used while Minecraft prepares or extracts chat UI text. */
public final class ChatBypass {
    private static final ThreadLocal<Integer> DEPTH = ThreadLocal.withInitial(() -> 0);

    private ChatBypass() {}

    public static boolean isActive() {
        return DEPTH.get() > 0;
    }

    public static void enter() {
        DEPTH.set(DEPTH.get() + 1);
    }

    public static void exit() {
        int next = DEPTH.get() - 1;
        if (next <= 0) {
            DEPTH.remove();
        } else {
            DEPTH.set(next);
        }
    }
}
