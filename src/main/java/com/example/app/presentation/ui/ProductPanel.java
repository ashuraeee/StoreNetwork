package com.example.app.presentation.ui;

import com.example.app.application.dto.ProductDto;
import com.example.app.application.dto.StoreDto;
import com.example.app.domain.exception.AppException;
import com.example.app.presentation.controller.ProductController;
import com.example.app.presentation.controller.StoreController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Вкладка «Товары»
public class ProductPanel extends JPanel {

    private ProductController productController;
    private StoreController storeController;
    private List<ProductDto> products = new ArrayList<>();

    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Название", "Вид", "Цена", "С наценкой", "Кол-во", "Магазин"}, 0);
    private JTable table = new JTable(model);

    private JTextField nameField = Style.field();
    private JComboBox<String> typeBox = new JComboBox<>(new String[]{"Еда", "Техника"});
    private JTextField priceField = Style.field();
    private JTextField quantityField = Style.field();
    private JComboBox<StoreDto> storeBox = new JComboBox<>();

    public ProductPanel(ProductController productController, StoreController storeController) {
        this.productController = productController;
        this.storeController = storeController;
        setLayout(new BorderLayout(12, 12));
        setBackground(Style.BLACK);

        Style.comboBox(typeBox);
        Style.comboBox(storeBox);

        // Поля ввода
        JPanel form = Style.card(new GridLayout(2, 5, 10, 5));
        form.add(Style.label("Название"));
        form.add(Style.label("Вид"));
        form.add(Style.label("Цена"));
        form.add(Style.label("Кол-во"));
        form.add(Style.label("Магазин"));
        form.add(nameField);
        form.add(typeBox);
        form.add(priceField);
        form.add(quantityField);
        form.add(storeBox);

        // Кнопки
        JButton addButton = Style.button("Добавить", Style.ORANGE, Style.BLACK);
        JButton updateButton = Style.button("Изменить", Style.GRAY, Style.ORANGE);
        JButton deleteButton = Style.button("Удалить", Style.GRAY, Style.RED);
        JPanel buttons = new JPanel();
        buttons.setBackground(Style.BLACK);
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);

        addButton.addActionListener(e -> add());
        updateButton.addActionListener(e -> update());
        deleteButton.addActionListener(e -> delete());

        table.setDefaultEditor(Object.class, null);
        table.getSelectionModel().addListSelectionListener(e -> fillFields());

        add(form, BorderLayout.NORTH);
        add(Style.table(table), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    // Загрузка из базы в отдельном потоке
    public void load() {
        new Thread(() -> {
            try {
                List<ProductDto> productList = productController.getAll();
                List<StoreDto> storeList = storeController.getAll();
                SwingUtilities.invokeLater(() -> show(productList, storeList));
            } catch (AppException e) {
                SwingUtilities.invokeLater(() -> showError(e));
            }
        }).start();
    }

    private void show(List<ProductDto> productList, List<StoreDto> storeList) {
        products = productList;
        model.setRowCount(0);
        for (ProductDto p : productList) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getType(), money(p.getPrice()),
                    money(p.getFinalPrice()), p.getQuantity(), p.getStoreName()});
        }
        storeBox.removeAllItems();
        for (StoreDto store : storeList) {
            storeBox.addItem(store);
        }
    }

    // 10000.0 показываем как 10 000 тг
    private String money(double price) {
        return String.format("%,.0f тг", price);
    }

    private void add() {
        try {
            productController.add(nameField.getText(), (String) typeBox.getSelectedItem(),
                    priceField.getText(), quantityField.getText(), getStoreId());
            load();
        } catch (AppException e) {
            showError(e);
        }
    }

    private void update() {
        try {
            productController.update(getSelectedId(), nameField.getText(), (String) typeBox.getSelectedItem(),
                    priceField.getText(), quantityField.getText(), getStoreId());
            load();
        } catch (AppException e) {
            showError(e);
        }
    }

    private void delete() {
        try {
            productController.delete(getSelectedId());
            load();
        } catch (AppException e) {
            showError(e);
        }
    }

    private int getSelectedId() throws AppException {
        int row = table.getSelectedRow();
        if (row == -1) {
            throw new AppException("Выберите строку в таблице");
        }
        return products.get(row).getId();
    }

    private int getStoreId() throws AppException {
        StoreDto store = (StoreDto) storeBox.getSelectedItem();
        if (store == null) {
            throw new AppException("Сначала добавьте магазин");
        }
        return store.getId();
    }

    // Выбрали строку: её данные попадают в поля
    private void fillFields() {
        int row = table.getSelectedRow();
        if (row != -1) {
            ProductDto product = products.get(row);
            nameField.setText(product.getName());
            typeBox.setSelectedItem(product.getType());
            priceField.setText(String.valueOf(product.getPrice()));
            quantityField.setText(String.valueOf(product.getQuantity()));
            for (int i = 0; i < storeBox.getItemCount(); i++) {
                if (storeBox.getItemAt(i).getId() == product.getStoreId()) {
                    storeBox.setSelectedIndex(i);
                }
            }
        }
    }

    private void showError(AppException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
