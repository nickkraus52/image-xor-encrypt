import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Main {
    public static void main(String[] args) {
        int[][] key = encrypt();
        decrypt(key);
    }

    public static int[][] generateKey(int height,int width){
        int[][] key = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                key[y][x] = (int) (Math.random() * 256); // Random value between 0 and 255
            }
        }

        return key;
    }

    public static int[][] imageToBits(BufferedImage img, int height, int width){
        int[][] imgBits = new int[height][width];

        for (int y = 0; y < imgBits.length; y++) {
            for (int x = 0; x < imgBits[0].length; x++) {
                imgBits[y][x] = (img.getRGB(x, y) & 0xFF) >= 128 ? 1 : 0;
            }
        }

        return imgBits;
    }

    public static BufferedImage bitsToImage(int[][] bits, int height, int width){
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_BINARY);

        

        return img;
    }
    public static int[][] xorOperation(int[][] imgBits, int[][] key,int height,int width){
        int[][] encryptedBits = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                encryptedBits[y][x] = imgBits[y][x] ^ key[y][x];
            }
        }

        return encryptedBits;
    }

    public static int[][] encrypt(){
        // Import Image
        BufferedImage original;
        try {
            original = ImageIO.read(new File("input.jpg"));
        } catch (IOException e) {
            System.out.println("Error loading image: " + e.getMessage());
            return null;
        }

        int height = original.getHeight();
        int width = original.getWidth();

        int[][] imgBits = imageToBits(original, height, width);
        int[][] key = generateKey(height, width);

        int[][] encryptedBits = xorOperation(imgBits, key, height, width);

        return key;
    }

    

}
