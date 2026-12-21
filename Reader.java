import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Reader {
    private final String name;
    private final RecommendationList recommendations;
    private final List<String> purchasedTitles = new ArrayList<>();
    private final List<Integer> favoriteIds = new ArrayList<>();
    private final Map<Integer, Integer> ratings = new TreeMap<>();
    private final Set<String> preferredGenres = new HashSet<>();
    private boolean hasActivity = false;

    public Reader(String name) {
        this.name = name;
        this.recommendations = new RecommendationList(name);
    }

    public String getName() {
        return name;
    }

    public boolean hasActivity() {
        return hasActivity;
    }

    public RecommendationList getRecommendations() {
        return recommendations;
    }

    public List<String> getPurchasedTitles() {
        return purchasedTitles;
    }

    public List<Integer> getFavoriteIds() {
        return favoriteIds;
    }

    public Map<Integer, Integer> getRatings() {
        return ratings;
    }

    public Set<String> getPreferredGenres() {
        return preferredGenres;
    }

    public void rateBook(BaseProduct book, int rating) {
        if (rating < 1 || rating > 5) {
            throw new InvalidRatingException(rating);
        }
        ratings.put(book.getId(), rating);
        hasActivity = true;
        System.out.println("Читатель " + name + " оценил \"" + book.getTitle()
                + "\" на " + rating + " из 5");
    }

    public boolean buyBook(BaseProduct book, int quantity) {
        if (book == null) return false;

        boolean available;
        if (book instanceof Sellable s) {
            available = s.isAvailable();
        } else {
            available = book.isAvailable();
        }
        if (!available) {
            System.out.println("Ошибка: книга \"" + book.getTitle() + "\" снята с продажи");
            return false;
        }
        if (hasPurchased(book.getTitle())) {
            System.out.println("Ошибка: книга \"" + book.getTitle() + "\" уже куплена");
            return false;
        }

        purchasedTitles.add(book.getTitle());
        hasActivity = true;
        preferredGenres.add(book.getGenre().getName());
        System.out.println("Читатель " + name + " купил \"" + book.getTitle()
                + "\" x" + quantity);
        return true;
    }

    public void addToFavorites(BaseProduct book) {
        if (book == null) return;
        if (!favoriteIds.contains(book.getId())) {
            favoriteIds.add(book.getId());
            hasActivity = true;
            preferredGenres.add(book.getGenre().getName());
            System.out.println("Читатель " + name + " добавил \""
                    + book.getTitle() + "\" в избранное");
        }
    }

    public void addPreferredGenre(String genre) {
        preferredGenres.add(genre);
        hasActivity = true;
        System.out.println("Читатель " + name + " предпочитает жанр \"" + genre + "\"");
    }

    public boolean hasPurchased(String title) {
        return purchasedTitles.contains(title);
    }

    public void printStatus() {
        System.out.println("\n=== Читатель: " + name + " ===");
        System.out.print("Купленные книги: ");
        if (purchasedTitles.isEmpty()) {
            System.out.println("(нет)");
        } else {
            for (String t : purchasedTitles) System.out.print("\"" + t + "\" ");
            System.out.println();
        }
        System.out.println("Избранное: " + favoriteIds.size() + " книг");
        System.out.println("Оценок: " + ratings.size());
        System.out.print("Предпочитаемые жанры: ");
        for (String g : preferredGenres) System.out.print(g + " ");
        System.out.println();
        System.out.println("Рекомендации:");
        recommendations.print();
    }
}