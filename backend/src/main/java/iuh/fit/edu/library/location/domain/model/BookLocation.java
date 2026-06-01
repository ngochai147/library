package iuh.fit.edu.library.location.domain.model;

/**
 * Domain model representing a physical storage location of a book inside the library.
 * A location is identified hierarchically by area, shelf, level and cell.
 *
 * <p>This is a pure domain object: it must not depend on Spring or JPA.</p>
 */
public class BookLocation {

    private Long id;
    private String area;
    private String shelf;
    private String level;
    private String cell;

    public BookLocation() {
    }

    public BookLocation(Long id, String area, String shelf, String level, String cell) {
        this.id = id;
        this.area = area;
        this.shelf = shelf;
        this.level = level;
        this.cell = cell;
    }

    /**
     * @return a human readable path of the location, e.g. {@code "A / 2 / 3 / 5"}.
     */
    public String describePath() {
        return "%s / %s / %s / %s".formatted(area, shelf, level, cell);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getShelf() {
        return shelf;
    }

    public void setShelf(String shelf) {
        this.shelf = shelf;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }
}
