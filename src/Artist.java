/**
 * Represents the artist who created one or more artworks.
 */
public final class Artist {
    private String name;
    private String nationality;
    private int birthYear;

    public Artist(String name, String nationality, int birthYear) {
        setName(name);
        setNationality(nationality);
        setBirthYear(birthYear);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist name must not be empty.");
        }
        this.name = name.trim();
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        if (nationality == null || nationality.trim().isEmpty()) {
            throw new IllegalArgumentException("Nationality must not be empty.");
        }
        this.nationality = nationality.trim();
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        if (birthYear < 1 || birthYear > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid birth year.");
        }
        this.birthYear = birthYear;
    }

    // Compares the artist's identity, rather than comparing object references.
    public boolean isSameArtist(Artist other) {
        return other != null
                && name.equalsIgnoreCase(other.name)
                && birthYear == other.birthYear;
    }

    @Override
    public String toString() {
        return name + " (" + nationality + ", born " + birthYear + ")";
    }
}
