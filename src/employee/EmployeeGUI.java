package employee;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public class EmployeeGUI extends JFrame {
    private EmployeeDAO employeeDAO;
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    // Input fields - ALL FIELDS DECLARED HERE
    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField deptField;
    private JTextField salaryField;
    private JTextField phoneField;
    private JTextField hireDateField;
    
    public EmployeeGUI() {
        employeeDAO = new EmployeeDAO();
        initComponents();
        loadEmployeeData();
        setTitle("Employee Management System");
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Top Panel - Title
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(33, 150, 243));
        JLabel titleLabel = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);
        
        // Center Panel - Table
        String[] columns = {"ID", "Name", "Email", "Department", "Salary", "Phone", "Hire Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        employeeTable = new JTable(tableModel);
        employeeTable.setFont(new Font("Arial", Font.PLAIN, 14));
        employeeTable.setRowHeight(25);
        employeeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Employee List"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Right Panel - Forms
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        rightPanel.setPreferredSize(new Dimension(380, 0));
        
        // ========== SEARCH PANEL ==========
        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search"));
        searchPanel.setMaximumSize(new Dimension(380, 100));
        
        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JButton searchBtn = new JButton("🔍 Search");
        searchBtn.setFont(new Font("Arial", Font.BOLD, 12));
        searchBtn.setBackground(new Color(33, 150, 243));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(e -> searchEmployees());
        
        JButton refreshBtn = new JButton("🔄 Refresh");
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 12));
        refreshBtn.setBackground(new Color(76, 175, 80));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.addActionListener(e -> {
            searchField.setText("");
            loadEmployeeData();
        });
        
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 5));
        btnPanel.add(searchBtn);
        btnPanel.add(refreshBtn);
        
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(btnPanel, BorderLayout.SOUTH);
        rightPanel.add(searchPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // ========== EMPLOYEE DETAILS FORM PANEL ==========
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Employee Details"));
        formPanel.setMaximumSize(new Dimension(380, 350));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Row 0: ID
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel idLabel = new JLabel("ID:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 12));
        formPanel.add(idLabel, gbc);
        
        gbc.gridx = 1;
        idField = new JTextField(15);
        idField.setEditable(false);
        idField.setBackground(Color.LIGHT_GRAY);
        formPanel.add(idField, gbc);
        
        // Row 1: Name
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel nameLabel = new JLabel("Name:*");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        nameLabel.setForeground(Color.RED);
        formPanel.add(nameLabel, gbc);
        
        gbc.gridx = 1;
        nameField = new JTextField(15);
        nameField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(nameField, gbc);
        
        // Row 2: Email
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel emailLabel = new JLabel("Email:*");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 12));
        emailLabel.setForeground(Color.RED);
        formPanel.add(emailLabel, gbc);
        
        gbc.gridx = 1;
        emailField = new JTextField(15);
        emailField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(emailField, gbc);
        
        // Row 3: Department
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel deptLabel = new JLabel("Department:*");
        deptLabel.setFont(new Font("Arial", Font.BOLD, 12));
        deptLabel.setForeground(Color.RED);
        formPanel.add(deptLabel, gbc);
        
        gbc.gridx = 1;
        deptField = new JTextField(15);
        deptField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(deptField, gbc);
        
        // Row 4: Salary
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel salaryLabel = new JLabel("Salary:*");
        salaryLabel.setFont(new Font("Arial", Font.BOLD, 12));
        salaryLabel.setForeground(Color.RED);
        formPanel.add(salaryLabel, gbc);
        
        gbc.gridx = 1;
        salaryField = new JTextField(15);
        salaryField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(salaryField, gbc);
        
        // Row 5: Phone
        gbc.gridx = 0; gbc.gridy = 5;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 12));
        formPanel.add(phoneLabel, gbc);
        
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        phoneField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(phoneField, gbc);
        
        // Row 6: Hire Date
        gbc.gridx = 0; gbc.gridy = 6;
        JLabel hireDateLabel = new JLabel("Hire Date (YYYY-MM-DD):*");
        hireDateLabel.setFont(new Font("Arial", Font.BOLD, 12));
        hireDateLabel.setForeground(Color.RED);
        formPanel.add(hireDateLabel, gbc);
        
        gbc.gridx = 1;
        hireDateField = new JTextField(15);
        hireDateField.setFont(new Font("Arial", Font.PLAIN, 12));
        formPanel.add(hireDateField, gbc);
        
        rightPanel.add(formPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // ========== ACTION BUTTONS PANEL ==========
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 5, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        buttonPanel.setMaximumSize(new Dimension(380, 250));
        
        JButton addBtn = createButton("➕ ADD EMPLOYEE", new Color(76, 175, 80));
        addBtn.addActionListener(e -> addEmployee());
        
        JButton updateBtn = createButton("✏️ UPDATE EMPLOYEE", new Color(33, 150, 243));
        updateBtn.addActionListener(e -> updateEmployee());
        
        JButton deleteBtn = createButton("🗑️ DELETE EMPLOYEE", new Color(244, 67, 54));
        deleteBtn.addActionListener(e -> deleteEmployee());
        
        JButton clearBtn = createButton("🗑️ CLEAR FORM", new Color(158, 158, 158));
        clearBtn.addActionListener(e -> clearForm());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        
        rightPanel.add(buttonPanel);
        
        add(rightPanel, BorderLayout.EAST);
        
        // ========== TABLE SELECTION LISTENER ==========
        employeeTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = employeeTable.getSelectedRow();
                if (selectedRow != -1) {
                    idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    emailField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    deptField.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    // Remove ₹ symbol if present
                    String salary = tableModel.getValueAt(selectedRow, 4).toString().replace("₹", "").trim();
                    salaryField.setText(salary);
                    phoneField.setText(tableModel.getValueAt(selectedRow, 5).toString());
                    hireDateField.setText(tableModel.getValueAt(selectedRow, 6).toString());
                }
            }
        });
        
        // ========== STATUS BAR ==========
        JPanel statusBar = new JPanel();
        statusBar.setBackground(Color.LIGHT_GRAY);
        JLabel statusLabel = new JLabel(" Ready - Double click on table row to load data");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusBar.add(statusLabel);
        add(statusBar, BorderLayout.SOUTH);
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
    
    private void loadEmployeeData() {
        tableModel.setRowCount(0);
        try {
            List<Employee> employees = employeeDAO.getAllEmployees();
            if (employees == null || employees.isEmpty()) {
                System.out.println("No employees found");
                return;
            }
            for (Employee emp : employees) {
                tableModel.addRow(new Object[]{
                    emp.getId(),
                    emp.getName(),
                    emp.getEmail(),
                    emp.getDepartment(),
                    "₹" + emp.getSalary(),
                    emp.getPhone(),
                    emp.getHireDate()
                });
            }
            System.out.println("Loaded " + employees.size() + " employees");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void searchEmployees() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadEmployeeData();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Employee> employees = employeeDAO.searchEmployees(keyword);
        for (Employee emp : employees) {
            tableModel.addRow(new Object[]{
                emp.getId(),
                emp.getName(),
                emp.getEmail(),
                emp.getDepartment(),
                "₹" + emp.getSalary(),
                emp.getPhone(),
                emp.getHireDate()
            });
        }
    }
    
    private void addEmployee() {
        if (!validateFields()) return;
        
        try {
            Employee emp = new Employee();
            emp.setName(nameField.getText().trim());
            emp.setEmail(emailField.getText().trim());
            emp.setDepartment(deptField.getText().trim());
            emp.setSalary(new BigDecimal(salaryField.getText().trim()));
            emp.setPhone(phoneField.getText().trim());
            emp.setHireDate(Date.valueOf(hireDateField.getText().trim()));
            
            if (employeeDAO.addEmployee(emp)) {
                JOptionPane.showMessageDialog(this, "✓ Employee added successfully!");
                clearForm();
                loadEmployeeData();
            } else {
                JOptionPane.showMessageDialog(this, "✗ Failed to add employee!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateEmployee() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select an employee from the table to update!");
            return;
        }
        
        if (!validateFields()) return;
        
        try {
            Employee emp = new Employee();
            emp.setId(Integer.parseInt(idField.getText()));
            emp.setName(nameField.getText().trim());
            emp.setEmail(emailField.getText().trim());
            emp.setDepartment(deptField.getText().trim());
            emp.setSalary(new BigDecimal(salaryField.getText().trim()));
            emp.setPhone(phoneField.getText().trim());
            emp.setHireDate(Date.valueOf(hireDateField.getText().trim()));
            
            if (employeeDAO.updateEmployee(emp)) {
                JOptionPane.showMessageDialog(this, "✓ Employee updated successfully!");
                clearForm();
                loadEmployeeData();
            } else {
                JOptionPane.showMessageDialog(this, "✗ Failed to update employee!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteEmployee() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select an employee from the table to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this employee?\n" +
            "Name: " + nameField.getText(),
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idField.getText());
            if (employeeDAO.deleteEmployee(id)) {
                JOptionPane.showMessageDialog(this, "✓ Employee deleted successfully!");
                clearForm();
                loadEmployeeData();
            } else {
                JOptionPane.showMessageDialog(this, "✗ Failed to delete employee!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private boolean validateFields() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required!");
            nameField.requestFocus();
            return false;
        }
        if (emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email is required!");
            emailField.requestFocus();
            return false;
        }
        if (deptField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Department is required!");
            deptField.requestFocus();
            return false;
        }
        if (salaryField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Salary is required!");
            salaryField.requestFocus();
            return false;
        }
        if (hireDateField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hire Date is required!\nFormat: YYYY-MM-DD");
            hireDateField.requestFocus();
            return false;
        }
        
        // Validate date format
        try {
            Date.valueOf(hireDateField.getText().trim());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid date format! Use YYYY-MM-DD\nExample: 2024-01-15");
            hireDateField.requestFocus();
            return false;
        }
        
        // Validate salary
        try {
            new BigDecimal(salaryField.getText().trim());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid salary! Enter a valid number");
            salaryField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        deptField.setText("");
        salaryField.setText("");
        phoneField.setText("");
        hireDateField.setText("");
        employeeTable.clearSelection();
        nameField.requestFocus();
    }
    
    public static void main(String[] args) {
        // Set Look and Feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new EmployeeGUI().setVisible(true);
        });
    }
}