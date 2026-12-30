import javax.swing.*;
import java.awt.*;
import java.io.*;

public class StudentManagement extends JFrame {

    JTextField idField, nameField, deptField;
    JTextArea displayArea;

    String fileName = "students.txt";

    // Constructor
    StudentManagement() {

        setTitle("Student Management System");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        JLabel idLabel = new JLabel("Student ID:");
        JLabel nameLabel = new JLabel("Student Name:");
        JLabel deptLabel = new JLabel("Department:");

        idField = new JTextField();
        nameField = new JTextField();
        deptField = new JTextField();

        panel.add(idLabel);
        panel.add(idField);

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(deptLabel);
        panel.add(deptField);

        // Button Panel
        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 4, 10, 10));

        JButton addButton = new JButton("Add Student");
        JButton viewButton = new JButton("View Students");
        JButton deleteButton = new JButton("Delete Student");
        JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(panel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Display Area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Add to Frame
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addStudent());

        viewButton.addActionListener(e -> viewStudents());

        deleteButton.addActionListener(e -> deleteStudent());

        clearButton.addActionListener(e -> clearFields());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Add Student
    void addStudent() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String dept = deptField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || dept.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");

            return;
        }

        // Check Duplicate ID
        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3 && data[0].equals(id)) {

                    JOptionPane.showMessageDialog(this,
                            "Student ID already exists!");

                    return;
                }
            }

        } catch (FileNotFoundException e) {

            // File will be created automatically

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Error reading file!");

            return;
        }

        // Save Data
        try (FileWriter fw = new FileWriter(fileName, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(id + "," + name + "," + dept);
            bw.newLine();

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!");

            clearFields();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Error saving student!");
        }
    }

    // View Students
    void viewStudents() {

        displayArea.setText("");

        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    displayArea.append(
                            "ID: " + data[0] +
                                    "\nName: " + data[1] +
                                    "\nDepartment: " + data[2] +
                                    "\n-----------------------------\n"
                    );
                }
            }

        } catch (FileNotFoundException e) {

            displayArea.setText("No student records found.");

        } catch (IOException e) {

            displayArea.setText("Error reading file.");
        }
    }

    // Delete Student
    void deleteStudent() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Enter Student ID to delete!");

            return;
        }

        File inputFile = new File(fileName);
        File tempFile = new File("temp.txt");

        boolean found = false;

        try (BufferedReader br = new BufferedReader(
                new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(
                     new FileWriter(tempFile))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3 && data[0].equals(id)) {

                    found = true;

                } else {

                    bw.write(line);
                    bw.newLine();
                }
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Error deleting student!");

            return;
        }

        if (found) {

            if (inputFile.delete() && tempFile.renameTo(inputFile)) {

                JOptionPane.showMessageDialog(this,
                        "Student Deleted Successfully!");

                displayArea.setText("");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Could not update student file!");
            }

        } else {

            tempFile.delete();

            JOptionPane.showMessageDialog(this,
                    "Student ID Not Found!");
        }
    }

    // Clear Fields
    void clearFields() {

        idField.setText("");
        nameField.setText("");
        deptField.setText("");
    }

    // Main Method
    public static void main(String[] args) {

        new StudentManagement();

    }
}


