package pl.mamcarz.fem.io;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageExporter {

    private ImageExporter() {
        throw new IllegalStateException("Utility class!");
    }

    public static void exportToPNG(double[][][] history, double minT, double maxT) {
        int steps = history.length;
        int nW = history[0].length;
        int nH = history[0][0].length;

        // Skalowanie: 1 węzeł = kwadrat 20x20 pikseli
        int CELL_SIZE = 20;
        int width = nW * CELL_SIZE;
        int height = nH * CELL_SIZE;

        // Tworzymy folder na wyniki (jeśli nie istnieje)
        File dir = new File("out_frames");
        if (!dir.exists()) {
            dir.mkdir();
        }

        System.out.println("Generowanie klatek PNG...");

        for (int s = 0; s < steps; s++) {
            // Tworzymy pustą bitmapę (płótno)
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = image.createGraphics();

            for (int i = 0; i < nW; i++) {
                for (int j = 0; j < nH; j++) {
                    double temp = history[s][i][j];

                    // Pobieramy kolor na podstawie temperatury
                    Color color = getColorForTemperature(temp, minT, maxT);
                    g2d.setColor(color);

                    // Rysujemy kwadrat. 
                    // Uwaga: W grafice 2D punkt (0,0) to lewy GÓRNY róg ekranu.
                    // W MES (0,0) to zazwyczaj lewy DOLNY róg. 
                    // Dlatego obracamy oś Y: (nH - 1 - j)
                    int x = i * CELL_SIZE;
                    int y = (nH - 1 - j) * CELL_SIZE;

                    g2d.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                }
            }
            g2d.dispose(); // Zwalniamy zasoby graficzne

            // Zapis do pliku
            try {
                // Formatowanie nazwy z zerami wiodącymi (np. frame_0005.png), 
                // żeby łatwo złożyć to w GIFa programem z zewnątrz
                String fileName = String.format("out_frames/frame_%04d.png", s);
                ImageIO.write(image, "PNG", new File(fileName));
            } catch (IOException e) {
                System.err.println("Błąd zapisu pliku: " + e.getMessage());
            }
        }
        System.out.println("Zapisano " + steps + " obrazków w folderze /out_frames!");
    }

    // Prosty mapper Temperatury na Kolor (tzw. Heatmapa)
    private static Color getColorForTemperature(double temp, double minT, double maxT) {
        if (maxT == minT) return Color.GREEN; // Zabezpieczenie przed błędem dzielenia przez 0

        // Obcinamy wartości z kosmosu (clamp)
        double t = Math.max(minT, Math.min(maxT, temp));

        // Normalizacja temperatury do wartości od 0.0 do 1.0
        double normalized = (t - minT) / (maxT - minT);

        // Używamy modelu kolorów HSB (Hue, Saturation, Brightness)
        // Hue = 0.66 to kolor Niebieski, Hue = 0.0 to kolor Czerwony
        float hue = (float) (0.66 - (normalized * 0.66));

        return Color.getHSBColor(hue, 1.0f, 1.0f);
    }
}