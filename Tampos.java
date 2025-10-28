
package tampos;
    import java.util.*;
public class Tampos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[][] users = new String[100][2]; 
        int userCount = 0;
        int choice;

        while (true) {
            System.out.println(" ====LOGIN SYSTEM==== ");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.println("[3] Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine(); 

            switch (choice) {
                case 1:
                    
                    System.out.print("Enter username: ");
                    String username = input.nextLine();
                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    boolean loginSuccess = false;
                    for (int i = 0; i < userCount; i++) {
                        if (users[i][0].equals(username) && users[i][1].equals(password)) {
                            System.out.println("Hello, " + username + "!");
                            loginSuccess = true;
                            break;
                        }
                    }

                    if (!loginSuccess) {
                        System.out.println("Invalid username or password!");
                    }
                    System.out.println();
                    break;

                case 2:
                    
                    System.out.print("Enter new username: ");
                    String newUser = input.nextLine();

                    boolean exists = false;
                    for (int i = 0; i < userCount; i++) {
                        if (users[i][0].equals(newUser)) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Username already exists!\n");
                    } else {
                        System.out.print("Enter password: ");
                        String newPass = input.nextLine();
                        System.out.print("Confirm password: ");
                        String confirm = input.nextLine();

                        if (!newPass.equals(confirm)) {
                            System.out.println("Passwords do not match!\n");
                        } else {
                            users[userCount][0] = newUser;
                            users[userCount][1] = newPass;
                            userCount++;
                            System.out.println("Registration successful!\n");
                        }
                    }
                    break;

                case 3:
                    
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.\n");
                    break;
            }
        }
    }
}
