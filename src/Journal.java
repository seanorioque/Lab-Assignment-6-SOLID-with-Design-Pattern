public class Journal implements LibraryResource {
    private final String title;
    private boolean borrowed = false;

    public Journal(String title) {
        this.title = title;
    }
    @Override
    public String getTitle() { return title; }
    @Override
    public String getType()  { return "Journal"; }

    @Override
    public void borrow() {
        if (borrowed) System.out.println("[Journal] \"" + title + "\" is already borrowed.");
        else { borrowed = true; System.out.println("[Journal] \"" + title + "\" borrowed successfully."); }
    }

    @Override
    public void returnResource() {
        borrowed = false;
        System.out.println("[Journal] \"" + title + "\" returned. Thank you!");
    }
}
