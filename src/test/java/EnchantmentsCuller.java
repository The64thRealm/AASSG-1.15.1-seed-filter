import java.io.*;
import java.util.*;

public class EnchantmentsCuller
{
    public static void main(String[] args)
    {
        Map<String, Integer> enchantmentAndMaxLevel = new TreeMap<>();

        Scanner scanner = null;

        try {
            scanner = new Scanner(new File("src/receivedEnchants.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            enchantmentAndMaxLevel.put(parts[0], Math.max(enchantmentAndMaxLevel.getOrDefault(parts[0], 0), Integer.parseInt(parts[1])));
        }

        File outFile = new File("src/possibleEnchantments.txt");
        if (!outFile.exists()) {
            try {
                if (!outFile.createNewFile()) {
                    System.out.println("Could not create file");
                    return;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        try (FileWriter out = new FileWriter(outFile)) {
            try (BufferedWriter writer = new BufferedWriter(out)) {
                for (Map.Entry<String, Integer> kvp : enchantmentAndMaxLevel.entrySet()) {
                    writer.write(kvp.getKey() + " " + kvp.getValue() + "\n");
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
