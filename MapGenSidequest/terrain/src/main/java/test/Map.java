package test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

/**
 * 
 * Map
 */
public class Map {



    // height terrain cut-offs:

    

 
    private final Property[][] properties;
    private final int size;


    public Map(int size) {
        this.properties = new Property[size][size];
        this.size = size;
    }

    public void updateMap(Canvas canvas) {
        double mapTileSize = (canvas.getWidth() / size);
        GraphicsContext map = canvas.getGraphicsContext2D();
        map.setImageSmoothing(false);

        map.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (int col = 0; col < this.size; col++) {
            for (int row = 0; row < this.size; row++) {

                int[] typeID = properties[col][row].getTypeID();
                double srcX = typeID[0] * Property.SRC_TILE_SIZE;
                double srcY = typeID[1] * Property.SRC_TILE_SIZE;


                map.drawImage(Property.tileSheetImage, 
                    srcX, srcY, Property.SRC_TILE_SIZE, Property.SRC_TILE_SIZE, // source tiles coords
                    col * mapTileSize, row * mapTileSize, mapTileSize, mapTileSize); // destination tile coords
            }
        }
    }

    /**
     * Generates a text representation of the map.
     * 
     * Format:
     * :Map[
     * {mapSize}
     * ownerID, flattness, resourceDensity~ownerID, flattness, resourceDensity
     * 
     * It is expected that mapSize will be equal to the (number of tildas - 1)
     * Each map should have 'size' lines representing them
     * 
     */
    public String getMapSavePacket() {
        String map = ":MAP [\n" + "{" + size + "}\n";

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size - 1; x++) {
                map += properties[x][y].getPropertyAsString() + "~";
            }
            map += properties[size - 1][y].getPropertyAsString();
            map += "\n";
        }
        map += "]";

        return map;
    }

    /**
     * 
     * @param size
     * @return
     */
    public static Map generateNewMap(int size) {

        Map nuMap = new Map(size);
        
        int[][] height = TerrainAlgo.genHeightMap(size);

        for (int y = 0; y < size; y++) {

            for (int x = 0; x < size; x++) {
                nuMap.properties[x][y] = new Property(height[x][y]);
            }
        }

        return nuMap;
    }

    public static Map getMapFromFile(File saveFile) {

        Map loadedMap = null;

         try {
            BufferedReader reader = new BufferedReader(new FileReader(saveFile));

            String line = reader.readLine();
            while (!line.equals(":MAP [")) {
                
                line = reader.readLine();
            }
            line = reader.readLine();
            
            int mapSize = Integer.parseInt(line.substring(1, (line.length() - 1)));

            loadedMap = new Map(mapSize);

            for (int y = 0; y < mapSize; y++) {

                line = reader.readLine();
                String[] row = line.split("~");

                for (int x = 0; x < row.length; x++) {
                    loadedMap.properties[x][y] = Property.propertyFromString(row[x]);
                }
            }
            reader.close();

        } catch (IOException ex) {

        }
    
        return loadedMap;
    } 
}