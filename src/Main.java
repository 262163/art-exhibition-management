import java.util.List;
import java.util.Locale;

/**
 * Assignment 1, topic 23: Art Exhibition Management.
 * Demonstration catalog based on published MoMA collection records.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Create four real artist objects.
        Artist vanGogh = new Artist("Van Gogh", "Dutch", 1853);
        Artist picasso = new Artist("Pablo Picasso", "Spanish", 1881);
        Artist dali = new Artist("Salvador Dalí", "Spanish", 1904);
        Artist kahlo = new Artist("Frida Kahlo", "Mexican", 1907);
        vanGogh.setName("Vincent van Gogh");

        // 2. Create five artwork objects and link each to an Artist object.
        Artwork starryNight = new Artwork("472.1941", "The Starry Night",
                vanGogh, 1889, "Oil on canvas", 73.7, 92.1);
        Artwork oliveTrees = new Artwork("581.1998", "The Olive Trees",
                vanGogh, 1889, "Oil on canvas", 72.6, 91.4);
        Artwork demoiselles = new Artwork("333.1939", "Les Demoiselles d'Avignon",
                picasso, 1907, "Oil on canvas", 243.9, 233.7);
        Artwork persistence = new Artwork("162.1934", "The Persistence of Memory",
                dali, 1931, "Oil on canvas", 24.1, 33.0);
        Artwork selfPortrait = new Artwork("3.1943", "Self-Portrait with Cropped Hair",
                kahlo, 1940, "Oil on canvas", 40.0, 27.9);

        // 3. Create a gallery and register its demonstration catalog.
        Gallery gallery = new Gallery("MoMA", "New York, USA");
        gallery.setName("The Museum of Modern Art (MoMA)");
        gallery.addArtwork(starryNight);
        gallery.addArtwork(oliveTrees);
        gallery.addArtwork(demoiselles);
        gallery.addArtwork(persistence);
        gallery.addArtwork(selfPortrait);

        System.out.println("============================================================");
        System.out.println("             ART EXHIBITION MANAGEMENT SYSTEM");
        System.out.println("============================================================");
        System.out.println(gallery);
        System.out.println("Educational catalog; not a live exhibition schedule.");

        section("REGISTERED ARTISTS");
        Artist[] artists = {vanGogh, picasso, dali, kahlo};
        for (Artist artist : artists) {
            System.out.println(artist);
        }

        section("ARTWORK CATALOG");
        printArtworks(gallery.getArtworks());

        section("OBJECT COMPARISONS");
        compareYears(starryNight, persistence);
        compareYears(starryNight, oliveTrees);
        compareAreas(demoiselles, persistence);
        System.out.println(starryNight.getTitle() + " and "
                + oliveTrees.getTitle() + " share an artist: "
                + starryNight.hasSameArtist(oliveTrees));
        System.out.println(starryNight.getTitle() + " and "
                + selfPortrait.getTitle() + " share an artist: "
                + starryNight.hasSameArtist(selfPortrait));

        // Different Java object representing the same museum record.
        Artwork sameRecord = new Artwork("472.1941", "The Starry Night",
                vanGogh, 1889, "Oil on canvas", 73.7, 92.1);
        System.out.println("Same Java reference: " + (starryNight == sameRecord));
        System.out.println("Same museum artwork: " + starryNight.equals(sameRecord));

        section("CATALOG SEARCH");
        Artwork found = gallery.findArtworkByNumber("3.1943");
        System.out.println("Object no. 3.1943: " + found);
        System.out.println("Works by " + vanGogh.getName() + ":");
        printArtworks(gallery.findArtworksByArtist(vanGogh));

        section("CHRONOLOGICAL CATALOG");
        printArtworks(gallery.getArtworksSortedByYear());

        section("COLLECTION SUMMARY");
        Artwork largest = gallery.getLargestArtwork();
        System.out.println("Catalog entries: " + gallery.getArtworkCount());
        System.out.printf(Locale.US, "Largest canvas: %s (%.2f cm^2)%n",
                largest.getTitle(), largest.getAreaCm2());

        section("CATALOG MANAGEMENT");
        System.out.println("Duplicate record accepted: " + gallery.addArtwork(sameRecord));
        System.out.println("Remove " + oliveTrees.getTitle() + ": "
                + gallery.removeArtwork(oliveTrees.getObjectNumber()));
        System.out.println("Entries after removal: " + gallery.getArtworkCount());
        System.out.println("Restore artwork: " + gallery.addArtwork(oliveTrees));
        System.out.println("Final catalog entries: " + gallery.getArtworkCount());
        System.out.println("============================================================");
    }

    private static void section(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    private static void printArtworks(List<Artwork> artworks) {
        if (artworks.isEmpty()) {
            System.out.println("No artworks found.");
            return;
        }
        for (Artwork artwork : artworks) {
            System.out.println(artwork);
        }
    }

    private static void compareYears(Artwork first, Artwork second) {
        int result = first.compareByYear(second);
        if (result < 0) {
            System.out.println(first.getTitle() + " is older than " + second.getTitle()
                    + " by " + (second.getYear() - first.getYear()) + " years.");
        } else if (result > 0) {
            System.out.println(first.getTitle() + " is newer than " + second.getTitle()
                    + " by " + (first.getYear() - second.getYear()) + " years.");
        } else {
            System.out.println(first.getTitle() + " and " + second.getTitle()
                    + " were created in the same year (" + first.getYear() + ").");
        }
    }

    private static void compareAreas(Artwork first, Artwork second) {
        int result = first.compareByArea(second);
        String relationship = result > 0 ? "larger than"
                : result < 0 ? "smaller than" : "equal in area to";
        System.out.printf(Locale.US, "%s (%.2f cm^2) is %s %s (%.2f cm^2).%n",
                first.getTitle(), first.getAreaCm2(), relationship,
                second.getTitle(), second.getAreaCm2());
    }
}
