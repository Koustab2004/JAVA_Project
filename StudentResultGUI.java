import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class StudentResultGUI extends JFrame {
    private ResultManager manager;
    private JTextField rollField, nameField, m1Field, m2Field, m3Field;
    private JTextArea textArea;

    public StudentResultGUI(ResultManager manager) {
        this.manager = manager;

        setTitle("Student Result Management (Oracle DB)");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(6, 2));

        inputPanel.add(new JLabel("Roll:"));
        rollField = new JTextField();
        inputPanel.add(rollField);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks 1:"));
        m1Field = new JTextField();
        inputPanel.add(m1Field);

        inputPanel.add(new JLabel("Marks 2:"));
        m2Field = new JTextField();
        inputPanel.add(m2Field);

        inputPanel.add(new JLabel("Marks 3:"));
        m3Field = new JTextField();
        inputPanel.add(m3Field);

        JButton addButton = new JButton("Add Student");
        JButton viewButton = new JButton("View Students");

        inputPanel.add(addButton);
        inputPanel.add(viewButton);

        add(inputPanel, BorderLayout.NORTH);

        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Add Student
        addButton.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                int m1 = Integer.parseInt(m1Field.getText());
                int m2 = Integer.parseInt(m2Field.getText());
                int m3 = Integer.parseInt(m3Field.getText());

                Student s = new Student(roll, name, m1, m2, m3);
                manager.addStudent(s);

                JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error saving student: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers for Roll and Marks.");
            }
        });

        // View Students
        viewButton.addActionListener(e -> {
            try {
                List<Student> students = manager.getAllStudents();
                StringBuilder sb = new StringBuilder();
                for (Student s : students) {
                    sb.append(s.toString()).append("\n");
                }
                textArea.setText(sb.toString());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error fetching students: " + ex.getMessage());
            }
        });
    }
}
