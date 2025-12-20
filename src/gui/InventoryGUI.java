import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class InventoryGUI {

    private final InventoryManager manager = new InventoryManager();
    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public InventoryGUI() {
        frame = new JFrame("Inventory Management System");
        frame.setSize(700, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID","Name","Price","Quantity","Type","ExpiryDate"},0);
        table = new JTable(model);
        refreshTable();

        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton addBtn = new JButton("Add Product");
        addBtn.addActionListener(e -> addProduct());
        JButton updateBtn = new JButton("Update Product");
        updateBtn.addActionListener(e -> updateProduct());
        JButton deleteBtn = new JButton("Delete Product");
        deleteBtn.addActionListener(e -> deleteProduct());

        panel.add(addBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        frame.add(panel, BorderLayout.SOUTH);

        frame.setVisible(true);

        new Thread(() -> {
            while(true){
                try { Thread.sleep(5000); } catch(InterruptedException ignored){}
                SwingUtilities.invokeLater(this::refreshTable);
            }
        }).start();
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Product p : manager.getProducts()) {
            if (p instanceof PerishableProduct) {
                model.addRow(new Object[]{p.getId(), p.getName(), p.getPrice(), p.getQuantity(), p.getType(),
                        ((PerishableProduct)p).getExpiryDate()});
            } else {
                model.addRow(new Object[]{p.getId(), p.getName(), p.getPrice(), p.getQuantity(), p.getType(), ""});
            }
        }
    }

    private void addProduct() {
        String name = JOptionPane.showInputDialog(frame,"Enter Name:");
        double price = Double.parseDouble(JOptionPane.showInputDialog(frame,"Enter Price:"));
        int qty = Integer.parseInt(JOptionPane.showInputDialog(frame,"Enter Quantity:"));
        String type = JOptionPane.showInputDialog(frame,"Enter Type (General/Perishable):");
        Product p;

        if ("Perishable".equalsIgnoreCase(type)) {
            String expiry;
            while (true) {
                expiry = JOptionPane.showInputDialog(frame, "Enter Expiry Date (YYYY-MM-DD):");
                if (expiry != null && expiry.matches("\\d{4}-\\d{2}-\\d{2}")) break;
                JOptionPane.showMessageDialog(frame, "Invalid date format. Use YYYY-MM-DD.");
            }
            p = new PerishableProduct(0, name, price, qty, expiry);
        } else {
            p = new GeneralProduct(0,name,price,qty);
        }

        manager.addProduct(p);
        refreshTable();
    }

    private void updateProduct() {
        int row = table.getSelectedRow();
        if(row==-1) { JOptionPane.showMessageDialog(frame,"Select a row!"); return; }

        int id = (int)table.getValueAt(row,0);
        Product old = manager.getProducts().stream().filter(p->p.getId()==id).findFirst().orElse(null);
        if(old==null) return;

        String name = JOptionPane.showInputDialog(frame,"Enter New Name:", old.getName());
        double price = Double.parseDouble(JOptionPane.showInputDialog(frame,"Enter New Price:", old.getPrice()));
        int qty = Integer.parseInt(JOptionPane.showInputDialog(frame,"Enter New Quantity:", old.getQuantity()));
        Product p;

        if (old instanceof PerishableProduct) {
            String expiry;
            while (true) {
                expiry = JOptionPane.showInputDialog(frame, "Enter New Expiry Date (YYYY-MM-DD):");
                if (expiry != null && expiry.matches("\\d{4}-\\d{2}-\\d{2}")) break;
                JOptionPane.showMessageDialog(frame, "Invalid date format. Use YYYY-MM-DD.");
            }
            p = new PerishableProduct(old.getId(), name, price, qty, expiry);
        } else {
            p = new GeneralProduct(old.getId(), name, price, qty);
        }

        manager.updateProduct(p);
        refreshTable();
    }

    private void deleteProduct() {
        int row = table.getSelectedRow();
        if(row==-1) { JOptionPane.showMessageDialog(frame,"Select a row!"); return; }

        int id = (int)table.getValueAt(row,0);
        manager.deleteProduct(id);
        refreshTable();
    }

    private boolean isValidDate(String dateStr) {
        try {
            dateFormat.setLenient(false);
            Date date = dateFormat.parse(dateStr);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}
