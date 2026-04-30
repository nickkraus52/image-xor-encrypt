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
                key[y][x] = (int) (Math.random() > 0.5 ? 1 : 0);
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
        
        for (int y = 0; y < bits.length; y++) {
            for (int x = 0; x < bits[0].length; x++) {
                img.setRGB(x, y, bits[y][x] == 1 ? 0xFFFFFF : 0x000000);
            }
        }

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
        BufferedImage original;
        try {
            original = ImageIO.read(new File("input.jpg"));
        } catch (IOException e) {
            System.out.println("Error loading image: " + e.getMessage());
            return null;
        }

        // Dimensions
        int height = original.getHeight();
        int width = original.getWidth();

        // Image and Key Bit Arrays
        int[][] imageBits = imageToBits(original, height, width);
        int[][] key = generateKey(height, width);

        // Key Image
        BufferedImage keyImage = bitsToImage(key, height, width);
        try {
            ImageIO.write(keyImage, "png", new File("key.png"));
        } catch (IOException e) {
            System.out.println("Error saving key image: " + e.getMessage());
        }

        // Original Encrypted Image
        int[][] encryptedBits = xorOperation(imageBits, key, height, width);
        BufferedImage encryptedImage = bitsToImage(encryptedBits, height, width);

        // Export Encrypted Image
        File outputFile = new File("encrypted.jpg");
        try {
            ImageIO.write(encryptedImage, "jpg", outputFile);
        } catch (IOException e) {
            System.out.println("Error saving encrypted image: " + e.getMessage());
        }

        return key;
    }

    public static void decrypt(int[][] key){
        BufferedImage encrypted;
        try {
            encrypted = ImageIO.read(new File("encrypted.jpg"));
        } catch (IOException e) {
            System.out.println("Error loading encrypted image: " + e.getMessage());
            return;
        }

        // Dimensions
        int height = encrypted.getHeight();
        int width = encrypted.getWidth();

        // Decrypt 
        int[][] encryptedBits = imageToBits(encrypted, height, width);
        int[][] decryptedBits = xorOperation(encryptedBits, key, height, width);
        BufferedImage decryptedImage = bitsToImage(decryptedBits, height, width);

        // Export
        File outputFile = new File("decrypted.png");
        try {
            ImageIO.write(decryptedImage, "jpg", outputFile);
        } catch (IOException e) {
            System.out.println("Error saving decrypted image: " + e.getMessage());
        }
        
    }
}
