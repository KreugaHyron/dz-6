import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Almanac implements LibraryItem {
    private String title;
    private String annotation;
    private List<Book> works;
    private LocalDate pubDate;
    public Almanac(String title, String annotation, List<Book> works, LocalDate pubDate) {
        this.title = title;
        this.annotation = annotation;
        this.works = works == null ? new ArrayList<>() : works;
        this.pubDate = pubDate;
    }
    @Override
    public String getTitle() { return title; }
    public String getAnnotation() { return annotation; }
    public List<Book> getWorks() { return works; }
    public LocalDate getPubDate() { return pubDate; }
    @Override
    public void print() {
        System.out.println("Almanac: " + title + " (" + pubDate + ")");
        System.out.println(" Annotation: " + annotation);
        System.out.println(" Works: ");
        for (Book b : works) System.out.println("  - " + b.getTitle() + " by " + b.getAuthor());
    }
    @Override
    public boolean matchesTitle(String query) {
        if (query == null) return false;
        return title.equalsIgnoreCase(query) || title.toLowerCase().contains(query.toLowerCase());
    }
    @Override
    public boolean matchesAuthor(String author) {
        if (author == null) return false;
        for (Book b : works) {
            if (b.matchesAuthor(author)) return true;
        }
        return false;
    }
    @Override
    public boolean containsKeywords(List<String> keywords) {
        if (keywords == null || keywords.isEmpty()) return true;
        String text = annotation == null ? "" : annotation.toLowerCase();
        for (String k : keywords) {
            if (!text.contains(k.toLowerCase())) return false;
        }
        return true;
    }
    @Override
    public boolean isBookOrAlmanac() {
        return true;
    }
    @Override
    public int getPages() {
        int sum = 0;
        for (Book b : works) sum += b.getPages();
        return sum;
    }
}
