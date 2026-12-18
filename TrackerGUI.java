import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.util.ArrayList;


public class TrackerGUI {
    public static void main(String[] args) {
        ArrayList<String> companies = new ArrayList<>();
ArrayList<String> roles = new ArrayList<>();
ArrayList<String> statuses = new ArrayList<>();

        JFrame frame = new JFrame("Job Application Tracker");
        JLabel heading = new JLabel("Job Application Tracker", SwingConstants.CENTER);
        heading.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
heading.setForeground(java.awt.Color.BLUE);
        JTextField companyField = new
        JTextField(20);
        JLabel companyLabel = new JLabel("Company Name:");
        JLabel roleLabel = new JLabel("Job Role:");
        JTextField roleField = new 
        JTextField(20);
        JLabel statusLabel = new JLabel("Application Status:");

String[] statusOptions = {"Applied", "Interview", "Rejected", "Selected"};
JComboBox<String> statusBox = new JComboBox<>(statusOptions);
JButton addButton = new JButton("Add Application");
JButton viewButton = new JButton("view Application");
JButton searchButton = new 
JButton("Search Application");
JButton updateButton = new 
JButton("Update status");
JButton deleteButton = new 
JButton("Delete Application");
addButton.setBackground(java.awt.Color.GREEN);
viewButton.setBackground(java.awt.Color.CYAN);
searchButton.setBackground(java.awt.Color.YELLOW);
updateButton.setBackground(java.awt.Color.ORANGE);
deleteButton.setBackground(java.awt.Color.PINK);
deleteButton.addActionListener(e -> {
    String searchCompany = JOptionPane.showInputDialog(
        frame, "Enter Company Name to Delete:");

    if (searchCompany == null || searchCompany.trim().isEmpty()) {
        return;
    }

    boolean found = false;

    for (int i = 0; i < companies.size(); i++) {
        if (companies.get(i).equalsIgnoreCase(searchCompany.trim())) {

            companies.remove(i);
            roles.remove(i);
            statuses.remove(i);

            JOptionPane.showMessageDialog(frame,
                "Application Deleted Successfully!");

            found = true;
            break;
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(frame, "Application Not Found!");
    }
});
updateButton.addActionListener(e -> {
    String searchCompany = JOptionPane.showInputDialog(
        frame, "Enter Company Name:");

    if (searchCompany == null || searchCompany.trim().isEmpty()) {
        return;
    }

    boolean found = false;

    for (int i = 0; i < companies.size(); i++) {
        if (companies.get(i).equalsIgnoreCase(searchCompany.trim())) {

            String[] options = {"Applied", "Interview", "Rejected", "Selected"};

            String newStatus = (String) JOptionPane.showInputDialog(
                frame,
                "Select New Status:",
                "Update Status",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                statuses.get(i));

            if (newStatus != null) {
                statuses.set(i, newStatus);
                JOptionPane.showMessageDialog(frame, "Status Updated Successfully!");
            }

            found = true;
            break;
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(frame, "Application Not Found!");
    }
});
searchButton.addActionListener(e -> {
    String searchCompany = JOptionPane.showInputDialog(
        frame, "Enter Company Name to Search:");

    if (searchCompany == null || searchCompany.trim().isEmpty()) {
        return;
    }

    boolean found = false;

    for (int i = 0; i < companies.size(); i++) {
        if (companies.get(i).equalsIgnoreCase(searchCompany.trim())) {
            JOptionPane.showMessageDialog(frame,
                "Company: " + companies.get(i) +
                "\nRole: " + roles.get(i) +
                "\nStatus: " + statuses.get(i));
            found = true;
            break;
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(frame, "Application Not Found!");
    }
});
viewButton.addActionListener(e -> {
    StringBuilder details = new StringBuilder();

    for (int i = 0; i < companies.size(); i++) {
        details.append("Company: ").append(companies.get(i)).append("\n");
        details.append("Role: ").append(roles.get(i)).append("\n");
        details.append("Status: ").append(statuses.get(i)).append("\n\n");
    }

    if (companies.isEmpty()) {
        JOptionPane.showMessageDialog(frame, "No Applications Found!");
    } else {
        JOptionPane.showMessageDialog(frame, details.toString());
    }
});
addButton.addActionListener(e -> {
    if (companyField.getText().trim().isEmpty()
        || roleField.getText().trim().isEmpty()) {
    JOptionPane.showMessageDialog(frame, "Please fill all details");
    return;
}
    String company = companyField.getText();
    String role = roleField.getText();
    String status = (String) statusBox.getSelectedItem();
    companies.add(company);
    roles.add(role);
    statuses.add(status);

    JOptionPane.showMessageDialog(frame, "Application Added Successfully!\n" + "Total Application:" + companies.size());
});
        JPanel panel = new JPanel(new java.awt.GridLayout(4,2,10,10));
        panel.setBackground(java.awt.Color.LIGHT_GRAY);
        panel.add(companyLabel);
        panel.add(companyField);
        panel.add(roleLabel);
        panel.add(roleField);
        panel.add(statusLabel);
        panel.add(statusBox);
        panel.add(addButton);
        panel.add(viewButton);
        panel.add(searchButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        frame.add(panel,java.awt.BorderLayout.CENTER); 
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(heading,java.awt.BorderLayout.NORTH);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}