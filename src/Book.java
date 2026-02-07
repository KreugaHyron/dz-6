import java.time.LocalDate;
import java.util.List;
public class Book implements LibraryItem {
    private String author;
    private String title;
    private String genre;
    private int pages;
    private String annotation;
    private LocalDate pubDate;
    public Book(String author, String title, String genre, int pages, String annotation, LocalDate pubDate) {
        this.author = author;
        this.title = title;
        this.genre = genre;
        this.pages = pages;
        this.annotation = annotation;
        this.pubDate = pubDate;
    }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    @Override
    public String getTitle() { return title; }
    public String getAnnotation() { return annotation; }
    public LocalDate getPubDate() { return pubDate; }
    @Override
    public void print() {
        System.out.println("Book: " + title + " by " + author);
        System.out.println(" Genre: " + genre + ", pages: " + pages + ", published: " + pubDate);
        System.out.println(" Annotation: " + annotation);
    }
    @Override
    public boolean matchesTitle(String query) {
        if (query == null) return false;
        return title.equalsIgnoreCase(query) || title.toLowerCase().contains(query.toLowerCase());
    }
    @Override
    public boolean matchesAuthor(String author) {
        if (author == null) return false;
        return this.author.equalsIgnoreCase(author) || this.author.toLowerCase().contains(author.toLowerCase());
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
        return pages;
    }
}
