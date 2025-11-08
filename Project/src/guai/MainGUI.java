package guai;

import com.dao.*;
import com.model.*;
import com.service.OrderService;
import com.service.PaymentService;
import com.service.RatingService;
import com.service.TableService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainGUI extends JFrame {

    private TableService tableService;
    private OrderService orderService;
    private PaymentService paymentService;
    private RatingService ratingService;

    // Components
    private DefaultTableModel tableModel;
    private JTable tableList;

    private DefaultTableModel ordersModel;
    private JTable ordersTable;

    // Table controls
    private JTextField tfTableId, tfTableStatus;

    // Order controls
    private JTextField tfOrderId, tfOrderTableId, tfOrderItems, tfOrderAmount;
    private JButton btnPlaceOrder, btnRefreshOrders;

    // Payment controls
    private JTextField tfPayOrderId, tfPayMode;
    private JComboBox<String> cbPayStatus;

    // Rating controls
    private JTextField tfRateOrderId, tfFeedback;
    private JComboBox<Integer> cbStars;

    public MainGUI() {
        super("Restaurant Management");
        initServices();
        initUI();
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loadTableData();
        loadOrdersData();
    }

    private void initServices() {
        tableService = new TableService(new TableDao());
        orderService = new OrderService(new OrderDao());
        paymentService = new PaymentService(new PaymentDao());
        ratingService = new RatingService(new RatingDao());
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10,10));

        // LEFT panel: Tables
        JPanel left = new JPanel(new BorderLayout(6,6));
        left.setBorder(BorderFactory.createTitledBorder("Tables"));

        tableModel = new DefaultTableModel(new Object[]{"Table ID", "Status"}, 0) {
            public boolean isCellEditable(int r, int c){ return false; }
        };
        tableList = new JTable(tableModel);
        left.add(new JScrollPane(tableList), BorderLayout.CENTER);

        JPanel leftControls = new JPanel(new GridLayout(6,2,6,6));
        leftControls.add(new JLabel("Table ID:"));
        tfTableId = new JTextField();
        leftControls.add(tfTableId);

        leftControls.add(new JLabel("Status:"));
        tfTableStatus = new JTextField();
        leftControls.add(tfTableStatus);

        JButton btnAddTable = new JButton("Add Table");
        JButton btnUpdateTable = new JButton("Update Status");
        JButton btnDeleteTable = new JButton("Delete Table");
        JButton btnRefreshTables = new JButton("Refresh Tables");

        leftControls.add(btnAddTable);
        leftControls.add(btnUpdateTable);
        leftControls.add(btnDeleteTable);
        leftControls.add(btnRefreshTables);
        left.add(leftControls, BorderLayout.SOUTH);

        // CENTER panel: Orders
        JPanel center = new JPanel(new BorderLayout(6,6));
        center.setBorder(BorderFactory.createTitledBorder("Orders"));

        ordersModel = new DefaultTableModel(new Object[]{"Order ID","Table ID","Items","Amount"}, 0) {
            public boolean isCellEditable(int r,int c){ return false; }
        };
        ordersTable = new JTable(ordersModel);
        center.add(new JScrollPane(ordersTable), BorderLayout.CENTER);

        JPanel orderControls = new JPanel(new GridLayout(6,2,6,6));
        orderControls.add(new JLabel("Order ID:"));
        tfOrderId = new JTextField();
        orderControls.add(tfOrderId);
        orderControls.add(new JLabel("Table ID:"));
        tfOrderTableId = new JTextField();
        orderControls.add(tfOrderTableId);
        orderControls.add(new JLabel("Items:"));
        tfOrderItems = new JTextField();
        orderControls.add(tfOrderItems);
        orderControls.add(new JLabel("Amount:"));
        tfOrderAmount = new JTextField();
        orderControls.add(tfOrderAmount);
        btnPlaceOrder = new JButton("Place Order");
        btnRefreshOrders = new JButton("Refresh Orders");
        orderControls.add(btnPlaceOrder);
        orderControls.add(btnRefreshOrders);

        center.add(orderControls, BorderLayout.SOUTH);

        // RIGHT panel: Payments & Ratings
        JPanel right = new JPanel(new GridLayout(2,1,8,8));
        right.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));

        // Payments
        JPanel payPanel = new JPanel(new GridLayout(6,2,6,6));
        payPanel.setBorder(BorderFactory.createTitledBorder("Payments"));

        payPanel.add(new JLabel("Order ID:"));
        tfPayOrderId = new JTextField();
        payPanel.add(tfPayOrderId);
        payPanel.add(new JLabel("Mode:"));
        tfPayMode = new JTextField();
        payPanel.add(tfPayMode);
        payPanel.add(new JLabel("Status:"));
        cbPayStatus = new JComboBox<>(new String[]{"Paid","Pending"});
        payPanel.add(cbPayStatus);
        JButton btnMakePayment = new JButton("Make Payment");
        JButton btnViewPayment = new JButton("View Payment");
        payPanel.add(btnMakePayment);
        payPanel.add(btnViewPayment);
        
     // Payments
        JPanel payPanel1 = new JPanel(new GridLayout(7,2,6,6));  // 6 -> 7 rows
        payPanel1.setBorder(BorderFactory.createTitledBorder("Payments"));

        payPanel1.add(new JLabel("Order ID:"));
        tfPayOrderId = new JTextField();
        payPanel1.add(tfPayOrderId);

        payPanel1.add(new JLabel("Mode:"));
        tfPayMode = new JTextField();
        payPanel1.add(tfPayMode);

        payPanel1.add(new JLabel("Status:"));
        cbPayStatus = new JComboBox<>(new String[]{"Paid","Pending"});
        payPanel1.add(cbPayStatus);

        JButton btnMakePayment1 = new JButton("Make Payment");
        JButton btnViewPayment1 = new JButton("View Payment");
        JButton btnGenerateBill = new JButton("Generate Bill"); // 🔹 NEW button

        payPanel1.add(btnMakePayment1);
        payPanel1.add(btnViewPayment1);
        payPanel1.add(btnGenerateBill); // 🔹 Add last


        // Ratings
        JPanel ratePanel = new JPanel(new GridLayout(6,2,6,6));
        ratePanel.setBorder(BorderFactory.createTitledBorder("Ratings"));

        ratePanel.add(new JLabel("Order ID:"));
        tfRateOrderId = new JTextField();
        ratePanel.add(tfRateOrderId);
        ratePanel.add(new JLabel("Stars:"));
        cbStars = new JComboBox<>(new Integer[]{1,2,3,4,5});
        ratePanel.add(cbStars);
        ratePanel.add(new JLabel("Feedback:"));
        tfFeedback = new JTextField();
        ratePanel.add(tfFeedback);
        JButton btnGiveRating = new JButton("Give Rating");
        ratePanel.add(btnGiveRating);

        right.add(payPanel1);
        right.add(ratePanel);

        root.add(left, BorderLayout.WEST);
        root.add(center, BorderLayout.CENTER);
        root.add(right, BorderLayout.EAST);

        add(root);

        // Action listeners
        btnGenerateBill.addActionListener(e -> {
            try {
                int oid = Integer.parseInt(tfPayOrderId.getText().trim());

                // Order aur Payment details fetch karna
                RestaurantOrder order = orderService.getOrderById(oid);
                Payment payment = paymentService.getPaymentByOrderId(oid);

                if (order == null) {
                    JOptionPane.showMessageDialog(this, "Order not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Bill format banana
                StringBuilder bill = new StringBuilder();
                bill.append("========== Restaurant Bill ==========\n");
                bill.append("Order ID: ").append(order.getOrderId()).append("\n");
                bill.append("Table ID: ").append(order.getTableId()).append("\n");
                bill.append("Items: ").append(order.getItems()).append("\n");
                bill.append("Amount: ₹").append(order.getAmount()).append("\n");

                if (payment != null) {
                    bill.append("Payment Mode: ").append(payment.getMode()).append("\n");
                    bill.append("Payment Status: ").append(payment.getStatus()).append("\n");
                } else {
                    bill.append("Payment: Not Done\n");
                }

                bill.append("====================================\n");
                bill.append("   Thank You! Visit Again 😊");

                // Bill ko ek popup me dikhana
                JTextArea billArea = new JTextArea(bill.toString());
                billArea.setEditable(false);
                JOptionPane.showMessageDialog(this, new JScrollPane(billArea), "Generated Bill", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Order ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });


        // Tables
        btnRefreshTables.addActionListener(e -> loadTableData());

        btnAddTable.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfTableId.getText().trim());
                String status = tfTableStatus.getText().trim();
                if (status.isEmpty()) throw new Exception("Status required");
                tableService.addTable(new RestaurantTable(id, status));
                JOptionPane.showMessageDialog(this, "Table added");
                loadTableData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Table ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnUpdateTable.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfTableId.getText().trim());
                String status = tfTableStatus.getText().trim();
                if (status.isEmpty()) throw new Exception("Status required");
                tableService.updateTableStatus(id, status);
                JOptionPane.showMessageDialog(this, "Status updated");
                loadTableData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Table ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDeleteTable.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfTableId.getText().trim());
                tableService.deleteTable(id);
                JOptionPane.showMessageDialog(this, "Table deleted");
                loadTableData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Table ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Orders
        btnRefreshOrders.addActionListener(e -> loadOrdersData());

        btnPlaceOrder.addActionListener(e -> {
            try {
                int oid = Integer.parseInt(tfOrderId.getText().trim());
                int tid = Integer.parseInt(tfOrderTableId.getText().trim());
                String items = tfOrderItems.getText().trim();
                double amt = Double.parseDouble(tfOrderAmount.getText().trim());
                RestaurantOrder o = new RestaurantOrder(oid, tid, items, amt);
                orderService.placeOrder(o);
                JOptionPane.showMessageDialog(this, "Order placed");
                loadOrdersData();
                loadTableData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Order ID / Table ID / Amount invalid", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Payments
        btnMakePayment1.addActionListener(e -> {
            try {
                int oid = Integer.parseInt(tfPayOrderId.getText().trim());
                String mode = tfPayMode.getText().trim();
                String status = (String) cbPayStatus.getSelectedItem();
                if (mode.isEmpty()) throw new Exception("Mode required");
                Payment p = new Payment(0, oid, mode, status);
                paymentService.makePayment(p);
                JOptionPane.showMessageDialog(this, "Payment recorded");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Order ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnViewPayment1.addActionListener(e -> {
            try {
                int oid = Integer.parseInt(tfPayOrderId.getText().trim());
                Payment p = paymentService.getPaymentByOrderId(oid);
                if (p != null) {
                    JOptionPane.showMessageDialog(this, p.toString(), "Payment", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "No payment found for order " + oid);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Order ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Ratings
        btnGiveRating.addActionListener(e -> {
            try {
                int oid = Integer.parseInt(tfRateOrderId.getText().trim());
                int stars = (Integer) cbStars.getSelectedItem();
                String fb = tfFeedback.getText().trim();
                Rating r = new Rating(0, oid, stars, fb);
                ratingService.giveRating(r);
                JOptionPane.showMessageDialog(this, "Thanks for rating!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Order ID must be a number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Table click -> fill table fields
        tableList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int r = tableList.getSelectedRow();
                if (r >= 0) {
                    tfTableId.setText(tableModel.getValueAt(r,0).toString());
                    tfTableStatus.setText(tableModel.getValueAt(r,1).toString());
                }
            }
        });

        // Orders click -> fill order fields (optionally)
        ordersTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int r = ordersTable.getSelectedRow();
                if (r >= 0) {
                    tfOrderId.setText(ordersModel.getValueAt(r,0).toString());
                    tfOrderTableId.setText(ordersModel.getValueAt(r,1).toString());
                    tfOrderItems.setText(ordersModel.getValueAt(r,2).toString());
                    tfOrderAmount.setText(ordersModel.getValueAt(r,3).toString());
                }
            }
        });
    }

    private void loadTableData() {
        try {
            tableModel.setRowCount(0);
            List<RestaurantTable> list = tableService.viewTables();
            for (RestaurantTable t : list) tableModel.addRow(new Object[]{t.getTableId(), t.getStatus()});
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load tables: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadOrdersData() {
        try {
            ordersModel.setRowCount(0);
            List<RestaurantOrder> list = orderService.getAllOrders();
            for (RestaurantOrder o : list) ordersModel.addRow(new Object[]{o.getOrderId(), o.getTableId(), o.getItems(), o.getAmount()});
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load orders: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}
