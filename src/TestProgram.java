public class TestProgram {
    public static void main(String[] args) {

        Student anna = new Student("Anna");

    
        LibraryResource book      = LibraryResourceFactory.create("book",      "Clean Code");
        LibraryResource journal   = LibraryResourceFactory.create("journal",   "IEEE Transactions");
        LibraryResource audioBook = LibraryResourceFactory.create("audiobook", "Atomic Habits");

        System.out.println("=== Borrow Resources ===");
        anna.borrow(book);
        anna.borrow(journal);
        anna.borrow(audioBook);

        System.out.println("\n=== Duplicate Borrow ===");
        anna.borrow(book); 

        System.out.println("\n=== Return Resources ===");
        anna.returnResource(book);
        anna.returnResource(journal);

        System.out.println("\n=== Borrow Again After Return ===");
        anna.borrow(book);
    }
}
