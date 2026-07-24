import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame implements ActionListener {

    // Labels
    JLabel lblTitle;
    JLabel lblId;
    JLabel lblName;
    JLabel lblMarks;

    // TextFields
    JTextField txtId;
    JTextField txtName;
    JTextField txtMarks;

    // Buttons
    JButton btnAdd;
    JButton btnUpdate;
    JButton btnDelete;
    JButton btnSearch;
    JButton btnClear;

    // JTable
    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    public Dashboard() {

        setTitle("Student Grade Tracker");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240,248,255));

        // ==========================
        // TITLE
        // ==========================

        lblTitle = new JLabel("STUDENT GRADE TRACKER");

        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
lblTitle.setForeground(new Color(0,102,204));
        lblTitle.setBounds(260, 20, 400, 40);

        add(lblTitle);

        // ==========================
        // ID
        // ==========================

        lblId = new JLabel("Student ID");

        lblId.setBounds(40, 90, 100, 30);

        add(lblId);

        txtId = new JTextField();

        txtId.setBounds(150, 90, 200, 30);

        add(txtId);

        // ==========================
        // NAME
        // ==========================

        lblName = new JLabel("Student Name");

        lblName.setBounds(40, 140, 100, 30);

        add(lblName);

        txtName = new JTextField();

        txtName.setBounds(150, 140, 200, 30);

        add(txtName);

        // ==========================
        // MARKS
        // ==========================

        lblMarks = new JLabel("Marks");

        lblMarks.setBounds(40, 190, 100, 30);

        add(lblMarks);

        txtMarks = new JTextField();

        txtMarks.setBounds(150, 190, 200, 30);

        add(txtMarks);

        // ==========================
        // BUTTONS
        // ==========================

        btnAdd = new JButton("ADD");
        btnAdd.setBounds(420, 90, 120, 35);
        btnAdd.addActionListener(this);
        add(btnAdd);
        btnAdd.setBackground(new Color(46,204,113));
btnAdd.setForeground(Color.BLACK);
        btnUpdate = new JButton("UPDATE");
        btnUpdate.setBounds(560, 90, 120, 35);
        btnUpdate.addActionListener(this);
        add(btnUpdate);
        btnUpdate.setBackground(new Color(52,152,219));
btnUpdate.setForeground(Color.BLACK);

        btnDelete = new JButton("DELETE");
        btnDelete.setBounds(700, 90, 120, 35);
        btnDelete.addActionListener(this);
        add(btnDelete);
        btnDelete.setBackground(new Color(231,76,60));
btnDelete.setForeground(Color.BLACK);

        btnSearch = new JButton("SEARCH");
        btnSearch.setBounds(420, 150, 120, 35);
        btnSearch.addActionListener(this);
        add(btnSearch);
        btnSearch.setBackground(new Color(241,196,15));
btnSearch.setForeground(Color.BLACK);

        btnClear = new JButton("CLEAR");
        btnClear.setBounds(560, 150, 120, 35);
        btnClear.addActionListener(this);
        add(btnClear);
        btnClear.setBackground(new Color(149,165,166));
btnClear.setForeground(Color.BLACK);

        // ==========================
        // TABLE
        // ==========================

        model = new DefaultTableModel();

        model.addColumn("S.NO");
        model.addColumn("ID");
        model.addColumn("NAME");
        model.addColumn("MARKS");
        model.addColumn("GRADE");

        table = new JTable(model);
        table.setRowHeight(28);
table.setFont(new Font("Arial", Font.PLAIN, 14));
table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        scrollPane = new JScrollPane(table);

        scrollPane.setBounds(40, 270, 780, 250);

        add(scrollPane);

        FileManager.loadStudents(model);

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                txtId.setText(model.getValueAt(row, 1).toString());
                txtName.setText(model.getValueAt(row, 2).toString());
                txtMarks.setText(model.getValueAt(row, 3).toString());

            }

        });

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd) {

            try {

                int id = Integer.parseInt(txtId.getText());

                String name = txtName.getText();

                double marks = Double.parseDouble(txtMarks.getText());

                System.out.println("Marks = " + marks);

                Student student = new Student(id, name, marks);

                int serialNo = model.getRowCount() + 1;

                model.addRow(new Object[] {
                        serialNo,
                        student.getId(),
                        student.getName(),
                        student.getMarks(),
                        student.getGrade()
                });
                FileManager.saveStudents(model);

                JOptionPane.showMessageDialog(this,
                        "Student Added Successfully");

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Please Enter Valid Data");

            }

        }

        if (e.getSource() == btnUpdate) {

            int row = table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(this,
                        "Please Select a Student First");

                return;

            }

            try {

                int id = Integer.parseInt(txtId.getText());

                String name = txtName.getText();

                double marks = Double.parseDouble(txtMarks.getText());

                Student student = new Student(id, name, marks);

                model.setValueAt(student.getId(), row, 1);
                model.setValueAt(student.getName(), row, 2);
                model.setValueAt(student.getMarks(), row, 3);
                model.setValueAt(student.getGrade(), row, 4);

                FileManager.saveStudents(model);

                JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully");

                clearFields();

            }

            catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

        }
        if (e.getSource() == btnDelete) {

            int row = table.getSelectedRow();
            

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please Select a Student");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                model.removeRow(row);
                FileManager.saveStudents(model);
                JOptionPane.showMessageDialog(this, "Student Deleted Successfully");
                clearFields();
            }
        }
        if (e.getSource() == btnSearch) {

            String id = txtId.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Student ID");
                return;
            }

            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                if (model.getValueAt(i, 1).toString().equals(id)) {

                    table.setRowSelectionInterval(i, i);

                    txtId.setText(model.getValueAt(i, 1).toString());
                    txtName.setText(model.getValueAt(i, 2).toString());
                    txtMarks.setText(model.getValueAt(i, 3).toString());

                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Student Not Found");
            }
        }
        if (e.getSource() == btnClear) {

            clearFields();

        }

    }

    private void clearFields() {

        txtId.setText("");

        txtName.setText("");

        txtMarks.setText("");

        txtId.requestFocus();

    }
}