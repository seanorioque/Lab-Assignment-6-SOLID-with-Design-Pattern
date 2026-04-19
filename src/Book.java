public class Book implements LibraryResource {
    private final String title;
    private boolean borrowed = false;

    public Book(String title) {
        this.title = title;
    }


    @Override
    public String getTitle() { return title; }
    @Override
    public String getType()  { return "Book"; }

    @Override
    public void borrow() {
        if (borrowed) System.out.println("[Book] \"" + title + "\" is already borrowed.");
        else { borrowed = true; System.out.println("[Book] \"" + title + "\" borrowed successfully."); }
    }

    @Override
    public void returnResource() {
        borrowed = false;
        System.out.println("[Book] \"" + title + "\" returned. Thank you!");
    }
}
