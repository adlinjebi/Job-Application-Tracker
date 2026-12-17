
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> companies = new ArrayList<>();
        ArrayList<String> roles = new ArrayList<>();
        ArrayList<String> statuses = new ArrayList<>();

        System.out.println("How many applications do you want to add?");
        int count = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < count; i++){

            System.out.println("Enter Company Name:");
            String company = sc.nextLine();
            companies.add(company);

            System.out.println("Enter Job Role:");
            String role = sc.nextLine();
            roles.add(role);
            System.out.println("Enter Application Status:");
            String status = sc.nextLine();
            while (!status.equals("Applied") &&
        !status.equals("Interview") &&
    !status.equals("Rejected")){
        System.out.println("invalid status!Enter Applied,Interview or Rejected:");
        status = sc.nextLine();
    }
            statuses.add(status);
        }

        System.out.println("---- Job Applications ----");

        for (int i = 0; i < companies.size(); i++) {
            System.out.println("Company: " + companies.get(i));
            System.out.println("Role: " + roles.get(i));
            System.out.println("Status:" + statuses.get(i));
            System.out.println("----------------");
        }

        System.out.println("Enter company name to search:");
        String searchCompany = sc.nextLine();
        boolean found = false;

for (int i = 0; i < companies.size(); i++) {

    if (companies.get(i).equalsIgnoreCase(searchCompany)) {

        System.out.println("Company Found!");
        System.out.println("Company: " + companies.get(i));
        System.out.println("Role: " + roles.get(i));
        System.out.println("Status: " + statuses.get(i));

        found = true;
    }
}

if (!found) {
    System.out.println("Company Not Found!");
}
    System.out.println("Enter company name to update:");
    String updateCompany = sc.nextLine();
    boolean updateFound = false;

for (int i = 0; i < companies.size(); i++) {

    if (companies.get(i).equalsIgnoreCase(updateCompany)) {

        System.out.println("Enter New Status:");
        String newStatus = sc.nextLine();

        statuses.set(i, newStatus);

        updateFound = true;

        System.out.println("Status Updated Successfully!");
    }
}

if (!updateFound) {
    System.out.println("Company Not Found!");
}
System.out.println("Enter company name to delete:");
String deleteCompany = sc.nextLine();

boolean deleteFound = false;

for (int i = 0; i < companies.size(); i++) {

    if (companies.get(i).equalsIgnoreCase(deleteCompany)) {

        companies.remove(i);
        roles.remove(i);
        statuses.remove(i);

        deleteFound = true;

        System.out.println("Application Deleted Successfully!");
        break;
    }
}

if (!deleteFound) {
    System.out.println("Company Not Found!");
}
    sc.close();
}
    }