import com.the64threalm.ProjectSettings;
import kaptainwutax.biomeutils.source.BiomeSource;
import kaptainwutax.featureutils.loot.ChestContent;
import kaptainwutax.featureutils.loot.item.ItemStack;
import kaptainwutax.featureutils.structure.DesertPyramid;
import kaptainwutax.featureutils.structure.generator.Generator;
import kaptainwutax.featureutils.structure.generator.structure.DesertPyramidGenerator;
import kaptainwutax.mcutils.rand.ChunkRand;
import kaptainwutax.mcutils.state.Dimension;
import kaptainwutax.mcutils.util.data.Pair;
import kaptainwutax.mcutils.util.pos.CPos;
import kaptainwutax.terrainutils.TerrainGenerator;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Random;

// I got this really weird / funny error that I couldn't generate thorns enchants from desert temples
public class LootEnchantmentTest {
    public static void main(String[] args) {
        long seed = new Random().nextLong();
        int radius = 1000;

        BiomeSource biomeSource = BiomeSource.of(Dimension.OVERWORLD, ProjectSettings.VERSION, seed);
        TerrainGenerator terrainGenerator = TerrainGenerator.of(Dimension.OVERWORLD, biomeSource);
        Generator structureGenerator = new DesertPyramidGenerator(ProjectSettings.VERSION);
        ChunkRand rand = new ChunkRand();
;
        DesertPyramid temple = new DesertPyramid(ProjectSettings.VERSION);

        File outFile = new File("src/receivedEnchants.txt");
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
                for (int regionX = 0; regionX < radius; regionX++) {
                    for (int regionZ = 0; regionZ < radius; regionZ++) {

                        CPos templeLoc = temple.getInRegion(seed, regionX, regionZ, rand);

                        structureGenerator.generate(terrainGenerator, templeLoc, rand);
                        List<ChestContent> chests = temple.getLoot(seed, structureGenerator, rand, false);

                        for (ChestContent chest : chests) {
                            for (ItemStack stack : chest.getItems()) {
                                if (!stack.getItem().getEnchantments().isEmpty()) {
                                    for (Pair<String, Integer> enchantment : stack.getItem().getEnchantments()) {
                                        writer.write(String.format("%s %d\n", enchantment.getFirst(), enchantment.getSecond()));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
