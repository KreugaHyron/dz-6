import java.util.List;
public interface LibraryItem {
    String getTitle();
    void print();
    boolean matchesTitle(String query);
    boolean matchesAuthor(String author);
    boolean containsKeywords(List<String> keywords);
    boolean isBookOrAlmanac();
    int getPages();
}
