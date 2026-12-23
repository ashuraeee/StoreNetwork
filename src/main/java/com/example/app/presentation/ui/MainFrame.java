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
    private JButton reportButton = Style.button("Отчёт по сети", Style.CARD, Style.ORANGE);

    // Переключатель вкладок
    private JButton storesTab = Style.button("Магазины", Style.ORANGE, Style.BLACK);
    private JButton productsTab = Style.button("Товары", Style.CARD, Style.WHITE);

    public MainFrame(StoreController storeController, ProductController productController) {
        this.storeController = storeController;

        Style.setup();
        setTitle("Сеть магазинов");
        setSize(1000, 660);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        StorePanel storePanel = new StorePanel(storeController);
        ProductPanel productPanel = new ProductPanel(productController, storeController);

        // CardLayout показывает одну панель из двух
        CardLayout cards = new CardLayout();
        JPanel center = new JPanel(cards);
        center.add(storePanel, "stores");
        center.add(productPanel, "products");

        // Открыли вкладку: обновляем её данные
        storesTab.addActionListener(e -> {
            cards.show(center, "stores");
            selectTab(storesTab, productsTab);
            storePanel.load();
        });
        productsTab.addActionListener(e -> {
            cards.show(center, "products");
            selectTab(productsTab, storesTab);
            productPanel.load();
        });

        JLabel title = new JLabel("Сеть магазинов");
        title.setForeground(Style.WHITE);
        title.setFont(Style.font(Font.BOLD, 28));

        JPanel tabs = new JPanel();
        tabs.setBackground(Style.BLACK);
        tabs.add(storesTab);
        tabs.add(productsTab);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Style.BLACK);
        header.add(title, BorderLayout.WEST);
        header.add(tabs, BorderLayout.EAST);

        reportButton.addActionListener(e -> showReport());

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(Style.BLACK);
        root.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        root.add(header, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(reportButton, BorderLayout.SOUTH);
        add(root);
        storePanel.load();
    }

    // Открытая вкладка оранжевая, вторая тёмная
    private void selectTab(JButton active, JButton other) {
        active.setBackground(Style.ORANGE);
        active.setForeground(Style.BLACK);
        other.setBackground(Style.CARD);
        other.setForeground(Style.WHITE);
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
                    text += store + ": " + String.format("%,.0f тг", report.get(store)) + "\n";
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
