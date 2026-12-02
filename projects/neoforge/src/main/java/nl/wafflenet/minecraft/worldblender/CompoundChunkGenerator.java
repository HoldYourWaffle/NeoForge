package nl.wafflenet.minecraft.worldblender;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class CompoundChunkGenerator extends ChunkGenerator {
    private final List<ChunkGenerator> generators;

    public CompoundChunkGenerator(List<ChunkGenerator> generators) {
        // JANK force public
        this(generators.getFirst().getBiomeSource(), generators.getFirst().generationSettingsGetter, generators);
    }

    public CompoundChunkGenerator(BiomeSource biomeSource, Function<Holder<Biome>, BiomeGenerationSettings> generationSettingsGetter, List<ChunkGenerator> generators) {
        super(biomeSource, generationSettingsGetter);
        this.generators = generators;
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        // STUB
        return null;
    }

    @Override
    public void spawnOriginalMobs(WorldGenRegion worldGenRegion) {
        // STUB
    }

    @Override
    public int getGenDepth() {
        // STUB
        return 0;
    }

    @Override
    public CompletableFuture<ChunkAccess> buildTerrain(ChunkAccess chunk, Blender blender, RandomState randomState, StructureManager structureManager, BiomeManager biomeManager, @Nullable WorldGenRegion carverBiomeRegion, Set<Holder<Biome>> possibleBiomes) {
        // STUB
        return null;
    }

    @Override
    public int getSeaLevel() {
        return this.generators.getFirst().getSeaLevel();
    }

    @Override
    public int getMinY() {
        return this.generators.getFirst().getMinY();
    }

    @Override
    public int getBaseHeight(int x, int z, Heightmap.Types type, LevelHeightAccessor heightAccessor, RandomState randomState) {
        // STUB
        return 0;
    }

    @Override
    public NoiseColumn getBaseColumn(int x, int z, LevelHeightAccessor heightAccessor, RandomState randomState) {
        // STUB
        return null;
    }

    @Override
    public void addDebugScreenInfo(List<String> result, RandomState randomState, BlockPos feetPos, SamplerContext samplerContext) {
        // STUB
    }

}
