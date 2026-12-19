/**
 * Dependency-free verification of core methods.
 * Test records are named explicitly and are not part of the museum catalog.
 */
public class GalleryTest {
    private static int passed = 0;

    public static void main(String[] args) {
        Artist artist = new Artist("Test artist", "Test nationality", 1800);
        Artist sameArtist = new Artist("Test artist", "Test nationality", 1800);
        Artist anotherArtist = new Artist("Second test artist", "Test nationality", 1801);
        Artwork first = new Artwork("TEST-1", "First test work", artist,
                1850, "Test medium", 10, 20);
        Artwork second = new Artwork("TEST-2", "Second test work", sameArtist,
                1860, "Test medium", 20, 30);
        Artwork duplicate = new Artwork("TEST-1", "First test work", artist,
                1850, "Test medium", 10, 20);
        Gallery gallery = new Gallery("Test gallery", "Test city");

        check("empty catalog", gallery.getArtworkCount() == 0);
        check("empty catalog largest", gallery.getLargestArtwork() == null);
        check("first addition", gallery.addArtwork(first));
        check("second addition", gallery.addArtwork(second));
        check("duplicate prevention", !gallery.addArtwork(duplicate));
        check("correct count", gallery.getArtworkCount() == 2);
        check("find existing record", gallery.findArtworkByNumber("TEST-1") == first);
        check("missing record", gallery.findArtworkByNumber("MISSING") == null);
        check("artist matching", gallery.findArtworksByArtist(sameArtist).size() == 2);
        check("different artist", gallery.findArtworksByArtist(anotherArtist).isEmpty());
        check("older comparison", first.compareByYear(second) < 0);
        check("newer comparison", second.compareByYear(first) > 0);
        check("same-year comparison", first.compareByYear(duplicate) == 0);
        check("area calculation", first.getAreaCm2() == 200.0);
        check("area comparison", second.compareByArea(first) > 0);
        check("largest artwork", gallery.getLargestArtwork() == second);
        check("chronological sorting", gallery.getArtworksSortedByYear().get(0) == first);
        check("same artist", first.hasSameArtist(second));
        check("different objects with equal ID", first != duplicate && first.equals(duplicate));
        check("distinct artwork IDs", !first.equals(second));
        check("consistent hash code", first.hashCode() == duplicate.hashCode());
        gallery.getArtworks().clear();
        check("catalog list protected", gallery.getArtworkCount() == 2);
        first.setTitle("Updated test work");
        check("title setter/getter", first.getTitle().equals("Updated test work"));
        first.setWidthCm(25);
        check("dimension setter", first.getAreaCm2() == 250);
        gallery.setCity("Updated test city");
        check("gallery city setter", gallery.getCity().equals("Updated test city"));
        artist.setNationality("Updated test nationality");
        check("artist setter", artist.getNationality().equals("Updated test nationality"));

        expectInvalid("negative dimension rejected", () -> first.setHeightCm(-1));
        expectInvalid("NaN dimension rejected", () -> first.setWidthCm(Double.NaN));
        expectInvalid("blank title rejected", () -> first.setTitle("  "));
        expectInvalid("before birth rejected", () -> first.setYear(1799));
        expectInvalid("null artist rejected", () -> first.setArtist(null));
        expectInvalid("null artwork rejected", () -> gallery.addArtwork(null));
        check("removal works", gallery.removeArtwork("TEST-1"));
        check("missing removal", !gallery.removeArtwork("TEST-1"));
        check("count after removal", gallery.getArtworkCount() == 1);
        check("restore works", gallery.addArtwork(first));
        check("sort changes order correctly", gallery.getArtworksSortedByYear().get(0) == first
                && gallery.getArtworks().get(0) == second);

        System.out.println("\nAll " + passed + " checks passed.");
    }

    private static void check(String description, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAILED: " + description);
        }
        passed++;
        System.out.println("PASS: " + description);
    }

    private static void expectInvalid(String description, Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            check(description, true);
            return;
        }
        throw new AssertionError("FAILED: " + description);
    }
}
