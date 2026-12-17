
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
