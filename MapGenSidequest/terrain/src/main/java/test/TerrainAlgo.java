package test;

public class TerrainAlgo {
    

    public static int size = -1;
    public static final int MAX_HEIGHT = 100;

    public static int[][] genHeightMap(int size) {
        TerrainAlgo.size = size;

        int[][] heightMap = new int[size][size];

        heightMap = smooth(betterErosion(smooth(addStatic(trig2DNoise(200),30)), 10));

        return heightMap;
    }

    public static int[][] smooth(int[][] originalNoiseMap) {
        int[][] noiseMap = originalNoiseMap;

        for (int y = 0; y < noiseMap.length; y++) {

            for (int x = 0; x < noiseMap.length; x++) {

                int curVal = noiseMap[x][y];
                int numIncluded = 1;

                if (x > 0) {
                    curVal += noiseMap[x - 1][y];
                    numIncluded++;
                    if (y > 0) {
                        curVal += noiseMap[x - 1][y - 1];
                        curVal += noiseMap[x][y - 1];
                        numIncluded += 2;
                    }
                    if (y < noiseMap.length - 1) {
                        curVal += noiseMap[x - 1][y + 1];
                        curVal += noiseMap[x][y + 1];
                        numIncluded += 2;
                    }
                }
                if (x < noiseMap.length - 1) {
                    curVal += noiseMap[x + 1][y];
                    numIncluded++;
                    if (y > 0) {
                        curVal += noiseMap[x + 1][y - 1];
                        numIncluded++;
                    }
                    if (y < noiseMap.length - 1) {
                        curVal += noiseMap[x + 1][y + 1];
                        numIncluded++;
                    }
                }

                curVal = (int)(curVal / numIncluded);

                noiseMap[x][y] = curVal;
                
            }
        }

        return noiseMap;
    }

    public static int[][] genRandomNoise(int range, int center) {

        int[][] noiseMap = new int[size][size];

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {

                int ranInt = (int)(Math.random() * range) - (range / 2);

                noiseMap[x][y] = ranInt;

            }
        }

        return noiseMap;
    }

    public static int[][] addStatic(int[][] originalArr, int intensity) {
        int[][] nuArr = originalArr;

        int[][] noise = genRandomNoise(intensity, 0);

        for (int y = 0; y < nuArr.length; y++) {

            for (int x = 0; x < nuArr.length; x++) {
                nuArr[x][y] += noise[x][y];

                if (nuArr[x][y] < 0) {
                    nuArr[x][y] = 0;
                }
                if (nuArr[x][y] > MAX_HEIGHT) {
                    nuArr[x][y] = MAX_HEIGHT;
                }
                
                //System.out.println(nuArr[x][y]);
            }
        }

        return nuArr;
    }

    public static int[][] trig2DNoise(int layers) {
        int[][] noiseMap = new int[size][size];

        
        int amplitude = MAX_HEIGHT / 3;

        double frequency = 2;

        for (int i = 0; i < layers; i++) {

            double offSetX = (Math.random() * Math.PI * 2);
            double offSetY = (Math.random() * Math.PI * 2); 

            for (int x = 0; x < size; x++) {
                for (int y = 0; y < size; y++) {
                    
                    int xComp = (int)(amplitude * (Math.sin(x*(frequency/100) + offSetX)));
                    int yComp = (int)(amplitude * (Math.sin(y*(frequency/100) + offSetY)));
                    
                    
                    noiseMap[x][y] += xComp + yComp;
                }
            }
            amplitude = (int)(amplitude * .99);
            frequency *= 1.1;

        }
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (noiseMap[x][y] < 0) {
                    noiseMap[x][y] = 0;
                } else if (noiseMap[x][y] > MAX_HEIGHT) {
                    noiseMap[x][y] = MAX_HEIGHT;
                }

            }
        }

        return noiseMap;
    }

    public static int[][] betterErosion(int[][] initialMap, int layers) {

        int[][] map = initialMap;

        for (int i = 0; i < layers; i++) {
            for (int x = 0; x < size; x++) {
                for (int y = 0; y < size; y++) {
                    int curHeight = map[x][y];
                    if (curHeight < 85 + i && curHeight > 50 - i) {
                        int curX = x;
                        int curY = y;

                        int lowX = x;
                        int lowY = y;
                        for (int e = 0; e < 150; e++) {
                            if (map[curX][curY] < 25) {
                                e = 200;
                            }
                            if ((curX + 1) < size && curHeight < map[curX+1][curY]) {
                                curHeight = map[curX+1][curY];
                                lowX = curX + 1;
                                lowY = curY;
                            }
                            if ((curY + 1) < size && (curX + 1) < size && curHeight < map[curX+1][curY+1]) {
                                curHeight = map[curX+1][curY+1];
                                lowX = curX + 1;
                                lowY = curY + 1;
                            }
                            if ((curY - 1) >= 0 && (curX + 1) < size && curHeight < map[curX+1][curY-1]) {
                                curHeight = map[curX+1][curY-1];
                                lowX = curX + 1;
                                lowY = curY - 1;
                            }
                            if ((curY + 1) < size && curHeight < map[curX][curY+1]) {
                                curHeight = map[curX][curY+1];
                                lowX = curX;
                                lowY = curY + 1;
                            }
                            if ((curY - 1) >= 0 && curHeight < map[curX][curY-1]) {
                                curHeight = map[curX][curY-1];
                                lowX = curX;
                                lowY = curY - 1;
                            }
                            if ((curX - 1) >= 0 && curHeight < map[curX-1][curY]) {
                                curHeight = map[curX-1][curY];
                                lowX = curX - 1;
                                lowY = curY;
                            }
                            if ((curY + 1) < size && (curX - 1) >= 0 && curHeight < map[curX-1][curY+1]) {
                                curHeight = map[curX-1][curY+1];
                                lowX = curX - 1;
                                lowY = curY + 1;
                            }
                            if ((curY - 1) >= 0 && (curX - 1) >= 0 && curHeight < map[curX-1][curY-1]) {
                                curHeight = map[curX-1][curY-1];
                                lowX = curX - 1;
                                lowY = curY - 1;
                            }

                            int decreaseAmount = 1;
                            if (map[curX][curY] > map[lowX][lowY]) {

                                map[curX][curY] -= decreaseAmount;
                                curX = lowX;
                                curY = lowY;
                            } else {
                                e = 200;
                                map[curX][curY] -= decreaseAmount;
                                if (curY + 1 < size) {
                                    map[curX][curY + 1] -= decreaseAmount;
                                }
                                
                                if (curY - 1 >= 0) {
                                    map[curX][curY - 1] -= decreaseAmount;
                                }
                                if (curX + 1 < size) {
                                    if (curY + 1 < size) {
                                        map[curX + 1][curY + 1] -= decreaseAmount;
                                    }
                                    map[curX + 1][curY] -= decreaseAmount;
                                    if (curY - 1 >= 0) {
                                        map[curX + 1][curY - 1] -= decreaseAmount;
                                    }
                                }

                                if (curX - 1 >= 0) {
                                    if (curY + 1 < size) {
                                        map[curX - 1][curY + 1] -= decreaseAmount;
                                    }
                                    map[curX - 1][curY] -= decreaseAmount;
                                    if (curY - 1 >= 0) {
                                        map[curX - 1][curY - 1] -= decreaseAmount;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return map;
    }
}
