package com.example.app.presentation.ui;

import com.example.app.application.dto.StoreDto;
import com.example.app.domain.exception.AppException;
import com.example.app.presentation.controller.StoreController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Вкладка «Магазины»
public class StorePanel extends JPanel {

    private StoreController controller;
    private List<StoreDto> stores = new ArrayList<>();

    private DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Название", "Город", "Улица"}, 0);
    private JTable table = new JTable(model);

    private JTextField nameField = Style.field();
    private JTextField cityField = Style.field();
    private JTextField streetField = Style.field();

    public StorePanel(StoreController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(12, 12));
        setBackground(Style.BLACK);

        // Поля ввода
        JPanel form = Style.card(new GridLayout(2, 3, 10, 5));
        form.add(Style.label("Название"));
        form.add(Style.label("Город"));
        form.add(Style.label("Улица"));
        form.add(nameField);
        form.add(cityField);
        form.add(streetField);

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
                List<StoreDto> list = controller.getAll();
                SwingUtilities.invokeLater(() -> show(list));
            } catch (AppException e) {
                SwingUtilities.invokeLater(() -> showError(e));
            }
        }).start();
    }

    private void show(List<StoreDto> list) {
        stores = list;
        model.setRowCount(0);
        for (StoreDto store : list) {
            model.addRow(new Object[]{store.getId(), store.getName(), store.getCity(), store.getStreet()});
        }
    }

    private void add() {
        try {
            controller.add(nameField.getText(), cityField.getText(), streetField.getText());
            load();
        } catch (AppException e) {
            showError(e);
        }
    }

    private void update() {
        try {
            controller.update(getSelectedId(), nameField.getText(), cityField.getText(), streetField.getText());
            load();
        } catch (AppException e) {
            showError(e);
        }
    }

    private void delete() {
        try {
            controller.delete(getSelectedId());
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
        return stores.get(row).getId();
    }

    // Выбрали строку: её данные попадают в поля
    private void fillFields() {
        int row = table.getSelectedRow();
        if (row != -1) {
            StoreDto store = stores.get(row);
            nameField.setText(store.getName());
            cityField.setText(store.getCity());
            streetField.setText(store.getStreet());
        }
    }

    private void showError(AppException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
