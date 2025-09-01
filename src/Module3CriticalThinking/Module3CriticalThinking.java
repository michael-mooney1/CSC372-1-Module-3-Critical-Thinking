package Module3CriticalThinking;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Module3CriticalThinking extends JFrame {
    private JTextArea textArea;
    private Color randomGreen; // to store the consistent random green hue

    public Module3CriticalThinking() {
        // Window setup
        setTitle("Menu Application");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15)); // 15px padding on all sides
        setContentPane(mainPanel);

        // Text area
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        // Menu items
        JMenuItem dateTimeItem = new JMenuItem("Print Date/Time");
        JMenuItem saveItem = new JMenuItem("Save to log.txt");
        JMenuItem colorItem = new JMenuItem("Change Background to Green Hue");
        JMenuItem exitItem = new JMenuItem("Exit");

        // Add items to menu
        menu.add(dateTimeItem);
        menu.add(saveItem);
        menu.add(colorItem);
        menu.add(exitItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Action: Print Date/Time
        dateTimeItem.addActionListener(e -> {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String dateTime = LocalDateTime.now().format(formatter);
            textArea.append("Current Date/Time: " + dateTime + "\n");
        });

        // Action: Save text to log.txt
        saveItem.addActionListener(e -> {
            try (FileWriter writer = new FileWriter("log.txt", true)) {
                writer.write(textArea.getText() + "\n");
                JOptionPane.showMessageDialog(this, "Saved to log.txt!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage());
            }
        });

        // Action: Change background to random green hue
        colorItem.addActionListener(e -> {
            if (randomGreen == null) {
                // Random green hue: vary Red and Blue, keep Green high
                Random rand = new Random();
                int r = rand.nextInt(100);   // small red component
                int g = 150 + rand.nextInt(106); // strong green (150-255)
                int b = rand.nextInt(100);   // small blue component
                randomGreen = new Color(r, g, b);
            }
            mainPanel.setBackground(randomGreen);
            JOptionPane.showMessageDialog(this,
                    "Background changed to green hue: RGB(" +
                            randomGreen.getRed() + ", " +
                            randomGreen.getGreen() + ", " +
                            randomGreen.getBlue() + ")");
        });

        // Action: Exit program
        exitItem.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
    
	public static void main(String[] args) {
        SwingUtilities.invokeLater(Module3CriticalThinking::new);
	}
}
