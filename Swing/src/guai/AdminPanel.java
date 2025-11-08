package guai;



import com.dao.DishDao;
import com.dao.SettingsDao;
import com.model.Dish;
import com.model.Settings;
import com.service.DishService;
import com.service.SettingsService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminPanel extends JFrame {
    private DishService dishService;
    private SettingsService settingsService;

    private DefaultTableModel dishModel;
    private JTable dishTable;

    private JTextField tfName, tfPrice, tfCategory, tfDishId;
    private JTextField tfUpi, tfQr;

    public AdminPanel() {
        super("Admin Panel - Dish Management & Settings");
        dishService = new DishService(new DishDao());
        settingsService = new SettingsService(new SettingsDao());
        initUI();
        setSize(900,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loadDishes();
        loadSettings();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(8,8));
        // dish table
        dishModel = new DefaultTableModel(new Object[]{"ID","Name","Price","Category"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        dishTable = new JTable(dishModel);
        root.add(new JScrollPane(dishTable), BorderLayout.CENTER);

        // controls
        JPanel ctrl = new JPanel(new GridLayout(8,2,6,6));
        ctrl.setBorder(BorderFactory.createTitledBorder("Dish Controls"));
        ctrl.add(new JLabel("Dish ID (for update/delete):"));
        tfDishId = new JTextField();
        ctrl.add(tfDishId);

        ctrl.add(new JLabel("Name:"));
        tfName = new JTextField(); ctrl.add(tfName);
        ctrl.add(new JLabel("Price:"));
        tfPrice = new JTextField(); ctrl.add(tfPrice);
        ctrl.add(new JLabel("Category:"));
        tfCategory = new JTextField(); ctrl.add(tfCategory);

        JButton btnAdd = new JButton("Add Dish");
        JButton btnUpdate = new JButton("Update Dish");
        JButton btnDelete = new JButton("Delete Dish");
        JButton btnRefresh = new JButton("Refresh");

        ctrl.add(btnAdd); ctrl.add(btnUpdate);
        ctrl.add(btnDelete); ctrl.add(btnRefresh);

        // settings panel
        JPanel settingPanel = new JPanel(new GridLayout(4,2,6,6));
        settingPanel.setBorder(BorderFactory.createTitledBorder("Payment Settings (UPI/QR)"));
        settingPanel.add(new JLabel("UPI ID:"));
        tfUpi = new JTextField(); settingPanel.add(tfUpi);
        settingPanel.add(new JLabel("QR Link:"));
        tfQr = new JTextField(); settingPanel.add(tfQr);
        JButton btnSaveSettings = new JButton("Save Settings");
        settingPanel.add(btnSaveSettings);

        JPanel right = new JPanel(new BorderLayout(6,6));
        right.add(ctrl, BorderLayout.NORTH);
        right.add(settingPanel, BorderLayout.SOUTH);

        root.add(right, BorderLayout.EAST);
        add(root);

        // listeners
        btnRefresh.addActionListener(e -> loadDishes());
        btnAdd.addActionListener(e -> {
            try {
                String name = tfName.getText().trim();
                double price = Double.parseDouble(tfPrice.getText().trim());
                String cat = tfCategory.getText().trim();
                Dish d = new Dish(0, name, price, cat);
                dishService.addDish(d);
                JOptionPane.showMessageDialog(this, "Dish added");
                loadDishes();
                clearInputs();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Price invalid", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnUpdate.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfDishId.getText().trim());
                String name = tfName.getText().trim();
                double price = Double.parseDouble(tfPrice.getText().trim());
                String cat = tfCategory.getText().trim();
                Dish d = new Dish(id, name, price, cat);
                dishService.update(d);
                JOptionPane.showMessageDialog(this, "Dish updated");
                loadDishes();
                clearInputs();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID / Price invalid", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfDishId.getText().trim());
                dishService.delete(id);
                JOptionPane.showMessageDialog(this, "Dish deleted");
                loadDishes();
                clearInputs();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID invalid", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSaveSettings.addActionListener(e -> {
            try {
                String upi = tfUpi.getText().trim();
                String qr = tfQr.getText().trim();
                Settings s = new Settings(0, upi, qr);
                settingsService.save(s);
                JOptionPane.showMessageDialog(this, "Settings saved");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // table click -> fill fields
        dishTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int r = dishTable.getSelectedRow();
                if (r >= 0) {
                    tfDishId.setText(dishModel.getValueAt(r,0).toString());
                    tfName.setText(dishModel.getValueAt(r,1).toString());
                    tfPrice.setText(dishModel.getValueAt(r,2).toString());
                    tfCategory.setText(dishModel.getValueAt(r,3).toString());
                }
            }
        });
    }

    private void clearInputs() {
        tfDishId.setText("");
        tfName.setText("");
        tfPrice.setText("");
        tfCategory.setText("");
    }

    private void loadDishes() {
        try {
            dishModel.setRowCount(0);
            for (Dish d : dishService.getAll()) {
                dishModel.addRow(new Object[]{d.getId(), d.getName(), d.getPrice(), d.getCategory()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load dishes: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSettings() {
        try {
            Settings s = settingsService.get();
            if (s != null) {
                tfUpi.setText(s.getUpiId());
                tfQr.setText(s.getQrCodeLink());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to load settings: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
