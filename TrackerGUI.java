import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;


public class TrackerGUI {
    public static void main(String[] args) {
        ArrayList<String> companies = new ArrayList<>();
ArrayList<String> roles = new ArrayList<>();
ArrayList<String> statuses = new ArrayList<>();
loadData(companies, roles, statuses);

        JFrame frame = new JFrame("Job Application Tracker");
        JLabel heading = new JLabel("Job Application Tracker", SwingConstants.CENTER);
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 28));
        heading.setForeground(new java.awt.Color(25, 55, 100));
        JTextField companyField = new
        JTextField(20);
        JTextField roleField = new 
        JTextField(20);
        companyField.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
        roleField.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
        JLabel companyLabel = new JLabel("Company Name:");
        JLabel roleLabel = new JLabel("Job Role:");
        JLabel statusLabel = new JLabel("Application Status:");
        companyLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
roleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
statusLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));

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
JButton summaryButton = new 
JButton("Application Summary");
addButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
viewButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
searchButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
updateButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
deleteButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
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
            int choice = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this application?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
);

if (choice != JOptionPane.YES_OPTION) {
    return;
}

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
    for (int i = 0; i < companies.size(); i++) {
    if (companies.get(i).equalsIgnoreCase(company.trim())) {
        JOptionPane.showMessageDialog(frame,
                "This Company Already Exists!");
        return;
    }
}
    companies.add(company);
    roles.add(role);
    statuses.add(status);
    saveData(companies, roles, statuses);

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
        panel.add(summaryButton);
        frame.add(panel,java.awt.BorderLayout.CENTER); 
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(heading,java.awt.BorderLayout.NORTH);
        frame.setSize(600, 500);
        frame.getContentPane().setBackground(java.awt.Color.WHITE);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        summaryButton.addActionListener(e -> {

    int applied = 0;
    int interview = 0;
    int rejected = 0;
    int selected = 0;

    for (int i = 0; i < statuses.size(); i++) {

        if (statuses.get(i).equalsIgnoreCase("Applied")) {
            applied++;
        } else if (statuses.get(i).equalsIgnoreCase("Interview")) {
            interview++;
        } else if (statuses.get(i).equalsIgnoreCase("Rejected")) {
            rejected++;
        } else if (statuses.get(i).equalsIgnoreCase("Selected")) {
            selected++;
        }
    }

    JOptionPane.showMessageDialog(frame,
        "Total Applications: " + companies.size() +
        "\nApplied: " + applied +
        "\nInterview: " + interview +
        "\nRejected: " + rejected +
        "\nSelected: " + selected);
});
        frame.setVisible(true);
    }
    public static void saveData(
        ArrayList<String> companies,
        ArrayList<String> roles,
        ArrayList<String> statuses) {

    try {
        FileWriter writer = new FileWriter("applications.txt");

        for (int i = 0; i < companies.size(); i++) {
            writer.write(companies.get(i) + "," +
                    roles.get(i) + "," +
                    statuses.get(i) + "\n");
        }

        writer.close();

        System.out.println("Data Saved Successfully!");

    } catch (IOException e) {
        System.out.println("Error saving data!");
    }
}
public static void loadData(
        ArrayList<String> companies,
        ArrayList<String> roles,
        ArrayList<String> statuses) {

    try {
        BufferedReader reader = new BufferedReader(
                new FileReader("applications.txt"));

        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",", 3);

            if (data.length == 3) {
                companies.add(data[0]);
                roles.add(data[1]);
                statuses.add(data[2]);
            }
        }

        reader.close();

        System.out.println("Data Loaded Successfully!");

    } catch (IOException e) {
        System.out.println("No Previous Data Found!");
    }
}
}