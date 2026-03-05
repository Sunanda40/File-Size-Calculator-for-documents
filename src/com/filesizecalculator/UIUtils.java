package com.filesizecalculator;

import javax.swing.*;
import java.awt.*;

public class UIUtils {

    public static void styleButton(JButton button) {
        button.setFocusPainted(false);
        button.setBackground(new Color(33, 150, 243));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    public static void styleLabel(JLabel label) {
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    public static void styleTitle(JLabel label) {
        label.setFont(new Font("Segoe UI", Font.BOLD, 22));
        label.setForeground(new Color(33, 150, 243));
    }
}