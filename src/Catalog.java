import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
public class Catalog {
    private List<LibraryItem> items = new ArrayList<>();
    private Random rnd = new Random();
    public void initTestData() {
        items.clear();
        items.add(new Book("George Orwell", "1984", "dystopia", 1225,
                "A dystopian story about the world,where submission to country matters in face of a Big Brother.", LocalDate.of(1869,1,1)));
        items.add(new Book("Ray Bredbury", "Fahrenheit 451", "Psychological novel", 671,
                "A future American society where books have been outlawed.", LocalDate.of(1953,1,1)));
        items.add(new Newspaper("The Times", LocalDate.of(2025,12,1), Arrays.asList("World leaders meet","Economy grows","Sports roundup")));
        items.add(new Newspaper("Daily News", LocalDate.of(2025,12,2), Arrays.asList("Local elections","Weather forecast","Technology advances")));
        List<Book> works = new ArrayList<>();
        works.add(new Book("Various", "Collected Poems", "Poetry", 200, "A selection of modern poems.", LocalDate.of(2020,5,1)));
        works.add(new Book("Anna Author", "Short Stories", "Fiction", 150, "Stories about daily life.", LocalDate.of(2021,6,1)));
        items.add(new Almanac("Modern Voices", "An anthology of contemporary authors.", works, LocalDate.of(2022,3,1)));
    }
    public void addItem(LibraryItem item) {
        items.add(item);
    }
    public void addRandomItem() {
        int t = rnd.nextInt(3);
        switch (t) {
            case 0:
                addItem(new Book("Random Author", "Random Book " + rnd.nextInt(1000), "Genre",
                        100 + rnd.nextInt(400), "Random annotation with words: sample test demo.", LocalDate.of(2000 + rnd.nextInt(26), 1 + rnd.nextInt(12), 1 + rnd.nextInt(28))));
                break;
            case 1:
                addItem(new Newspaper("Random News " + rnd.nextInt(1000), LocalDate.of(2000 + rnd.nextInt(26), 1 + rnd.nextInt(12), 1 + rnd.nextInt(28)),
                        Arrays.asList("Headline A","Headline B","Sample headline")));
                break;
            case 2:
                List<Book> works = new ArrayList<>();
                works.add(new Book("Author A", "Work A", "GenreA", 120, "annotation A", LocalDate.of(2010,1,1)));
                works.add(new Book("Author B", "Work B", "GenreB", 80, "annotation B", LocalDate.of(2011,1,1)));
                addItem(new Almanac("Random Almanac " + rnd.nextInt(1000), "Collection of works.", works, LocalDate.of(2015,1,1)));
                break;
        }
    }
    public boolean removeByTitle(String title) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).matchesTitle(title)) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }
    public void printAll() {
        if (items.isEmpty()) {
            System.out.println("Catalog is empty.");
            return;
        }
        for (LibraryItem it : items) {
            it.print();
            System.out.println("---------------------------");
        }
    }
    public List<LibraryItem> searchByTitle(String title) {
        return items.stream().filter(i -> i.matchesTitle(title)).collect(Collectors.toList());
    }
    public List<LibraryItem> searchByAuthor(String author) {
        return items.stream().filter(i -> i.matchesAuthor(author)).collect(Collectors.toList());
    }
    public List<Book> searchByAnnotationKeywords(List<String> keywords) {
        return items.stream()
                .filter(i -> i instanceof Book)
                .map(i -> (Book) i)
                .filter(b -> b.containsKeywords(keywords))
                .collect(Collectors.toList());
    }
    public List<LibraryItem> searchByPagesAndGenreOrAuthor(int maxPages, String genreOrAuthor) {
        return items.stream().filter(i -> i.isBookOrAlmanac())
                .filter(i -> i.getPages() <= maxPages)
                .filter(i -> {
                    if (i instanceof Book) return ((Book) i).getGenre().equalsIgnoreCase(genreOrAuthor) || ((Book) i).matchesAuthor(genreOrAuthor);
                    if (i instanceof Almanac) return ((Almanac) i).matchesAuthor(genreOrAuthor);
                    return false;
                }).collect(Collectors.toList());
    }
    public List<Newspaper> searchNewspapersByHeadline(String headlinePart) {
        return items.stream().filter(i -> i instanceof Newspaper)
                .map(i -> (Newspaper) i)
                .filter(n -> {
                    for (String h : n.getHeadlines()) {
                        if (h.equalsIgnoreCase(headlinePart) || h.toLowerCase().contains(headlinePart.toLowerCase())) return true;
                    }
                    return false;
                }).collect(Collectors.toList());
    }
}
