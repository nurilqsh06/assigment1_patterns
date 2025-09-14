public class LibraryDirector {
    public Library construct(LibraryBuilder builder) {
        builder.setBook("Little Woman");
        builder.setAuthor("May Alcott");
        return builder.build();
    }
}