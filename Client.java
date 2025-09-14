public class Client {
    public static void main(String[] args) {
        LibraryDirector director = new LibraryDirector();
        LibraryBuilder builder = new ConcreteLibraryBuilder();
        Library library = director.construct(builder);
        System.out.println(library);
    }
}