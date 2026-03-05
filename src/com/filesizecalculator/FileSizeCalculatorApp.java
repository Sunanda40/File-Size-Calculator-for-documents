package com.filesizecalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.Map;

public class FileSizeCalculatorApp extends JFrame {

    private JLabel fileSizeLabel = new JLabel("File Size: ");
    private JLabel wordCountLabel = new JLabel("Word Count: ");
    private JLabel charCountLabel = new JLabel("Character Count: ");
    private JLabel longestWordLabel = new JLabel("Longest Word: ");
    private JLabel avgWordLabel = new JLabel("Average Word Length: ");

    public FileSizeCalculatorApp() {

        setTitle("📄 File Size Calculator");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Document Analyzer");
        UIUtils.styleTitle(title);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JButton uploadButton = new JButton("Upload File");
        UIUtils.styleButton(uploadButton);

        uploadButton.addActionListener((ActionEvent e) -> chooseFile());

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(5, 1, 10, 10));
        centerPanel.setBackground(Color.WHITE);

        UIUtils.styleLabel(fileSizeLabel);
        UIUtils.styleLabel(wordCountLabel);
        UIUtils.styleLabel(charCountLabel);
        UIUtils.styleLabel(longestWordLabel);
        UIUtils.styleLabel(avgWordLabel);

        centerPanel.add(fileSizeLabel);
        centerPanel.add(wordCountLabel);
        centerPanel.add(charCountLabel);
        centerPanel.add(longestWordLabel);
        centerPanel.add(avgWordLabel);

        panel.add(title, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(uploadButton, BorderLayout.SOUTH);

        add(panel);
    }

    private void chooseFile() {

        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {

            File file = fileChooser.getSelectedFile();

            try {
                Map<String, String> result = FileAnalyzer.analyzeFile(file);

                fileSizeLabel.setText("File Size: " + result.get("size"));
                wordCountLabel.setText("Word Count: " + result.get("words"));
                charCountLabel.setText("Character Count: " + result.get("characters"));
                longestWordLabel.setText("Longest Word: " + result.get("longest"));
                avgWordLabel.setText("Average Word Length: " + result.get("average"));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error reading file! Only .txt files supported.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            new FileSizeCalculatorApp().setVisible(true);
        });
    }
}