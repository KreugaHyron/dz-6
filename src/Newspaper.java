import java.time.LocalDate;
import java.util.List;
public class Newspaper implements LibraryItem {
    private String title;
    private LocalDate issueDate;
    private List<String> headlines;
    public Newspaper(String title, LocalDate issueDate, List<String> headlines) {
        this.title = title;
        this.issueDate = issueDate;
        this.headlines = headlines;
    }
    @Override
    public String getTitle() { return title; }
    public LocalDate getIssueDate() { return issueDate; }
    public List<String> getHeadlines() { return headlines; }
    @Override
    public void print() {
        System.out.println("Newspaper: " + title + " (" + issueDate + ")");
        System.out.println(" Headlines: ");
        for (String h : headlines) System.out.println("  - " + h);
    }
    @Override
    public boolean matchesTitle(String query) {
        if (query == null) return false;
        return title.equalsIgnoreCase(query) || title.toLowerCase().contains(query.toLowerCase());
    }
    @Override
    public boolean matchesAuthor(String author) {
        return false;
    }
    @Override
    public boolean containsKeywords(List<String> keywords) {
        if (keywords == null || keywords.isEmpty()) return true;
        StringBuilder sb = new StringBuilder();
        for (String h : headlines) sb.append(h).append(" ");
        String text = sb.toString().toLowerCase();
        for (String k : keywords) {
            if (!text.contains(k.toLowerCase())) return false;
        }
        return true;
    }
    @Override
    public boolean isBookOrAlmanac() {
        return false;
    }
    @Override
    public int getPages() {
        return -1;
    }
}
