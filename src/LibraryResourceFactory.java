public class LibraryResourceFactory {

    public static LibraryResource create(String type, String title) {
        switch (type.toLowerCase()) {
            case "book" -> {
                return new Book(title);
            }
            case "journal" -> {
                return new Journal(title);
            }
            case "audiobook" -> {
                return new AudioBook(title);
            }
            default -> throw new IllegalArgumentException("Unknown resource type: " + type);
        }
    }
}
