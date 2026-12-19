import java.time.Year;
import java.util.Locale;
import java.util.Objects;

/**
 * An individual artwork identified by its museum accession number.
 */
public final class Artwork {
    private final String objectNumber;
    private String title;
    private Artist artist;
    private int year;
    private String medium;
    private double heightCm;
    private double widthCm;

    public Artwork(String objectNumber, String title, Artist artist, int year,
                   String medium, double heightCm, double widthCm) {
        if (objectNumber == null || objectNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Object number must not be empty.");
        }
        this.objectNumber = objectNumber.trim();
        setTitle(title);
        setArtist(artist);
        setYear(year);
        setMedium(medium);
        setHeightCm(heightCm);
        setWidthCm(widthCm);
    }

    public String getObjectNumber() {
        return objectNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Artwork title must not be empty.");
        }
        this.title = title.trim();
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        if (artist == null) {
            throw new IllegalArgumentException("An artwork must have an artist.");
        }
        if (year != 0 && year < artist.getBirthYear()) {
            throw new IllegalArgumentException("Artwork predates the artist's birth.");
        }
        this.artist = artist;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < artist.getBirthYear() || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid artwork year.");
        }
        this.year = year;
    }

    public String getMedium() {
        return medium;
    }

    public void setMedium(String medium) {
        if (medium == null || medium.trim().isEmpty()) {
            throw new IllegalArgumentException("Medium must not be empty.");
        }
        this.medium = medium.trim();
    }

    public double getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(double heightCm) {
        if (!Double.isFinite(heightCm) || heightCm <= 0) {
            throw new IllegalArgumentException("Height must be positive and finite.");
        }
        this.heightCm = heightCm;
    }

    public double getWidthCm() {
        return widthCm;
    }

    public void setWidthCm(double widthCm) {
        if (!Double.isFinite(widthCm) || widthCm <= 0) {
            throw new IllegalArgumentException("Width must be positive and finite.");
        }
        this.widthCm = widthCm;
    }

    public double getAreaCm2() {
        return heightCm * widthCm;
    }

    // Negative = older; zero = same year; positive = newer.
    public int compareByYear(Artwork other) {
        return Integer.compare(year, other.year);
    }

    // Negative = smaller; zero = same area; positive = larger.
    public int compareByArea(Artwork other) {
        return Double.compare(getAreaCm2(), other.getAreaCm2());
    }

    public boolean hasSameArtist(Artwork other) {
        return other != null && artist.isSameArtist(other.artist);
    }

    // The stable museum object number identifies the artwork.
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Artwork)) {
            return false;
        }
        Artwork artwork = (Artwork) other;
        return objectNumber.equals(artwork.objectNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(objectNumber);
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "[%s] %s (%d) | %s | %s | %.1f x %.1f cm",
                objectNumber, title, year, artist.getName(), medium, heightCm, widthCm);
    }
}
