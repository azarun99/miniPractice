import java.util.ArrayList;
import java.time.Year;


public class ContentDemo {
    public static void main(String[] args) {
        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("Introduction to Classes", 2025, 15, "HD"));
        items.add(new VideoLecture("Encapsulation", 2025, 5, "QHD"));
        items.add(new PodcastEpisode("Inheritance", 2025, 45, "Azamat"));
        items.add(new PodcastEpisode("Polymorphism", 2025, 60, "Azamat"));

        int currentYear = Year.now().getValue();
        for (ContentItem item : items) {
            System.out.println(item + ", License Cost = $" + String.format("%.2f", item.getLicenceCost(currentYear)));
            if (item instanceof Downloadable d) {
                d.download();
                System.out.println("Max downloads per day: " + d.getMaxDownloadsPerDay());
            }
        }

    }
}
