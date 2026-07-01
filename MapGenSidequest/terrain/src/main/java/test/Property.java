package test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;


public class Property {

    public static final int SRC_TILE_SIZE = 16;
    public static Image tileSheetImage = initTileSheet();
    
    private int flattness; //measure of buildability (0 - 100)
    private int resourceDensity; // (0 - 100)

    private int baseValue;
    

    public Property(int flattness) {
        this.flattness = flattness;
        this.baseValue = flattness * resourceDensity * 10;
    }


    public int getFlatness() {
        return this.flattness;
    }

    public int getResourceDensity() {
        return this.resourceDensity;
    }

    public int getAppraisal() {
        int estimatedValue = baseValue;

        estimatedValue += (int)((Math.random() - .5) * (estimatedValue / 10));

        return estimatedValue;
    }

    private static final int DEEP_WATER = 11; // deep water is 0 - 10
    private static final int MID_WATER = 15; // mid water is 11 - 14
    private static final int SHALLOW_WATER = 18; // shallow water is 15 - 17
    private static final int WET_SAND = 22; // wet sand is 18 - 21
    private static final int DRY_SAND = 25; // dry sand is 22 - 24;
    private static final int DENSE_FOREST = 35; // dense forest is 25 - 34
    private static final int SPARCE_FOREST = 45; // sparce forest is 35 - 49
    private static final int LOW_PLAINS = 55; // low plains is 45 - 54
    private static final int MID_PLAINS = 65; // mid plains is 55 - 64
    private static final int HIGH_PLAINS = 75; // high plains is 65 - 74
    private static final int MOUNT_BASE = 82; // mountain base is 75 - 81
    private static final int MOUNT_MID_BASE = 88; // mountain mid base is 82 - 87
    private static final int MOUNT_MID_PEAK = 94; // mountain mid peak is 88 - 93
    //private static final int MOUNT_PEAK = 100; // mountain peak is 94 - 100


    /** 
     * Returns the x, y tile coordinates
     *  of the property's tile on the tile sheet.
     */
    
    public int[] getTypeID() {

        int[] typeID = {-1,-1};

        if (flattness < DEEP_WATER) {
            typeID[0] = 0;
            typeID[1] = 0;
        } else if (flattness < MID_WATER) {
            typeID[0] = 1;
            typeID[1] = 0;
        } else if (flattness < SHALLOW_WATER) {
            typeID[0] = 2;
            typeID[1] = 0;
        } else if (flattness < WET_SAND) {
            typeID[0] = 3;
            typeID[1] = 0;
        } else if (flattness < DRY_SAND) {
            typeID[0] = 4;
            typeID[1] = 0;
        } else if (flattness < DENSE_FOREST) {
            typeID[0] = 5;
            typeID[1] = 0;
        } else if (flattness < SPARCE_FOREST) {
            typeID[0] = 6;
            typeID[1] = 0;
        } else if (flattness < LOW_PLAINS) {
            typeID[0] = 0;
            typeID[1] = 1;
        } else if (flattness < MID_PLAINS) {
            typeID[0] = 1;
            typeID[1] = 1;
        } else if (flattness < HIGH_PLAINS) {
            typeID[0] = 2;
            typeID[1] = 1;
        } else if (flattness < MOUNT_BASE) {
            typeID[0] = 3;
            typeID[1] = 1;
        } else if (flattness < MOUNT_MID_BASE) {
            typeID[0] = 4;
            typeID[1] = 1;
        } else if (flattness < MOUNT_MID_PEAK) {
            typeID[0] = 5;
            typeID[1] = 1;
        } else { // MOUNTAIN_PEAK
            typeID[0] = 6;
            typeID[1] = 1;
        }
        return typeID;
    }

    /**
     * Format: [genIDNum, flattness, resourceDensity]
     * 
     * @return string representation of the property
    */
    public String getPropertyAsString() {
        String property = "";

        property += flattness + ", " + resourceDensity;

        return property;
    }

    /**
     * Converts a string to a property object
     * 
     * @param asString
     * @return Property: created property
     */
    public static Property propertyFromString(String asString) {

        String[] propArr = asString.split(", ");

        int flattness = Integer.parseInt(propArr[1]);
        
        return new Property(flattness);
    }
    
    /**
     * Loads and returns the tile sheet image.
     * 
     * @return Image: tile sheet image
     */
    public static Image initTileSheet() {

        try {
            tileSheetImage = new Image (new FileInputStream( "terrain/src/main/resources/TileSheet.png"));
        } catch (FileNotFoundException e) {
            System.out.println("One or more of the tilePictures are gone or corrupt.");
        }
        return tileSheetImage;
    }

}
