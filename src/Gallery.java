import java.util.ArrayList;
import java.util.List;

/**
 * Manages a local catalog of artworks belonging to a museum collection.
 */
public final class Gallery {
    private String name;
    private String city;
    private final List<Artwork> artworks;

    public Gallery(String name, String city) {
        setName(name);
        setCity(city);
        artworks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Gallery name must not be empty.");
        }
        this.name = name.trim();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City must not be empty.");
        }
        this.city = city.trim();
    }

    // Return a copy so callers cannot bypass addArtwork/removeArtwork.
    public List<Artwork> getArtworks() {
        return new ArrayList<>(artworks);
    }

    public int getArtworkCount() {
        return artworks.size();
    }

    public boolean addArtwork(Artwork artwork) {
        if (artwork == null) {
            throw new IllegalArgumentException("Artwork must not be null.");
        }
        if (artworks.contains(artwork)) {
            return false;
        }
        artworks.add(artwork);
        return true;
    }

    public Artwork findArtworkByNumber(String objectNumber) {
        for (Artwork artwork : artworks) {
            if (artwork.getObjectNumber().equals(objectNumber)) {
                return artwork;
            }
        }
        return null;
    }

    public List<Artwork> findArtworksByArtist(Artist artist) {
        List<Artwork> result = new ArrayList<>();
        for (Artwork artwork : artworks) {
            if (artwork.getArtist().isSameArtist(artist)) {
                result.add(artwork);
            }
        }
        return result;
    }

    public boolean removeArtwork(String objectNumber) {
        Artwork artwork = findArtworkByNumber(objectNumber);
        return artwork != null && artworks.remove(artwork);
    }

    public List<Artwork> getArtworksSortedByYear() {
        List<Artwork> sorted = getArtworks();
        sorted.sort((first, second) -> {
            int comparison = first.compareByYear(second);
            if (comparison == 0) {
                return first.getTitle().compareTo(second.getTitle());
            }
            return comparison;
        });
        return sorted;
    }

    public Artwork getLargestArtwork() {
        Artwork largest = null;
        for (Artwork artwork : artworks) {
            if (largest == null || artwork.compareByArea(largest) > 0) {
                largest = artwork;
            }
        }
        return largest;
    }

    @Override
    public String toString() {
        return name + " | " + city + " | Catalog entries: " + getArtworkCount();
    }
}
