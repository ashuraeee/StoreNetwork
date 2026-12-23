package com.example.app.presentation.ui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

// Весь дизайн в одном месте: цвета, шрифт, кнопки, поля
public class Style {

    public static final Color BLACK = new Color(0, 0, 0);
    public static final Color CARD = new Color(28, 28, 30);
    public static final Color GRAY = new Color(44, 44, 46);
    public static final Color ORANGE = new Color(255, 159, 10);
    public static final Color RED = new Color(255, 69, 58);
    public static final Color WHITE = Color.WHITE;
    public static final Color TEXT_GRAY = new Color(152, 152, 157);

    public static Font font(int style, int size) {
        return new Font("Segoe UI", style, size);
    }

    // Цвета для окон с сообщениями и списков
    public static void setup() {
        UIManager.put("OptionPane.background", CARD);
        UIManager.put("Panel.background", CARD);
        UIManager.put("OptionPane.messageForeground", WHITE);
        UIManager.put("OptionPane.messageFont", font(Font.PLAIN, 15));
        UIManager.put("Button.background", ORANGE);
        UIManager.put("Button.foreground", BLACK);
        UIManager.put("Button.font", font(Font.BOLD, 14));
        UIManager.put("Button.gradient", null);
        UIManager.put("ComboBox.background", GRAY);
        UIManager.put("ComboBox.foreground", WHITE);
        UIManager.put("ComboBox.selectionBackground", ORANGE);
        UIManager.put("ComboBox.selectionForeground", BLACK);
        UIManager.put("Table.scrollPaneBorder", BorderFactory.createEmptyBorder());
    }

    // Закрашивает компонент цветом его фона с круглыми углами
    private static void paintRound(Graphics g, JComponent c, int radius) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(c.getBackground());
        g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), radius, radius);
    }

    // Карточка: тёмная панель с круглыми углами
    public static JPanel card(LayoutManager layout) {
        JPanel panel = new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                paintRound(g, this, 24);
            }
        };
        panel.setOpaque(false);
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        return panel;
    }

    public static JButton button(String text, Color background, Color foreground) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                paintRound(g, this, 20);
                super.paintComponent(g);
            }
        };
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(font(Font.BOLD, 14));
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static JTextField field() {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                paintRound(g, this, 16);
                super.paintComponent(g);
            }
        };
        field.setOpaque(false);
        field.setBackground(GRAY);
        field.setForeground(WHITE);
        field.setCaretColor(ORANGE);
        field.setFont(font(Font.PLAIN, 14));
        field.setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
        return field;
    }

    public static JLabel label(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT_GRAY);
        label.setFont(font(Font.PLAIN, 13));
        return label;
    }

    public static void comboBox(JComboBox<?> box) {
        box.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new BasicArrowButton(SwingConstants.SOUTH, GRAY, GRAY, ORANGE, GRAY);
                arrow.setBorder(BorderFactory.createEmptyBorder());
                return arrow;
            }
        });
        box.setBackground(GRAY);
        box.setForeground(WHITE);
        box.setFont(font(Font.PLAIN, 14));
        box.setBorder(BorderFactory.createLineBorder(GRAY, 4, true));
    }

    // Таблица внутри карточки
    public static JPanel table(JTable table) {
        table.setBackground(CARD);
        table.setForeground(WHITE);
        table.setFont(font(Font.PLAIN, 14));
        table.setRowHeight(36);
        table.setGridColor(GRAY);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(ORANGE);
        table.setSelectionForeground(BLACK);

        DefaultTableCellRenderer header = new DefaultTableCellRenderer();
        header.setBackground(CARD);
        header.setForeground(ORANGE);
        header.setPreferredSize(new Dimension(0, 34));
        table.getTableHeader().setDefaultRenderer(header);
        table.getTableHeader().setBackground(CARD);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(CARD);
        // Полосу прокрутки не видно, колесо мыши работает
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0));

        JPanel card = card(new BorderLayout());
        card.add(scroll);
        return card;
    }
}
