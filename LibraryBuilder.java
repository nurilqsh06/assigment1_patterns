public interface LibraryBuilder {
    void setBook(String book);
    void setAuthor(String author);
    Library build();
}