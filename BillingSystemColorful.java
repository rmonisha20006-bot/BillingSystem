import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;

public class BillingSystemColorful extends JFrame {

    HashMap<String, Item> inventory = new HashMap<>();

    JTextField nameField, priceField, qtyField;
    DefaultTableModel billModel, inventoryModel;
    JLabel totalLabel;

    double total = 0;

    class Item {
        String name;
        double price;
        int stock;

        Item(String name, double price, int stock) {
            this.name = name;
            this.price = price;
            this.stock = stock;
        }
    }

    BillingSystemColorful() {

        setTitle("💳 Billing System");
        setSize(950, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== Top Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBackground(new Color(70, 130, 180)); // blue
        inputPanel.setBorder(BorderFactory.createTitledBorder("Item Details"));

        Font f = new Font("Arial", Font.BOLD, 14);

        nameField = new JTextField();
        priceField = new JTextField();
        qtyField = new JTextField();

        nameField.setFont(f);
        priceField.setFont(f);
        qtyField.setFont(f);

        inputPanel.add(createLabel("Item Name"));
        inputPanel.add(createLabel("Price"));
        inputPanel.add(createLabel("Quantity"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(nameField);
        inputPanel.add(priceField);
        inputPanel.add(qtyField);

        JButton addBtn = new JButton("Add Item");
        styleButton(addBtn, new Color(34, 139, 34)); // green
        inputPanel.add(addBtn);

        add(inputPanel, BorderLayout.NORTH);

        // ===== Center Panel =====
        JPanel centerPanel = new JPanel(new GridLayout(1, 2));

        // Inventory Table
        String[] invCols = {"Item", "Price", "Stock"};
        inventoryModel = new DefaultTableModel(invCols, 0);
        JTable inventoryTable = new JTable(inventoryModel);
        inventoryTable.setBackground(new Color(224, 255, 255));
        JScrollPane invScroll = new JScrollPane(inventoryTable);
        invScroll.setBorder(BorderFactory.createTitledBorder("Inventory"));

        // Bill Table
        String[] billCols = {"Item", "Price", "Qty", "Total"};
        billModel = new DefaultTableModel(billCols, 0);
        JTable billTable = new JTable(billModel);
        billTable.setBackground(new Color(255, 228, 225));
        JScrollPane billScroll = new JScrollPane(billTable);
        billScroll.setBorder(BorderFactory.createTitledBorder("Bill"));

        centerPanel.add(invScroll);
        centerPanel.add(billScroll);

        add(centerPanel, BorderLayout.CENTER);

        // ===== Bottom Panel =====
        JPanel bottomPanel = new JPanel(new GridLayout(1, 3));
        bottomPanel.setBackground(new Color(105, 105, 105));

        JButton billBtn = new JButton("Add to Bill");
        JButton resetBtn = new JButton("Reset");

        styleButton(billBtn, new Color(255, 140, 0)); // orange
        styleButton(resetBtn, new Color(220, 20, 60)); // red

        totalLabel = new JLabel("Total: 0.0", JLabel.CENTER);
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));

        bottomPanel.add(billBtn);
        bottomPanel.add(resetBtn);
        bottomPanel.add(totalLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        // ===== Actions =====
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int qty = Integer.parseInt(qtyField.getText());

                if (!inventory.containsKey(name)) {
                    inventory.put(name, new Item(name, price, qty));
                } else {
                    inventory.get(name).stock += qty;
                }

                updateInventory();
                JOptionPane.showMessageDialog(this, "Item Added!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }
        });

        billBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int qty = Integer.parseInt(qtyField.getText());

                if (!inventory.containsKey(name)) {
                    JOptionPane.showMessageDialog(this, "Item not found!");
                    return;
                }

                Item item = inventory.get(name);

                if (qty > item.stock) {
                    JOptionPane.showMessageDialog(this, "Insufficient Stock!");
                    return;
                }

                double itemTotal = qty * item.price;
                total += itemTotal;

                billModel.addRow(new Object[]{name, item.price, qty, itemTotal});
                item.stock -= qty;

                updateInventory();
                totalLabel.setText("Total: " + total);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid data!");
            }
        });

        resetBtn.addActionListener(e -> {
            billModel.setRowCount(0);
            total = 0;
            totalLabel.setText("Total: 0.0");
        });

        setVisible(true);
    }

    // ===== Helper Methods =====
    JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }

    void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
    }

    void updateInventory() {
        inventoryModel.setRowCount(0);
        for (Item i : inventory.values()) {
            inventoryModel.addRow(new Object[]{i.name, i.price, i.stock});
        }
    }

    public static void main(String[] args) {
        new BillingSystemColorful();
    }
}