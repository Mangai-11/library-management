import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n======  Library Management System ======");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Show All Books");
            System.out.println("4. Show All Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    library.addMember(new Member(memberId, name));
                    break;

                case 3:
                    library.showBooks();
                    break;

                case 4:
                    library.showMembers();
                    break;

                case 5:
                    System.out.print("Enter Book ID to borrow: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    library.borrowBook(bId, mId);
                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int rbId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int rmId = sc.nextInt();
                    library.returnBook(rbId, rmId);
                    break;

                case 7:
                    System.out.println("Exiting Library System. Goodbye!");
                    System.exit(0);

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}