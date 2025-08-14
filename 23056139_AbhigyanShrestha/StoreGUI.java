import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class StoreGUI extends JFrame implements ActionListener {
    private ArrayList<Store> stores;
    private JTextField storeIdFieldDepartment, storeNameFieldDepartment, locationFieldDepartment, openingHourFieldDepartment, totalSalesFieldDepartment, totalDiscountFieldDepartment;
    private JTextField storeIdFieldRetailer, storeNameFieldRetailer, locationFieldRetailer, openingHourFieldRetailer, totalSalesFieldRetailer, VATinclusivePriceField, loyaltyPointField;
    private JTextField productNameField, markedPriceField, discountPriceField;
    private JCheckBox isPaymentOnlineCheckBox, isInSalesCheckBox;
    private JPanel mainPanel, departmentPanel, retailerPanel;

    public StoreGUI() {
        stores = new ArrayList<>();
        setTitle("STORE MANAGEMENT SYSTEM");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = createMainPanel();
        departmentPanel = createDepartmentPanel();
        retailerPanel = createRetailerPanel();

        add(mainPanel);
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null); // Using absolute positioning

        JLabel storeNameLabel = new JLabel("Swasti Department Store");
        storeNameLabel.setFont(new Font("Arial", Font.BOLD, 24));
        storeNameLabel.setBounds(500, 250, 400, 30);
        mainPanel.add(storeNameLabel);

        JButton addDepartmentButton = new JButton("ADD DEPARTMENT");
        addDepartmentButton.setBounds(500, 450, 300, 80);
        addDepartmentButton.addActionListener(e -> showDepartmentPanel());
        mainPanel.add(addDepartmentButton);

        JButton addRetailerButton = new JButton("ADD RETAILER");
        addRetailerButton.setBounds(500, 350, 300, 80);
        addRetailerButton.addActionListener(e -> showRetailerPanel());
        mainPanel.add(addRetailerButton);

        return mainPanel;
    }

    private JPanel createDepartmentPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 1000, 700);

        // Create labels and text fields for department details
        panel.add(createLabel("Store ID:", 50, 50));
        storeIdFieldDepartment = createTextField(150, 50);
        panel.add(storeIdFieldDepartment);

        panel.add(createLabel("Store Name:", 50, 80));
        storeNameFieldDepartment = createTextField(150, 80);
        panel.add(storeNameFieldDepartment);

        panel.add(createLabel("Location:", 50, 110));
        locationFieldDepartment = createTextField(150, 110);
        panel.add(locationFieldDepartment);

        panel.add(createLabel("Opening Hour:", 50, 140));
        openingHourFieldDepartment = createTextField(150, 140);
        panel.add(openingHourFieldDepartment);

        panel.add(createLabel("Total Sales:", 50, 170));
        totalSalesFieldDepartment = createTextField(150, 170);
        panel.add(totalSalesFieldDepartment);

        panel.add(createLabel("Total Discount (%):", 50, 200));
        totalDiscountFieldDepartment = createTextField(150, 200);
        panel.add(totalDiscountFieldDepartment);

        panel.add(createLabel("Product Name:", 50, 230));
        productNameField = createTextField(150, 230);
        panel.add(productNameField);

        panel.add(createLabel("Marked Price:", 50, 260));
        markedPriceField = createTextField(150, 260);
        panel.add(markedPriceField);
        
        // Field to display discount price
        panel.add(createLabel("Discount Price:", 50, 290));
        discountPriceField = createTextField(150, 290);
        discountPriceField.setEditable(false); // Make it non-editable
        panel.add(discountPriceField);

        JButton addDepartmentButton = new JButton("Add Department");
        addDepartmentButton.setBounds(50, 370, 150, 30);
        addDepartmentButton.addActionListener(this);
        panel.add(addDepartmentButton);

        JButton calculateDiscountPriceButton = new JButton("Calculate Discount Price");
        calculateDiscountPriceButton.setBounds(210, 370, 200, 30);
        calculateDiscountPriceButton.addActionListener(e -> calculateDiscountPrice());
        panel.add(calculateDiscountPriceButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(50, 420, 80, 30);
        clearButton.addActionListener(e -> clearFields(departmentPanel));
        panel.add(clearButton);

        JButton displayButton = new JButton("Display Departments");
        displayButton.setBounds(150, 420, 200, 30);
        displayButton.addActionListener(e -> displayDepartments());
        panel.add(displayButton);

        JLabel isInSalesLabel = new JLabel("In Sales:");
        isInSalesLabel.setBounds(50, 330, 100, 20);
        panel.add(isInSalesLabel);

        isInSalesCheckBox = new JCheckBox();
        isInSalesCheckBox.setBounds(150, 330, 20, 20);
        panel.add(isInSalesCheckBox);

        JButton backButton = new JButton("Back");
        backButton.setBounds(370, 420, 100, 30);
        backButton.addActionListener(e -> showMainPanel());
        panel.add(backButton);

        return panel;
    }

    private JPanel createRetailerPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 1000, 700);

        // Create labels and text fields for retailer details
        panel.add(createLabel("Store ID:", 50, 50));
        storeIdFieldRetailer = createTextField(150, 50);
        panel.add(storeIdFieldRetailer);

        panel.add(createLabel("Store Name:", 50, 80));
        storeNameFieldRetailer = createTextField(150, 80);
        panel.add(storeNameFieldRetailer);

        panel.add(createLabel("Location:", 50, 110));
        locationFieldRetailer = createTextField(150, 110);
        panel.add(locationFieldRetailer);

        panel.add(createLabel("Opening Hour:", 50, 140));
        openingHourFieldRetailer = createTextField(150, 140);
        panel.add(openingHourFieldRetailer);

        panel.add(createLabel("Total Sales:", 50, 170));
        totalSalesFieldRetailer = createTextField(150, 170);
        panel.add(totalSalesFieldRetailer);

        panel.add(createLabel("VAT Inclusive Price:", 50, 200));
        VATinclusivePriceField = createTextField(150, 200);
        panel.add(VATinclusivePriceField);

        panel.add(createLabel("Loyalty Points:", 50, 230));
        loyaltyPointField = createTextField(150, 230);
        panel.add(loyaltyPointField);

        JLabel isPaymentOnlineLabel = new JLabel("Payment Online:");
        isPaymentOnlineLabel.setBounds(50, 260, 100, 20);
        panel.add(isPaymentOnlineLabel);

        isPaymentOnlineCheckBox = new JCheckBox();
        isPaymentOnlineCheckBox.setBounds(150, 260, 20, 20);
        panel.add(isPaymentOnlineCheckBox);

        JButton addRetailerButton = new JButton("Add Retailer");
        addRetailerButton.setBounds(50, 290, 150, 30);
        addRetailerButton.addActionListener(this);
        panel.add(addRetailerButton);

        JButton clearRetailerButton = new JButton("Clear");
        clearRetailerButton.setBounds(50, 330, 80, 30);
        clearRetailerButton.addActionListener(e -> clearFields(retailerPanel));
        panel.add(clearRetailerButton);

        JButton displayRetailersButton = new JButton("Display Retailers");
        displayRetailersButton.setBounds(150, 330, 200, 30);
        displayRetailersButton.addActionListener(e -> displayRetailers());
        panel.add(displayRetailersButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(360, 330, 100, 30);
        backButton.addActionListener(e -> showMainPanel());
        panel.add(backButton);

        return panel;
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 20);
        return label;
    }

    private JTextField createTextField(int x, int y) {
        JTextField textField = new JTextField();
        textField.setBounds(x, y, 150, 20);
        return textField;
    }

    private void showDepartmentPanel() {
        remove(mainPanel);
        add(departmentPanel);
        revalidate();
        repaint();
    }

    private void showRetailerPanel() {
        remove(mainPanel);
        add(retailerPanel);
        revalidate();
        repaint();
    }

    private void showMainPanel() {
        remove(departmentPanel);
        remove(retailerPanel);
        add(mainPanel);
        revalidate();
        repaint();
    }

    private void clearFields(JPanel panel) {
        for (Component component : panel.getComponents()) {
            if (component instanceof JTextField) {
                ((JTextField) component).setText("");
            }
            if (component instanceof JCheckBox) {
                ((JCheckBox) component).setSelected(false);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        if (command.equals("Add Department")) {
            addDepartment();
        } else if (command.equals("Add Retailer")) {
            addRetailer();
        }
    }

    private void addDepartment() {
        String  storeId = storeIdFieldDepartment.getText();
        String storeName = storeNameFieldDepartment.getText();
        String location = locationFieldDepartment.getText();
        String openingHour = openingHourFieldDepartment.getText();
        double totalSales = Double.parseDouble(totalSalesFieldDepartment.getText());
        double totalDiscount = Double.parseDouble(totalDiscountFieldDepartment.getText());
        String productName = productNameField.getText();
        double markedPrice = Double.parseDouble(markedPriceField.getText());
        boolean isInSales = isInSalesCheckBox.isSelected();

        Department department = new Department(storeId, storeName, location, openingHour, totalSales, totalDiscount, productName, markedPrice, isInSales);
        stores.add(department);
        JOptionPane.showMessageDialog(this, "Department added successfully!");
        clearFields(departmentPanel);
    }

    private void addRetailer() {
        String storeId = storeIdFieldRetailer.getText();
        String storeName = storeNameFieldRetailer.getText();
        String location = locationFieldRetailer.getText();
        String openingHour = openingHourFieldRetailer.getText();
        double totalSales = Double.parseDouble(totalSalesFieldRetailer.getText());
        double VATinclusivePrice = Double.parseDouble(VATinclusivePriceField.getText());
        int loyaltyPoint = Integer.parseInt(loyaltyPointField.getText());
        boolean isPaymentOnline = isPaymentOnlineCheckBox.isSelected();

        Retailer retailer = new Retailer(storeId, storeName, location, openingHour, totalSales, VATinclusivePrice, loyaltyPoint, isPaymentOnline);
        stores.add(retailer);
        JOptionPane.showMessageDialog(this, "Retailer added successfully!");
        clearFields(retailerPanel);
    }

    private void calculateDiscountPrice() {
        try {
            double markedPrice = Double.parseDouble(markedPriceField.getText());
            double totalDiscount = Double.parseDouble(totalDiscountFieldDepartment.getText());

            // Calculate discount price
            double discountAmount = markedPrice * (totalDiscount / 100);
            double discountPrice = markedPrice - discountAmount;

            // Display the discount price in the text field
            discountPriceField.setText(String.format("%.2f", discountPrice));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for marked price and total discount.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayDepartments() {
        StringBuilder departmentList = new StringBuilder("Departments:\n");
        for (Store store : stores) {
            if (store instanceof Department) {
                departmentList.append(store.toString()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(this, departmentList.toString());
    }

    private void displayRetailers() {
        StringBuilder retailerList = new StringBuilder("Retailers:\n");
        for (Store store : stores) {
            if (store instanceof Retailer) {
                retailerList.append(store.toString()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(this, retailerList.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StoreGUI storeGUI = new StoreGUI();
            storeGUI.setVisible(true);
        });
    }
}