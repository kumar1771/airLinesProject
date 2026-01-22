package com.example.PNRCreation.util;

import java.util.Random;

public class PnrGenerator {
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int LENGTH = 6;

    public static String generatePNR() {
        Random random = new Random();
        StringBuilder pnr = new StringBuilder();

        for (int i = 0; i < LENGTH; i++) {
            pnr.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }
        return pnr.toString();
    }
}
