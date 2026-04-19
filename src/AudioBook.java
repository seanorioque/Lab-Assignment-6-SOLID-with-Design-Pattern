public class AudioBook implements LibraryResource {
    private final String title;
    private boolean borrowed = false;

    public AudioBook(String title) {
        this.title = title;
    }

    @Override
    public String getTitle() { return title; }
    @Override
    public String getType()  { return "AudioBook"; }

    @Override
    public void borrow() {
        if (borrowed) System.out.println("[AudioBook] \"" + title + "\" is already borrowed.");
        else { borrowed = true; System.out.println("[AudioBook] \"" + title + "\" borrowed successfully."); }
    }

    @Override
    public void returnResource() {
        borrowed = false;
        System.out.println("[AudioBook] \"" + title + "\" returned. Thank you!");
    }
}
