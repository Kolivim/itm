import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.RenderedImage;
import java.awt.image.SampleModel;
import java.awt.image.Raster;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

import com.aspose.imaging.Image;

public class HeightProfileCalculator {

    private BufferedImage imageB;

    private Raster raster;
    private double[] heights;
    private ArrayList<Double> heightsList;
    private double step;
    private double x1, y1;  /** Начальная точка */

    private double x2, y2;  /** Конечная точка */

    private double distance;    /** Расстояние между точками 1 и 2 */

    private double minX, minY, maxX, maxY;

    private Random random;

    public HeightProfileCalculator() {

        try {

            imageB = ImageIO.read(new File("E:\\work\\test\\2025\\12\\16\\map\\111.tif"));  /* ImageIO.read(new File("./out.tif")); */
            raster = imageB.getData();

            minX = raster.getMinX();
            minY = raster.getMinY();
            maxX = raster.getWidth();
            maxY = raster.getHeight();

            this.random = new Random();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    public double[] calculateProfile(String geoTIFFPath) throws IOException {

        File fileTif = new File(geoTIFFPath);

        ImageInputStream imageInputStream = null;
        imageInputStream = ImageIO.createImageInputStream(fileTif);

        Iterator<ImageReader> iter = ImageIO.getImageReaders(imageInputStream);


        ImageReader ir = ImageIO.getImageReadersByFormatName("tiff").next();
        ir.setInput(ImageIO.createImageInputStream(new File(geoTIFFPath)));
        BufferedImage bi = ir.read(0);

//        InputStream resourceBuff = HeightProfileCalculator.class.getResourceAsStream(geoTIFFPath);
//        BufferedImage bf = ImageIO.read(resourceBuff);

        // Чтение GeoTIFF файла
        RenderedImage image = ImageIO.read(fileTif);

        BufferedImage imageB = ImageIO.read(new File(geoTIFFPath));

        Image imageI = Image.load(geoTIFFPath);

//        RenderedOp src = JAI.create("fileload", inputFile);

        // Получение данных высоты  
        Raster raster = imageB.getData();    //  image.getData();
        SampleModel sampleModel = raster.getSampleModel();

        // Расчет количества точек профиля  
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        int pointsCount = (int)(distance / step);
        heights = new double[pointsCount];

        // Расчет профиля высот  
        for(int i = 0; i < pointsCount; i++) {
            double currentX = x1 + (x2 - x1) * i / pointsCount;
            double currentY = y1 + (y2 - y1) * i / pointsCount;

            // Преобразование координат в индексы растра  
            int rasterX = (int)(currentX / raster.getWidth());     //  .getPixelWidth());
            int rasterY = (int)(currentY / raster.getHeight());    //  .getPixelHeight());


            // Получение значения высоты  
            heights[i] = raster.getSample(rasterX, rasterY, 0);
        }

        return heights;
    }


    public double[] calculateRandomProfileArray(double step) {

        ArrayList<Double> heightsList = calculateRandomProfile(step);
        this.heightsList = heightsList;
        
        double[] heightsArray = new double[heightsList.size()];
        for (int i = 0; i < heightsList.size(); i++) heightsArray[i] = heightsList.get(i);

        return heightsArray;
    }


    public ArrayList<Double> calculateRandomProfile(double step) {

        this.step = step;

        generateRandomCoordinates();

        /** Расчет количества точек профиля */
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        this.distance = distance;
        int pointsCount = (int)(distance / step);

        ArrayList<Double> heights = new ArrayList(pointsCount);


        /** Расчет профиля высот */
        for(int i = 0; i <= pointsCount; i++) {

            double currentX = x1 + (x2 - x1) * i / pointsCount;
            double currentY = y1 + (y2 - y1) * i / pointsCount;

            heights.add((double)raster.getSample((int) currentX, (int) currentY, 0));
        }

        /** Добавляем высоту конечной точки, расстояние между конечной точкой и предыдущей к ней будет меньше 1 шага */
        heights.add((double) raster.getSample((int) x2, (int) y2, 0));

        return heights;
    }


    public ArrayList<Double> calculateRandomProfile(double step, double randomX1, double randomY1, double randomX2, double randomY2) {

        this.step = step;


        //
//        generateRandomCoordinates();

        this.x1 = randomX1;
        this.y1 = randomY1;
        this.x2 = randomX2;
        this.y2 = randomY2;
        //


        /** Расчет количества точек профиля */
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        this.distance = distance;
        int pointsCount = (int)(distance / step);

        ArrayList<Double> heights = new ArrayList(pointsCount);


        /** Расчет профиля высот */
        for(int i = 0; i <= pointsCount; i++) {

            double currentX = x1 + (x2 - x1) * i / pointsCount;
            double currentY = y1 + (y2 - y1) * i / pointsCount;

            heights.add((double)raster.getSample((int) currentX, (int) currentY, 0));
        }

        /** Добавляем высоту конечной точки, расстояние между конечной точкой и предыдущей к ней будет меньше 1 шага */
        heights.add((double) raster.getSample((int) x2, (int) y2, 0));

        return heights;
    }


    public ArrayList<Double> calculateProfile(double x1, double y1, double x2, double y2, double step) {	//double[]

        this.step = step;
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;


        /** Расчет количества точек профиля */
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        int pointsCount = (int)(distance / step);
        //heights = new double[pointsCount];

        ArrayList<Double> heights = new ArrayList(pointsCount);


        /** Расчет профиля высот */
        for(int i = 0; i < pointsCount; i++) {

            double currentX = x1 + (x2 - x1) * i / pointsCount;
            double currentY = y1 + (y2 - y1) * i / pointsCount;

            ///** Преобразование координат в индексы растра */
            //int rasterX = (int)(currentX / raster.getWidth());     //  .getPixelWidth());
            //int rasterY = (int)(currentY / raster.getHeight());    //  .getPixelHeight());
            //heights.add((double)raster.getSample(rasterX, rasterY, 0));


            /** Получение значения высоты */
            //heights[i] = raster.getSample(rasterX, rasterY, 0);

            heights.add((double)raster.getSample((int) currentX, (int) currentY, 0));
        }

        return heights;
    }


    public double[] calculateProfile(String geoTIFFPath, double x1, double y1, double x2, double y2, double step) throws IOException {

        this.random = new Random();

        this.step = step;
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;

        BufferedImage imageB = ImageIO.read(new File("E:\\work\\test\\2025\\12\\16\\map\\111.tif"));

        /** Получение данных высоты */
        Raster raster = imageB.getData();

        minX = raster.getMinX();
        minY = raster.getMinY();
        maxX = raster.getWidth();
        maxY = raster.getHeight();

        this.random = new Random();

        /** Расчет количества точек профиля */
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        int pointsCount = (int)(distance / step);
        double[] heights = new double[pointsCount];

        /** Расчет профиля высот */
        for(int i = 0; i < pointsCount; i++) {

            double currentX = x1 + (x2 - x1) * i / pointsCount;
            double currentY = y1 + (y2 - y1) * i / pointsCount;

            heights[i] = raster.getSample((int) currentX, (int) currentY, 0);


//            /** Преобразование координат в индексы растра */
//            int rasterX = (int)(currentX / raster.getWidth());
//            int rasterY = (int)(currentY / raster.getHeight());
//
//
//            /** Получение значения высоты */
//            heights[i] = raster.getSample(rasterX, rasterY, 0);


        }

        return heights;
    }


    public boolean generateRandomCoordinates() {

        int randomX1 = random.nextInt((int) maxX);
        int randomY1 = random.nextInt((int) maxY);
        int randomX2 = random.nextInt((int) maxX);
        int randomY2 = random.nextInt((int) maxY);

        double distance = Math.sqrt(Math.pow(randomX2 - randomX1, 2) + Math.pow(randomY2 - randomY1, 2));

        if(distance < step) {
            return generateRandomCoordinates();
        } else {

            this.x1 = randomX1;
            this.y1 = randomY1;
            this.x2 = randomX2;
            this.y2 = randomY2;

            return true;
        }

    }


    public double getStep() {return step;}
    public void setStep(double step) {this.step = step;}

    public double[] getHeights() {return heights;}
    public void setHeights(double[] heights) {this.heights = heights;}

    public double getX1() {return x1;}
    public void setX1(double x1) {this.x1 = x1;}

    public double getY1() {return y1;}
    public void setY1(double y1) {this.y1 = y1;}

    public double getX2() {return x2;}
    public void setX2(double x2) {this.x2 = x2;}

    public double getY2() {return y2;}
    public void setY2(double y2) {this.y2 = y2;}

    public double getMinX() {return minX;}
    public void setMinX(double minX) {this.minX = minX;}

    public double getMinY() {return minY;}
    public void setMinY(double minY) {this.minY = minY;}

    public double getMaxX() {return maxX;}
    public void setMaxX(double maxX) {this.maxX = maxX;}

    public double getMaxY() {return maxY;}
    public void setMaxY(double maxY) {this.maxY = maxY;}

    public ArrayList<Double> getHeightsList() {return heightsList;}
    public void setHeightsList(ArrayList<Double> heightsList) {this.heightsList = heightsList;}

    public double getDistance() {return distance;}
    public void setDistance(double distance) {this.distance = distance;}


    // Метод для получения высоты в конкретной точке профиля
    public double getHeightAt(int index) {
        if(index >= 0 && index < heights.length) {
            return heights[index];
        }
        return Double.NaN;
    }
}  