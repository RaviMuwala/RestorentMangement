package gui;



	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;
	import com.model.RestaurantTable;

	public class MainGUI extends JFrame {

	    private JTextField tableIdField;
	    private JTextField statusField;
	    private JButton saveButton;

	    public MainGUI() {
	        setTitle("Restaurant Table Management");
	        setSize(400, 200);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null); // center screen

	        // Create panel
	        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

	        // Components
	        JLabel tableIdLabel = new JLabel("Table ID:");
	        tableIdField = new JTextField();

	        JLabel statusLabel = new JLabel("Status:");
	        statusField = new JTextField();

	        saveButton = new JButton("Save Table");

	        // Add components to panel
	        panel.add(tableIdLabel);
	        panel.add(tableIdField);
	        panel.add(statusLabel);
	        panel.add(statusField);
	        panel.add(new JLabel()); // empty space
	        panel.add(saveButton);

	        // Add panel to frame
	        add(panel);

	        // Button Action
	        saveButton.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                try {
	                    int tableId = Integer.parseInt(tableIdField.getText());
	                    String status = statusField.getText();

	                    RestaurantTable table = new RestaurantTable(tableId, status);

	                    // For now just show in console
	                    System.out.println("Saved: " + table);

	                    JOptionPane.showMessageDialog(MainGUI.this,
	                            "Table saved successfully!\n" + table,
	                            "Success", JOptionPane.INFORMATION_MESSAGE);

	                } catch (NumberFormatException ex) {
	                    JOptionPane.showMessageDialog(MainGUI.this,
	                            "Invalid Table ID. Please enter a number.",
	                            "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            }
	        });
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            new MainGUI().setVisible(true);
	        });
	    }
	}



