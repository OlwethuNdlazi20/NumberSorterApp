/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.numbersorter.numbersorterapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;

public class NumberSorterApp extends JFrame {

    private final JTextField numberField;
    private final JButton addButton;
    private final JButton sortButton;
    private final JTextArea displayArea;
    private final ArrayList<Integer> numbers;

    public NumberSorterApp() {
        super("Number Sorter Application");

        // Initialize components
        numberField = new JTextField(10);
        addButton = new JButton("Add Number");
        sortButton = new JButton("Sort and Display");
        displayArea = new JTextArea(10, 30);
        numbers = new ArrayList<>();

        displayArea.setEditable(false);

        // Layout setup
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Enter Number:"));
        inputPanel.add(numberField);
        inputPanel.add(addButton);
        inputPanel.add(sortButton);

        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Action listeners
        addButton.addActionListener(e -> addNumber());
        sortButton.addActionListener(e -> sortAndDisplay());

        // Window settings
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 300);
        setLocationRelativeTo(null);
    }

    private void addNumber() {
        String input = numberField.getText().trim();
        try {
            int num = Integer.parseInt(input);
            numbers.add(num);
            displayArea.append("Added: " + num + "\n");
            numberField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid integer.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sortAndDisplay() {
        if (numbers.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No numbers to sort.",
                    "Empty List",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Collections.sort(numbers);
        displayArea.append("\nSorted Numbers:\n");
        for (int n : numbers) {
            displayArea.append(n + " ");
        }
        displayArea.append("\n------------------------\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NumberSorterApp().setVisible(true);
        });
    }
}