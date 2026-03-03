/**
 * city class
 * 
 * @author alexanderh sr27
 * @version fall 2025
 */
public class City {
    private final String name;
    private final int x;
    private final int y;

    /**
     * city constructor
     * 
     * @param name of city
     * @param x coord
     * @param y coord
     */
    public City(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    /**
     * get the city name
     * 
     * @return city name
     */
    public String getName() {
        return name;
    }

    /**
     * get the x coord
     * 
     * @return x coord
     */
    public int getX() {
        return x;
    }

    /**
     * get the y coord
     * 
     * @return the y coord
     */
    public int getY() {
        return y;
    }

    /**
     * display the string of city info
     * 
     * @return name of city and coords
     */
    public String display() {
        return name + " (" + x + ", " + y + ")";
    }
}
