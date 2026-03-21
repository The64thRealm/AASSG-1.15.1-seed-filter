package com.the64threalm;

import kaptainwutax.mcutils.util.pos.CPos;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        SeedFilter seedFilter = new SeedFilter();

        // 21 is the maximum number of valid locations

        try {
            Scanner scanner = new Scanner(new File("src/seedsList.txt"));

            long currentSeed = 0;
            int currentChunkX = 0;
            int currentChunkZ = 0;
            boolean newStructureSeed = true;
            boolean passedStructureSeed = false;

            List<StructureRequirement> currentSeedStructureRequirements = new ArrayList<>();
            HashMap<CPos, List<StructureRequirement>> strongholdChecksPassed = new HashMap<>();

            while (scanner.hasNextLine()) {
                if (scanner.hasNext("v.*")) {
                    scanner.nextLine();
                    if (!newStructureSeed) {
                        newStructureSeed = true;
                    }
                    continue;
                }

                if (newStructureSeed) {
                    strongholdChecksPassed.clear();
                    currentSeedStructureRequirements.clear();

                    if (!scanner.hasNextLong()) {
                        continue;
                    }
                    currentSeed = scanner.nextLong();
                    currentChunkX = scanner.nextInt();
                    currentChunkZ = scanner.nextInt();

                    passedStructureSeed = seedFilter.filterStructures(currentSeed, currentSeedStructureRequirements);
                    newStructureSeed = false;
                }

                if (passedStructureSeed) {
                    passedStructureSeed = seedFilter.checkStrongholdLoot(currentSeed, new CPos(currentChunkX, currentChunkZ));

                    seedFilter.filterBiomes(currentSeed, new CPos(currentChunkX, currentChunkZ), structureRequirements);
                }

                scanner.nextLine();
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
