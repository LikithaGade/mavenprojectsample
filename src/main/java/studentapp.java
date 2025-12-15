import java.util.Scanner;
import java.util.List;
public class studentapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentdao dao = new studentdao();
        int choice;

        do {
            System.out.println("\nList of Operations\n-----------------------");
            System.out.println("1. Insert");
            System.out.println("2. Update (marks)");
            System.out.println("3. Find by id");
            System.out.println("4. Find all");
            System.out.println("5. Delete");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch(choice) {
                case 1:
                    // --- Insert ---
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter student email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter student marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine(); // consume leftover newline

                    student e1 = new student(0, name, email, marks);
                    int res1 = dao.save(e1);
                    if(res1 == 1) {
                        System.out.println("Record Inserted Successfully");
                    } else {
                        System.out.println("Record not inserted");
                    }
                    break;

                case 2:
                    // --- Update ---
                    System.out.print("Enter student id: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new marks: ");
                    double nmarks = sc.nextDouble();
                    sc.nextLine().trim();

                    student e2 = new student(id, "", "", nmarks);
                    boolean res2 = dao.update(e2);
                    if(res2) {
                        System.out.println("Record Updated Successfully");
                    } else {
                        System.out.println("Record not updated");
                    }
                    break;

                case 3:
                    // --- Find by ID ---
                    System.out.print("Enter student id: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    student e = dao.findById(id);
                    if(e != null) {
                        System.out.println(e);
                    } else {
                        System.out.println("Record not found");
                    }
                    break;

                case 4:
                    // --- Find all ---
                    List<student> stuList = dao.findAll();
                    if(stuList.isEmpty()) {
                        System.out.println("No records found");
                    } else {
                        for(student stu : stuList) {
                            System.out.println(stu);
                        }
                    }
                    break;

                case 5:
                    // --- Delete ---
                    System.out.print("Enter student id: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    boolean res3 = dao.delete(id);
                    if(res3) {
                        System.out.println("Record Deleted Successfully");
                    } else {
                        System.out.println("Record not found");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while(true);
    }
}

        


