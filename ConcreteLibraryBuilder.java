public class ConcreteLibraryBuilder implements LibraryBuilder {
    private Library library = new Library();

    @Override
    public void setBook(String book) {
        library.setBook(book);
    }

    @Override
    public void setAuthor(String author) {
        library.setAuthor(author);
    }

    @Override
    public Library build() {
        return library;
    }
}
