import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Scanner;

class Book{
    private int bookId;
    private String bookName;
    private String authorName;
    private String category;
    private int availableCopies;

    public Book(int bookId, String bookName, String authorName, String category, int availableCopies) {
        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be greater than 0.");
        }
        if (bookName == null || bookName.trim().isEmpty()) {
            throw new IllegalArgumentException("Book name cannot be empty.");
        }
        if (authorName == null || authorName.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be empty.");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        if (availableCopies < 0) {
            throw new IllegalArgumentException("Available copies cannot be negative.");
        }

        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.category = category;
        this.availableCopies = availableCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getCategory() {
        return category;
    }

    public int getavailableCopies() {
        return availableCopies;
    }

    public void setavailableCopies(int availableCopies) {
        if (availableCopies < 0) {
            throw new IllegalArgumentException("Available copies cannot be negative.");
        }
        this.availableCopies = availableCopies;
    }

    public void displayBookDetails() {
        System.out.printf("Book ID: %d | Name: %s | Author: %s | Category: %s | Available Copies: %d%n",
                bookId, bookName, authorName, category, availableCopies);
    }
}

class LibraryMember{

    private int memberId;
    private String memberName;
    private String contactNumber;

    public LibraryMember(int memberId, String memberName, String contactNumber){
        this.memberId = memberId;
        this.memberName = memberName;
        this.contactNumber = contactNumber;
    }

    public int getMemberId(){
        return memberId;
    }
    public String getMemberName(){
        return memberName;
    }
    public String getContactNumber(){
        return contactNumber;
    }

    public void displayMemberDetails(){
        System.out.printf("Member ID: %d | Name : %s | Contact : %s", memberId, memberName, contactNumber);
    }

}

class Student extends LibraryMember{

    private String department;
    private int year;

    public Student(int memberId, String memberName, String contactNumber,String department, int year){
        super(memberId, memberName, contactNumber);
        this.department = department;
        this.year = year;
    }

    @Override 
    public void displayMemberDetails(){
        super.displayMemberDetails();
        System.out.printf(" | Role : Student | Dept : %s | Year : %d%n",department,year);
    }
}

class Faculty extends LibraryMember{

    private String department;
    private String designation;

    public Faculty(int memberId, String memberName,String contactNumber, String department, String designation){
        super(memberId, memberName, contactNumber);
        this.department = department;
        this.designation = designation;
    }

    @Override 
    public void displayMemberDetails(){
        super.displayMemberDetails();
        System.out.printf("Role: Faculty | Dept: %s | Desgination: %s%n",department,designation);
    }
}

class IssueRecord{

    private int recordId;
    private  int memberId;
    private int bookId;
    private String bookName;
    private boolean isActive;

    public IssueRecord(int recordId, int memberId, int bookId, String bookName, boolean isActive){
        this.recordId = recordId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.isActive = isActive;
    }

    public IssueRecord(int recordId, int memberId, int bookId, String bookName){
        this(recordId, memberId, bookId, bookName, true);
    }

    public int getRecordId(){
        return recordId;
    }
    public int getMemberId(){
        return memberId;
    }
    public int getBookId(){
        return bookId;
    }
    public String getBookName(){
        return bookName;
    }
    public boolean isActive(){
        return isActive;
    }
    
    public void setActive(boolean active){
        isActive = active;
    }

    public void displayRecord(){
        String status = isActive ? "ISSUED (Active)" : "RETURNED";
        System.out.printf("RecordId : %d | Member Id : %d | Book Id : %d | Book Name : %s | Status : %s%n",
                recordId, memberId, bookId, bookName, status);
    }
}

abstract class LibraryOperations{

    abstract void addBook(Book book);
    abstract void displayBooks();
    abstract void issueBook(int bookId, int MemberId);
    abstract void returnBook(int bookId, int memberId);
}
class Library extends LibraryOperations{

