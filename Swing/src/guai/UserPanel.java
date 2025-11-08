package guai;


import com.dao.DishDao;
import com.dao.PaymentDao;
import com.dao.SettingsDao;
import com.dao.TableDao;
import com.model.Dish;
import com.model.OrderItem;
import com.model.Payment;
import com.model.Settings;
import com.model.RestaurantTable;
import com.service.DishService;
import com.service.OrderService;
import com.service.PaymentService;
import com.service.SettingsService;
import com.service.TableService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class UserPanel extends JFrame {
    private DishService dishService;
    private OrderService orderService;
    private PaymentService paymentService;
    private SettingsService settingsService;
    private TableService tableService;

    private DefaultTableModel menuModel;
    private JTable menuTable;

    private DefaultTableModel cartModel;
    private JTable cartTable;

    private JTextField tfSearch, tfQty, tfTableId;
    private JLabel lblTotal;

    private List<OrderItem> cart = new ArrayList<>();

    public UserPanel() {
        super("User Panel - Browse & Order");
        dishService = new DishService(new DishDao());
        orderService = new OrderService(new com.dao.OrderDao());
        paymentService = new PaymentService(new PaymentDao());
        settingsService = new SettingsService(new SettingsDao());
        tableService = new TableService(new TableDao());

        initUI();
        setSize(1000,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loadMenu();
        loadTables(); // optional to show table list in console or elsewhere
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(8,8));

        // Top: search & table select
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT,8,8));
        tfSearch = new JTextField(30);
        JButton btnSearch = new JButton("Search");
        top.add(new JLabel("Search:")); top.add(tfSearch); top.add(btnSearch);
        top.add(new JLabel("Table ID:"));
        tfTableId = new JTextField(5);
        top.add(tfTableId);
        root.add(top, BorderLayout.NORTH);

        // Center: menu and cart side-by-side
        JPanel center = new JPanel(new GridLayout(1,2,8,8));

        // menu
        menuModel = new DefaultTableModel(new Object[]{"Dish ID","Name","Price","Category"},0) {
            public boolean isCellEditable(int r,int c){ return false; }
        };
        menuTable = new JTable(menuModel);
        center.add(new JScrollPane(menuTable));

        // cart
        cartModel = new DefaultTableModel(new Object[]{"Dish ID","Name","Qty","UnitPrice","LineTotal"},0) {
            public boolean isCellEditable(int r,int c){ return false; }
        };
        cartTable = new JTable(cartModel);
        center.add(new JScrollPane(cartTable));

        root.add(center, BorderLayout.CENTER);

        // Bottom controls
        JPanel bottom = new JPanel(new GridLayout(3,1,6,6));

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,6,6));
        addPanel.add(new JLabel("Qty:"));
        tfQty = new JTextField(4);
        addPanel.add(tfQty);
        JButton btnAddToCart = new JButton("Add to Cart");
        addPanel.add(btnAddToCart);
        JButton btnRemove = new JButton("Remove Selected from Cart");
        addPanel.add(btnRemove);
        bottom.add(addPanel);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,6,6));
        lblTotal = new JLabel("Total: ₹0.0");
        actionPanel.add(lblTotal);
        JButton btnPlaceOrder = new JButton("Place Order");
        actionPanel.add(btnPlaceOrder);
        JButton btnShowUPI = new JButton("Show UPI/QR");
        actionPanel.add(btnShowUPI);
        bottom.add(actionPanel);

        JPanel misc = new JPanel(new FlowLayout(FlowLayout.LEFT,6,6));
        JButton btnClear = new JButton("Clear Cart");
        misc.add(btnClear);
        JButton btnBackToLogin = new JButton("Back to Login");
        misc.add(btnBackToLogin);
        bottom.add(misc);

        root.add(bottom, BorderLayout.SOUTH);
        add(root);

        // listeners
        btnSearch.addActionListener(e -> {
            try {
                String q = tfSearch.getText().trim();
                menuModel.setRowCount(0);
                for (Dish d : dishService.search(q)) {
                    menuModel.addRow(new Object[]{d.getId(), d.getName(), d.getPrice(), d.getCategory()});
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Search failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAddToCart.addActionListener(e -> {
            try {
                int r = menuTable.getSelectedRow();
                if (r < 0) { JOptionPane.showMessageDialog(this, "Select a dish"); return; }
                int dishId = (Integer) menuModel.getValueAt(r,0);
                String name = menuModel.getValueAt(r,1).toString();
                double price = Double.parseDouble(menuModel.getValueAt(r,2).toString());
                int qty = Integer.parseInt(tfQty.getText().trim());
                if (qty <= 0) throw new NumberFormatException();
                // see if already in cart
                boolean found = false;
                for (OrderItem it : cart) {
                    if (it.getDishId() == dishId) {
                        it.setQuantity(it.getQuantity() + qty);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    OrderItem it = new OrderItem();
                    it.setDishId(dishId);
                    it.setQuantity(qty);
                    it.setUnitPrice(price);
                    cart.add(it);
                }
                refreshCart();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantity invalid", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRemove.addActionListener(e -> {
            int r = cartTable.getSelectedRow();
            if (r >= 0) {
                int dishId = (Integer) cartModel.getValueAt(r,0);
                cart.removeIf(it -> it.getDishId() == dishId);
                refreshCart();
            } else {
                JOptionPane.showMessageDialog(this, "Select cart row to remove");
            }
        });

        btnClear.addActionListener(e -> {
            cart.clear();
            refreshCart();
        });

        btnPlaceOrder.addActionListener(e -> {
            try {
                if (cart.isEmpty()) { JOptionPane.showMessageDialog(this, "Cart empty"); return; }
                int tableId = Integer.parseInt(tfTableId.getText().trim());
                // attach unitPrice already set
                int orderId = orderService.placeOrder(tableId, cart);
                JOptionPane.showMessageDialog(this, "Order placed id: " + orderId);
                // show bill & payment option
                showBill(orderId);
                cart.clear();
                refreshCart();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Table ID invalid", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Place order failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnShowUPI.addActionListener(e -> {
            try {
                Settings s = settingsService.get();
                if (s == null) JOptionPane.showMessageDialog(this, "UPI not configured by admin");
                else {
                    String msg = "UPI: " + s.getUpiId() + "\nQR link: " + s.getQrCodeLink();
                    JOptionPane.showMessageDialog(this, msg, "Payment Info", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBackToLogin.addActionListener(e -> {
            AdminLogin al = new AdminLogin();
            al.setVisible(true);
            this.dispose();
        });
    }

    private void refreshCart() {
        cartModel.setRowCount(0);
        double total = 0;
        for (OrderItem it : cart) {
            // attempt to get name for dishId
            String name = "";
            try {
                Dish d = dishService.getAll().stream().filter(x -> x.getId() == it.getDishId()).findFirst().orElse(null);
                if (d != null) name = d.getName();
            } catch (Exception ignored) {}
            double line = it.getUnitPrice() * it.getQuantity();
            cartModel.addRow(new Object[]{it.getDishId(), name, it.getQuantity(), it.getUnitPrice(), line});
            total += line;
        }
        lblTotal.setText("Total: ₹" + total);
    }

    private void loadMenu() {
        try {
            menuModel.setRowCount(0);
            for (Dish d : dishService.getAll()) {
                menuModel.addRow(new Object[]{d.getId(), d.getName(), d.getPrice(), d.getCategory()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load menu: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadTables() {
        try {
            // optional: you can create a small dialog showing tables
            // List<RestaurantTable> list = tableService.viewTables();
            // for (RestaurantTable t : list) System.out.println(t);
        } catch (Exception ignored) {}
    }

    private void showBill(int orderId) {
        try {
            com.model.Order order = orderService.getOrderById(orderId);
            Payment p = paymentService.getPaymentByOrderId(orderId);
            Settings s = settingsService.get();

            StringBuilder bill = new StringBuilder();
            bill.append("==== BILL ====\n");
            bill.append("Order ID: ").append(order.getOrderID()).append("\n");
            bill.append("Table: ").append(order.getTableID()).append("\n");
            bill.append("Date: ").append(order.getOrderDate()).append("\n\n");
            bill.append("Items:\n");
                OrderItem it;
				try { name = dishService.getAll().stream().filter(d -> d.getId() == it.getDishId()).findFirst().map(Dish::getName).orElse(""); } catch (Exception ignored) {}
                bill.append(getName()).append(" x").append(it.getQuantity()).append(" = ₹").append(it.getLineTotal()).append("\n");
        }
            bill.append("\nTotal: ₹").append(order.getTotal()).append("\n\n");
            if (p != null) {
                bill.append("Payment: ").append(p.getMode()).append(" - ").append(p.getStatus()).append("\n");
            } else {
                if (s != null) bill.append("Pay via UPI: ").append(s.getUpiId()).append("\nQR: ").append(s.getQrCodeLink()).append("\n");
                else bill.append("Payment info not configured\n");
            }
            JTextArea area = new JTextArea(bill.toString());
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Bill", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to show bill: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
