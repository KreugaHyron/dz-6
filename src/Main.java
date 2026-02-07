public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        System.out.println("== Initialize test data ==");
        catalog.initTestData();
        catalog.printAll();
        System.out.println("== Add a specific Book ==");
        catalog.addItem(new Book("John Smith", "The Example", "Fiction", 320,
                "An example book containing sample text about testing and demos.", java.time.LocalDate.of(2024, 1, 1)));
        catalog.printAll();
        System.out.println("== Add a random item ==");
        catalog.addRandomItem();
        catalog.printAll();
        System.out.println("== Search by title '1984' ==");
        catalog.searchByTitle("War and Peace").forEach(LibraryItem::print);
        System.out.println("== Search by author 'Orwell' ==");
        catalog.searchByAuthor("Dostoevsky").forEach(LibraryItem::print);
        System.out.println("== Search books by annotation keywords: [\"sample\", \"test\"] ==");
        java.util.List<String> keys = java.util.Arrays.asList("sample", "test");
        catalog.searchByAnnotationKeywords(keys).forEach(LibraryItem::print);
        System.out.println("== Search books/almanacs with <= 500 pages and genre or author 'Fiction' ==");
        catalog.searchByPagesAndGenreOrAuthor(500, "Fiction").forEach(LibraryItem::print);
        System.out.println("== Search newspapers containing headline 'Economy' ==");
        catalog.searchNewspapersByHeadline("Economy").forEach(LibraryItem::print);
        System.out.println("== Remove item by title 'Random Book 0' (example) ==");
        boolean removed = catalog.removeByTitle("Random Book 0");
        System.out.println("Removed: " + removed);
        catalog.printAll();
    }
}
