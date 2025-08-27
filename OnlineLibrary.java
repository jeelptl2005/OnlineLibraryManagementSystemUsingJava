import java.util.Scanner;

class Library {
    String[] book;
    int no_of_books = 0;
    String[] issuedBooks;
    int issuedCount = 0;

    Library() {
        this.book = new String[100];
        this.issuedBooks = new String[100];
    }

    void addBook(String books) {
        this.book[no_of_books] = books;
        no_of_books++;
    }

    void showBooks() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("\nAVAILABLE BOOKS ARE: ");
        for (int i = 0; i < this.book.length; i++) {
            if (book[i] == null) break;
            System.out.println(i + 1 + ". " + book[i]);
        }
        System.out.println();
        System.out.println("\n" + "-".repeat(40));
    }

    void issueBook(String bname) {
        int index = -1;
        for (int i = 0; i < no_of_books; i++) {
            if (book[i] != null && book[i].equals(bname)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("❌ Book not available.");
        } else {
            issuedBooks[issuedCount++] = bname;
            for (int i = index; i < no_of_books - 1; i++) {
                book[i] = book[i + 1];
            }
            book[--no_of_books] = null;
            System.out.println("✅ Book issued successfully.");
        }
    }

    void returnBook(String bname) {
        int index = -1;
        for (int i = 0; i < issuedCount; i++) {
            if (issuedBooks[i] != null && issuedBooks[i].equals(bname)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("❌ This book was not issued.");
        } else {
            addBook(bname);
            for (int i = index; i < issuedCount - 1; i++) {
                issuedBooks[i] = issuedBooks[i + 1];
            }
            issuedBooks[--issuedCount] = null;
            System.out.println("✅ Book returned successfully.");
        }
    }
}

public class OnlineLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library l = new Library();
        l.addBook("DSA in Java");
        l.addBook("DSA in C");
        l.addBook("DSA in C++");

        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("      PARUL UNIVERSITY ONLINE LIBRARY SYSTEM");
            System.out.println("=".repeat(50));
            System.out.println("1. Faculty Login\n2. Student Portal\n3. Exit");
            System.out.print("\nChoose the option: ");
            int op1 = sc.nextInt();
            sc.nextLine();

            String[] usernames = new String[10];
            String[] passwords = new String[10];
            int userCount = 0;
            boolean isLogin = false;

            if (op1 == 1) {
                while (true) {
                    System.out.println("\n- - - - Login System - - - -");
                    System.out.println("1. REGISTER\n2. LOGIN\n3. BACK");
                    System.out.print("\nChoose option: ");
                    int op = sc.nextInt();
                    sc.nextLine();

                    if (op == 3) break;

                    if (op == 1) {
                        System.out.print("Create username: ");
                        String username = sc.nextLine();
                        System.out.print("Create password: ");
                        String password = sc.nextLine();

                        boolean exist = false;
                        for (int i = 0; i < userCount; i++) {
                            if (usernames[i].equals(username)) {
                                exist = true;
                                break;
                            }
                        }
                        if (exist) {
                            System.out.println("⚠ Username already exist...Try new username");
                        } else {
                            System.out.println("\nRegistered successfully. You can login now");
                            usernames[userCount] = username;
                            passwords[userCount] = password;
                            userCount++;
                        }
                    }
                    if (op == 2) {
                        System.out.print("Enter username: ");
                        String user = sc.nextLine();
                        int index = -1;
                        for (int i = 0; i < userCount; i++) {
                            if (usernames[i].equals(user)) {
                                index = i;
                                break;
                            }
                        }
                        if (index == -1) {
                            System.out.println("❌ Username not found! Register first.");
                        } else {
                            while (true) {
                                System.out.print("Enter password: ");
                                String pass = sc.nextLine();
                                if (passwords[index].equals(pass)) {
                                    isLogin = true;
                                    System.out.println("\nLogin Successfully");
                                    break;
                                } else {
                                    System.out.println("❌ Incorrect Password! Try again.");
                                }
                            }
                        }
                        System.out.println("\n" + "=".repeat(50));
                        if (isLogin) {
                            while (true) {
                                System.out.println("\n1. ADD BOOKS\n2. DISPLAY ALL BOOKS\n3. BACK\n");
                                System.out.print("\nChoose option: ");
                                int op2 = sc.nextInt();
                                sc.nextLine();
                                if (op2 == 3) break;
                                if (op2 == 1) {
                                    System.out.print("Enter the book name: ");
                                    String b_name = sc.nextLine();
                                    l.addBook(b_name);
                                }
                                if (op2 == 2) {
                                    l.showBooks();
                                }
                            }
                        }
                    }
                }
            }

            if (op1 == 2) {
                while (true) {
                    System.out.println("\n1. Issue Book\n2. Return Book\n3. Show All Available Books\n4. Back");
                    System.out.print("\nChoose one option: ");
                    int op = sc.nextInt();
                    sc.nextLine();

                    if (op == 4) break;
                    if (op == 1) {
                        System.out.print("Enter the book name: ");
                        String bname = sc.nextLine();
                        l.issueBook(bname);
                    }
                    if (op == 2) {
                        System.out.print("Enter the book name: ");
                        String bname = sc.nextLine();
                        l.returnBook(bname);
                    }
                    if (op == 3) {
                        l.showBooks();
                    }
                }
            }

            if (op1 == 3) {
                System.out.println("Exiting... Thank you for using Online Library.");
                break;
            }
        }
    }
}