    private final ArrayList<Book> bookList = new ArrayList<>();
    private final ArrayList<LibraryMember> memberList = new ArrayList<>();
    private final HashMap<Integer, Book> bookMap = new HashMap<>();
    private final LinkedHashMap<Integer, IssueRecord> issueRecords = new LinkedHashMap<>();
    private final HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextRecordId = 1;

   
    @Override
    public void addBook(Book book) {
        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Error: Book ID " + book.getBookId() + " already exists.");
            return;
        }
        bookList.add(book);
        bookMap.put(book.getBookId(), book);
        System.out.println("Book Added Successfully!");
    }

  
    @Override
    public void displayBooks() {
        if (bookList.isEmpty()) {
            System.out.println("No books registered in the library.");
            return;
        }
        System.out.println("\n--- All Books (Total Titles: " + bookList.size() + ") ---");
        for (Book b : bookList) {
            b.displayBookDetails();
        }
        System.out.println("--- Unavailable Books (0 Copies) ---");
        boolean anyUnavailable = false;
        for (Book b : bookList) {
            if (b.getavailableCopies() == 0) {
                b.displayBookDetails();
                anyUnavailable = true;
            }
        }
        if (!anyUnavailable) System.out.println("None.");
    }

   
    public void registerStudent(String name, String contact, String dept, int year) {
        int id = nextMemberId++;
        memberList.add(new Student(id, name, contact, dept, year));
        System.out.println("Student Registered! Assigned Member ID: " + id);
    }

    public void registerFaculty(String name, String contact, String dept, String designation) {
        int id = nextMemberId++;
        memberList.add(new Faculty(id, name, contact, dept, designation));
        System.out.println("Faculty Registered! Assigned Member ID: " + id);
    }

    public void displayAllMembers() {
        if (memberList.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        for (LibraryMember m : memberList) {
            m.displayMemberDetails(); 
        }
    }

    public LibraryMember findMemberById(int memberId) {
        for (LibraryMember m : memberList) {
            if (m.getMemberId() == memberId) return m;
        }
        return null;
    }

    public void searchMember(int memberId) {
        LibraryMember m = findMemberById(memberId);
        if (m != null) m.displayMemberDetails();
        else System.out.println("Member ID " + memberId + " not found.");
    }

    public void searchBook(int bookId) {
        Book b = bookMap.get(bookId);
        if (b != null) b.displayBookDetails();
        else System.out.println("Book ID " + bookId + " not found.");
    }

   
    @Override
    public void issueBook(int bookId, int memberId) {
        LibraryMember member = findMemberById(memberId);
        if (member == null) {
            System.out.println("Error: Member ID " + memberId + " does not exist.");
            return;
        }
        Book book = bookMap.get(bookId);
        if (book == null) {
            System.out.println("Error: Book ID " + bookId + " does not exist.");
            return;
        }
        if (book.getavailableCopies() <= 0) {
            System.out.println("Error: No copies available for '" + book.getBookName() + "'.");
            return;
        }

        book.setavailableCopies(book.getavailableCopies() - 1);
        IssueRecord record = new IssueRecord(nextRecordId++, memberId, bookId, book.getBookName());
        issueRecords.put(record.getRecordId(), record);
        issuedBookIds.add(bookId);

        System.out.println("\nBook Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getavailableCopies());
    }

  
    @Override
    public void returnBook(int bookId, int memberId) {
        IssueRecord targetRecord = null;
        for (IssueRecord r : issueRecords.values()) {
            if (r.getMemberId() == memberId && r.getBookId() == bookId && r.isActive()) {
                targetRecord = r;
                break;
            }
        }
        if (targetRecord == null) {
            System.out.println("Error: No active issue record found for Member ID " + memberId + " and Book ID " + bookId);
            return;
        }

        targetRecord.setActive(false);
        Book book = bookMap.get(bookId);
        if (book == null) {
            targetRecord.setActive(true);
            System.out.println("Error: Book ID " + bookId + " does not exist.");
            return;
        }
        book.setavailableCopies(book.getavailableCopies() + 1);

       
        boolean stillIssued = false;
        for (IssueRecord r : issueRecords.values()) {
            if (r.getBookId() == bookId && r.isActive()) {
                stillIssued = true;
                break;
            }
        }
        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully! Updated Available Copies: " + book.getavailableCopies());
    }

    
    public void displayIssuedBooks(boolean activeOnly) {
        if (issueRecords.isEmpty()) {
            System.out.println("No issue records found.");
            return;
        }
        boolean found = false;
        for (IssueRecord r : issueRecords.values()) {
            if (!activeOnly || r.isActive()) {
                r.displayRecord();
                found = true;
            }
        }
        if (!found) System.out.println("No active issue records.");
    }

   
    public void generateReport() {
        int activeIssues = 0;
        for (IssueRecord r : issueRecords.values()) {
            if (r.isActive()) activeIssues++;
        }
        int totalAvailableCopies = 0;
        for (Book b : bookList) {
            totalAvailableCopies += b.getavailableCopies();
        }

        System.out.println("\n=== LIBRARY REPORT ===");
        System.out.println("Total Registered Books: " + bookList.size());
        System.out.println("Total Registered Members: " + memberList.size());
        System.out.println("Total Active Issue Records: " + activeIssues);
        System.out.println("Unique Book IDs Currently Issued: " + issuedBookIds.size());
        System.out.println("Total Available Book Copies: " + totalAvailableCopies);
        System.out.println("Unavailable Books (0 Copies):");
        for (Book b : bookList) {
            if (b.getavailableCopies() == 0) {
                System.out.println(" - " + b.getBookName() + " (ID: " + b.getBookId() + ")");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n========================================");
            System.out.println("          LIBRARY MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");
            System.out.print("\nEnter Your Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 12.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter Available Copies: ");
                    int copies = Integer.parseInt(sc.nextLine().trim());
                    try {
                        library.addBook(new Book(bookId, bookName, author, category, copies));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    library.searchBook(Integer.parseInt(sc.nextLine().trim()));
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    String sName = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String sContact = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String sDept = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int year = Integer.parseInt(sc.nextLine().trim());
                    library.registerStudent(sName, sContact, sDept, year);
                    break;

                case 5:
                    System.out.print("Enter Faculty Name: ");
                    String fName = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String fContact = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String fDept = sc.nextLine();
                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();
                    library.registerFaculty(fName, fContact, fDept, designation);
                    break;

                case 6:
                    library.displayAllMembers();
                    break;

                case 7:
                    System.out.print("Enter Member ID to search: ");
                    library.searchMember(Integer.parseInt(sc.nextLine().trim()));
                    break;

                case 8:
                    System.out.print("Enter Member ID: ");
                    int issueMemberId = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter Book ID: ");
                    int issueBookId = Integer.parseInt(sc.nextLine().trim());
                    library.issueBook(issueBookId, issueMemberId);
                    break;

                case 9:
                    System.out.print("Enter Member ID: ");
                    int returnMemberId = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter Book ID: ");
                    int returnBookId = Integer.parseInt(sc.nextLine().trim());
                    library.returnBook(returnBookId, returnMemberId);
                    break;

                case 10:
                    System.out.print("Show active issues only? (y/n): ");
                    boolean activeOnly = sc.nextLine().trim().equalsIgnoreCase("y");
                    library.displayIssuedBooks(activeOnly);
                    break;

                case 11:
                    library.generateReport();
                    break;

                case 12:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Select between 1 and 12.");
            }
        }
    }

}