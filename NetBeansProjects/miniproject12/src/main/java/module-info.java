import java.util.*;

class FreelancerSystem {

    static Scanner sc = new Scanner(System.in);

    static class Project {
        String clientName;
        String projectName;
        double amount;
        double paidAmount;

        Project(String c, String p, double amt) {
            clientName = c;
            projectName = p;
            amount = amt;
            paidAmount = 0;
        }

        void makePayment(double pay) {
            paidAmount += pay;
        }

        void display() {
            System.out.println("Client: " + clientName);
            System.out.println("Project: " + projectName);
            System.out.println("Total Amount: " + amount);
            System.out.println("Paid: " + paidAmount);
            System.out.println("Pending: " + (amount - paidAmount));
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {
        ArrayList<Project> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Add Project");
            System.out.println("2. Make Payment");
            System.out.println("3. View Projects");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Client Name: ");
                    String c = sc.nextLine();
                    System.out.print("Enter Project Name: ");
                    String p = sc.nextLine();
                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    list.add(new Project(c, p, amt));
                    break;

                case 2:
                    System.out.print("Enter Project Index: ");
                    int i = sc.nextInt();
                    System.out.print("Enter Payment: ");
                    double pay = sc.nextDouble();

                    list.get(i).makePayment(pay);
                    break;

                case 3:
                    for (Project pr : list) {
                        pr.display();
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);
    }
}