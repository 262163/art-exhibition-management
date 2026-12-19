# Art Exhibition Management System

**Assignment 1 — Topic 23 | Object-Oriented Programming (Java)**

A console application that manages a small educational catalog of modern art based on the published collection of The Museum of Modern Art (MoMA), New York. It models artists, artworks and a gallery using object-oriented programming.

The project uses five genuine artworks by four artists. This is a student project, not an official MoMA service or a live exhibition listing. All museum object numbers, titles, dates, media and dimensions are based on the cited collection records. No prices or exhibition schedules are invented.

## Features

- Register artworks in a gallery and prevent duplicate museum object numbers.
- Display artists, artwork details and gallery information.
- Find an artwork by its unique object number.
- Filter artworks by their artist.
- Sort artworks chronologically, with alphabetical ordering for equal years.
- Compare artworks by creation year, canvas area and artist.
- Distinguish reference equality from logical equality.
- Find the largest canvas and report the catalog size.
- Remove and restore entries in the local catalog.
- Reject invalid names, dates, dimensions and missing objects.

## Selected collection

| Object no. | Artwork | Artist | Year | Height × width (cm) |
|---|---|---|---:|---:|
| 472.1941 | The Starry Night | Vincent van Gogh | 1889 | 73.7 × 92.1 |
| 581.1998 | The Olive Trees | Vincent van Gogh | 1889 | 72.6 × 91.4 |
| 333.1939 | Les Demoiselles d'Avignon | Pablo Picasso | 1907 | 243.9 × 233.7 |
| 162.1934 | The Persistence of Memory | Salvador Dalí | 1931 | 24.1 × 33.0 |
| 3.1943 | Self-Portrait with Cropped Hair | Frida Kahlo | 1940 | 40.0 × 27.9 |

All five paintings are oil on canvas. Van Gogh's two paintings demonstrate how multiple artwork objects can refer to the same artist. The collection spans 1889–1940, allowing meaningful year and size comparisons.

## Project structure

```text
ArtExhibitionManagement/
├── src/
│   ├── Artist.java
│   ├── Artwork.java
│   ├── Gallery.java
│   └── Main.java
├── tests/
│   └── GalleryTest.java
├── docs/
│   ├── DEFENSE_RU.md
│   ├── SAMPLE_OUTPUT.txt
│   └── TEST_RESULTS.txt
├── .gitignore
└── README.md
```

### Class model

```mermaid
classDiagram
    class Artist {
        -String name
        -String nationality
        -int birthYear
        +Artist(name, nationality, birthYear)
        +isSameArtist(other) boolean
        +toString() String
    }

    class Artwork {
        -String objectNumber
        -String title
        -Artist artist
        -int year
        -String medium
        -double heightCm
        -double widthCm
        +Artwork(objectNumber, title, artist, year, medium, heightCm, widthCm)
        +getAreaCm2() double
        +compareByYear(other) int
        +compareByArea(other) int
        +hasSameArtist(other) boolean
        +equals(other) boolean
        +hashCode() int
        +toString() String
    }

    class Gallery {
        -String name
        -String city
        -List~Artwork~ artworks
        +Gallery(name, city)
        +addArtwork(artwork) boolean
        +removeArtwork(objectNumber) boolean
        +findArtworkByNumber(objectNumber) Artwork
        +findArtworksByArtist(artist) List
        +getArtworksSortedByYear() List
        +getLargestArtwork() Artwork
        +getArtworkCount() int
    }

    Artist "1" -- "0..*" Artwork : creates
    Gallery "1" o-- "0..*" Artwork : catalogs
```

Getters and setters are implemented for editable fields and omitted from the diagram to keep it readable. The model classes are final because this assignment does not require subclassing; constructors can safely reuse their validation setters. The object number is immutable so equality and duplicate prevention remain reliable. The gallery list is modified through add/remove operations, rather than an unrestricted setter. The getter returns a copy of the list.

### Assignment criteria

| Requirement | Implementation |
|---|---|
| Create classes for the selected subject area | Artist, Artwork and Gallery |
| Define attributes | Private instance fields in all three model classes |
| Implement constructors | Each model has a parameterized constructor |
| Implement methods | Search, sorting, comparison, display, calculation, registration and removal |
| Getters and setters | Public accessors and validated mutators for editable attributes |
| Create instances in main | Four artists, five distinct artwork records, one gallery, plus an equality demonstration object |
| Output objects to the console | toString() in all three model classes; formatted reports in Main |
| Compare multiple objects | Creation year, area, common artist, and equality by unique museum number |
| GitHub link | Create a repository, push the files and submit its actual URL in the LMS |
| Defend the project | Review docs/DEFENSE_RU.md and demonstrate Main |

## Run in IntelliJ IDEA

1. Install or select a JDK (17 or newer).
2. Extract the ZIP. In IntelliJ IDEA, choose **File > Open** and select the extracted ArtExhibitionManagement folder.
3. If IntelliJ asks for a project SDK, select the installed JDK under **File > Project Structure > Project > SDK**.
4. Open src/Main.java and run the green triangle next to main().
5. If the src directory is not marked as a source root, right-click it and choose **Mark Directory as > Sources Root**.
6. Open tests/GalleryTest.java and run its main() to execute the independent checks. Mark tests as a Test Sources Root if needed.

## Run in terminal

From the project root, with javac and java available:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java tests/*.java
java -cp out Main
java -cp out GalleryTest
```

The project has no external dependencies and needs no database, network connection, or API key at runtime.

## Verification

The program was compiled to Java 17 class-file format and run on OpenJDK 21. All 37 dependency-free checks passed. The actual console output and test results are in the docs directory.

## Publish to GitHub

Create a new empty repository on GitHub named art-exhibition-management. Do not initialize it with a README or .gitignore because these are already provided. From the extracted project directory:

```bash
git init -b main
git add .
git commit -m "Implement art exhibition management system"
git remote add origin YOUR_ACTUAL_REPOSITORY_URL
git push -u origin main
```

Replace YOUR_ACTUAL_REPOSITORY_URL with the URL shown in your own GitHub account. If Git asks for author identity, configure your own name and email. After pushing, open the repository in your browser, verify the source files and README are visible, and submit the actual repository link to the LMS. Choose visibility that gives your teacher access according to your course rules.

## Sources

Official MoMA collection records:

- [The Starry Night](https://www.moma.org/collection/works/79802)
- [The Olive Trees](https://www.moma.org/collection/works/80013)
- [Les Demoiselles d'Avignon](https://www.moma.org/collection/works/79766)
- [The Persistence of Memory](https://www.moma.org/collection/works/79018)
- [Self-Portrait with Cropped Hair](https://www.moma.org/collection/works/78333)

Artist details:

- [Vincent van Gogh](https://www.moma.org/artists/2206)
- [Pablo Picasso](https://www.moma.org/artists/4609-pablo-picasso)
- [Salvador Dalí — MoMA artist list](https://www.moma.org/artists/?exhibition_id=410)
- [Frida Kahlo](https://www.moma.org/artists/2963)

The program stores the creation year as an integer and uses the museum's published height and width. Canvas area is an approximate rectangular area calculated from those dimensions. Images and curatorial text are not redistributed. This is an in-memory demonstration: changes are not saved after the program ends.
