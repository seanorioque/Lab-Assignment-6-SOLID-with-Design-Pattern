public class Student {
    private final String name;

    public Student(String name) {
        this.name = name;
    }

    public void borrow(LibraryResource resource) {
        System.out.print(name + " is borrowing -> ");
        resource.borrow();
    }

    public void returnResource(LibraryResource resource) {
        System.out.print(name + " is returning -> ");
        resource.returnResource();
    }
}
