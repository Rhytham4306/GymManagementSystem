package view;

import controller.GymController;
import model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class GymView extends JFrame {

    private final GymController controller = new GymController();
    private final DefaultTableModel tableModel;

    // Form fields
    private final JTextField txtId = new JTextField();
    private final JTextField txtName = new JTextField();
    private final JTextField txtAge = new JTextField();
    private final JTextField txtYear = new JTextField();

    // Search field (make it bigger inside constructor)
    private final JTextField txtSearch = new JTextField();

    private final JComboBox<String> cmbType = new JComboBox<>(new String[]{"Regular", "Premium"});
    private final JLabel lblStats = new JLabel("Stats");

    public GymView() {
        setTitle("Gym Management System");
        setSize(900, 500);
        setLayout(new BorderLayout());

        // ✅ Fix: configure component INSIDE constructor (not at class level)
        txtSearch.setPreferredSize(new Dimension(180, 28));

        // TABLE
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Type", "Join Year"}, 0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // TOP FORM PANEL
        JPanel topPanel = new JPanel(new GridLayout(2, 6, 8, 6));

        topPanel.add(new JLabel("ID"));
        topPanel.add(new JLabel("Name"));
        topPanel.add(new JLabel("Age"));
        topPanel.add(new JLabel("Type"));
        topPanel.add(new JLabel("Year"));
        topPanel.add(new JLabel(""));

        topPanel.add(txtId);
        topPanel.add(txtName);
        topPanel.add(txtAge);
        topPanel.add(cmbType);
        topPanel.add(txtYear);

        JButton btnAdd = new JButton("Add");
        topPanel.add(btnAdd);

        add(topPanel, BorderLayout.NORTH);

        // BOTTOM BUTTON PANEL
        JPanel bottomPanel = new JPanel();

        JButton btnDelete = new JButton("Delete");
        JButton btnSort = new JButton("Sort by Year");
        JButton btnSearch = new JButton("Search Name");

        bottomPanel.add(new JLabel("Search:"));
        bottomPanel.add(txtSearch);
        bottomPanel.add(btnSearch);
        bottomPanel.add(btnSort);
        bottomPanel.add(btnDelete);
        bottomPanel.add(lblStats);

        add(bottomPanel, BorderLayout.SOUTH);

        // ✅ LOAD SOME DEFAULT STATS
        updateStats();

        // ADD MEMBER (with proper name empty validation)
        btnAdd.addActionListener(e -> {
            // Name validation (also blocks spaces)
            if (txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name cannot be empty");
                return;
            }

            try {
                int age = Integer.parseInt(txtAge.getText().trim());
                int year = Integer.parseInt(txtYear.getText().trim());

                if (age <= 0) {
                    JOptionPane.showMessageDialog(this, "Age must be a positive number");
                    return;
                }

                if (year < 2000 || year > 2025) {
                    JOptionPane.showMessageDialog(this, "Year must be between 2000 and 2025");
                    return;
                }

                Member m = new Member(
                        txtId.getText().trim(),
                        txtName.getText().trim(),
                        age,
                        cmbType.getSelectedItem().toString(),
                        year
                );

                controller.addMember(m);

                refreshTable(controller.getMembers());
                updateStats();

                // Optional: clear fields after add
                txtId.setText("");
                txtName.setText("");
                txtAge.setText("");
                txtYear.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age and Year must be numbers");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input data");
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                controller.deleteMember(row);
                refreshTable(controller.getMembers());
                updateStats();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete");
            }
        });

        // SORT
        btnSort.addActionListener(e -> {
            controller.sortByYear(true);
            refreshTable(controller.getMembers());
        });

        // SEARCH (if empty search => show all again)
        btnSearch.addActionListener(e -> {
            String key = txtSearch.getText().trim();
            if (key.isEmpty()) {
                refreshTable(controller.getMembers());
                return;
            }
            ArrayList<Member> result = controller.searchByName(key);
            refreshTable(result);
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void refreshTable(ArrayList<Member> list) {
        tableModel.setRowCount(0);
        for (Member m : list) {
            tableModel.addRow(new Object[]{
                    m.getMemberId(),
                    m.getName(),
                    m.getAge(),
                    m.getMembershipType(),
                    m.getJoinYear()
            });
        }
    }

    private void updateStats() {
        lblStats.setText("Total Members: " + controller.getTotalMembers()
                + " | Premium: " + controller.getPremiumCount());
    }
}
