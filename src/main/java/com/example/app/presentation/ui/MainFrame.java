package com.example.app.presentation.ui;

import com.example.app.domain.exception.AppException;
import com.example.app.presentation.controller.ProductController;
import com.example.app.presentation.controller.StoreController;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

// Главное окно
public class MainFrame extends JFrame {

    private StoreController storeController;
    private JButton reportButton = new JButton("Отчёт по сети");

    public MainFrame(StoreController storeController, ProductController productController) {
        this.storeController = storeController;

        setTitle("Сеть магазинов");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        StorePanel storePanel = new StorePanel(storeController);
        ProductPanel productPanel = new ProductPanel(productController, storeController);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Магазины", storePanel);
        tabs.addTab("Товары", productPanel);

        // Открыли вкладку: обновляем её данные
        tabs.addChangeListener(e -> {
            if (tabs.getSelectedIndex() == 0) {
                storePanel.load();
            } else {
                productPanel.load();
            }
        });

        reportButton.addActionListener(e -> showReport());

        add(tabs, BorderLayout.CENTER);
        add(reportButton, BorderLayout.SOUTH);
        storePanel.load();
    }

    // Отчёт считается в отдельном потоке, окно не зависает
    private void showReport() {
        reportButton.setEnabled(false);
        new Thread(() -> {
            String text;
            try {
                Thread.sleep(2000); // пауза, чтобы показать работу потока
                text = "Города: " + storeController.getCities() + "\n";
                Map<String, Double> report = storeController.getReport();
                for (String store : report.keySet()) {
                    text += store + ": " + report.get(store) + " тг\n";
                }
            } catch (AppException | InterruptedException e) {
                text = e.getMessage();
            }
            String message = text;
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, message);
                reportButton.setEnabled(true);
            });
        }).start();
    }
}
