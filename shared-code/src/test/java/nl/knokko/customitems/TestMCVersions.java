package nl.knokko.customitems;

import nl.knokko.customitems.item.VMaterial;
import nl.knokko.customitems.drops.VBiome;
import nl.knokko.customitems.drops.VBlockType;
import nl.knokko.customitems.drops.VEntityType;
import nl.knokko.customitems.damage.VRawDamageSource;
import nl.knokko.customitems.effect.VEffectType;
import nl.knokko.customitems.particle.VParticle;
import nl.knokko.customitems.sound.VSoundType;
import nl.knokko.customitems.recipe.VFuel;
import nl.knokko.customitems.recipe.VFurnaceInput;
import org.junit.jupiter.api.Test;

import static nl.knokko.customitems.MCVersions.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestMCVersions {

    @Test
    public void testYearBasedVersionParsingAndFormatting() {
        assertEquals(VERSION26_1_2, parseVersion("26.1.2"));
        assertEquals(VERSION26_1_2, parseVersion("git-Paper-61 (MC: 26.1.2)"));
        assertEquals("26.1.2", createString(VERSION26_1_2));
        assertEquals(26, getMajor(VERSION26_1_2));
        assertEquals(1, getMinor(VERSION26_1_2));
        assertEquals(2, getPatch(VERSION26_1_2));
        assertEquals(VERSION26_2, parseVersion("26.2"));
        assertEquals(VERSION26_2, parseVersion("git-Paper-87 (MC: 26.2)"));
        assertEquals("26.2", createString(VERSION26_2));
        assertEquals(VERSION26_3, parseVersion("26.3"));
        assertEquals(VERSION26_3, parseVersion("26.3.0"));
        assertEquals(VERSION26_3, parseVersion("26.3-200-09ee222 (MC: 26.3)"));
        assertEquals("26.3", createString(VERSION26_3));
        assertEquals(VERSION26_4, parseVersion("26.4"));
        assertEquals(VERSION26_4, parseVersion("26.4.0"));
        assertEquals(VERSION26_4, parseVersion("26.4-64-fa1a15d (MC: 26.4)"));
        assertEquals("26.4", createString(VERSION26_4));
    }

    @Test
    public void testLatestBoundsIncludeMinecraft264() {
        assertEquals(VERSION26_4, LAST_VERSION);
        assertEquals(VERSION1_21_11, normalizeUpperBound(VERSION1_21));
        assertEquals(VERSION26_4, normalizeUpperBound(VERSION26));
        assertEquals(VERSION26_4, normalize(26));
        assertEquals(VERSION26_2, normalizeUpperBound(VERSION26_2));
        assertEquals(VERSION26_3, normalizeUpperBound(VERSION26_3));
        assertTrue(isSupported(VERSION26_1_2));
        assertTrue(isSupported(VERSION26_2));
        assertTrue(isSupported(VERSION26_3));
        assertTrue(isSupported(VERSION26_4));
        assertFalse(isSupported(version(26, 4, 1)));
        assertFalse(isSupported(version(26, 5, 0)));
    }

    @Test
    public void testMinecraft2612RegistryEntries() {
        assertEquals(VERSION26_1_0, VMaterial.GOLDEN_DANDELION.firstVersion);
        assertEquals(VERSION26_4, VMaterial.GOLDEN_DANDELION.lastVersion);
        assertEquals(VERSION26_1_0, VMaterial.POTTED_GOLDEN_DANDELION.firstVersion);
        assertEquals(VERSION26_1_0, VParticle.PAUSE_MOB_GROWTH.firstVersion);
        assertEquals(VERSION26_1_0, VParticle.RESET_MOB_GROWTH.firstVersion);
        assertEquals(VERSION26_1_0, VSoundType.item_golden_dandelion_use.firstVersion);
        assertEquals(VERSION26_4, VMaterial.STONE.lastVersion);
    }

    @Test
    public void testMinecraft262RegistryEntries() {
        assertEquals(VERSION26_2, VMaterial.CINNABAR.firstVersion);
        assertEquals(VERSION26_2, VMaterial.MUSIC_DISC_BOUNCE.firstVersion);
        assertEquals(VERSION26_2, VBlockType.SULFUR_SPIKE.firstVersion);
        assertEquals(VERSION26_2, VEntityType.SULFUR_CUBE.firstVersion);
        assertEquals(VERSION26_2, VBiome.sulfur_caves.firstVersion);
        assertEquals(VERSION26_2, VParticle.NOXIOUS_GAS.firstVersion);
        assertEquals(VERSION26_2, VRawDamageSource.SULFUR_CUBE_HOT.minVersion);
        assertEquals("sulfur_cube_hot", VRawDamageSource.SULFUR_CUBE_HOT.rawName);
        assertEquals(VERSION26_2, VSoundType.entity_sulfur_cube_bounce.firstVersion);
        assertEquals("entity.sulfur_cube.bounce", VSoundType.entity_sulfur_cube_bounce.key);
        assertEquals(VERSION26_4, VMaterial.CINNABAR.lastVersion);
        assertEquals(VERSION26_4, VBlockType.SULFUR_SPIKE.lastVersion);
        assertEquals(VERSION26_4, VEntityType.SULFUR_CUBE.lastVersion);
        assertEquals(VERSION26_4, VBiome.sulfur_caves.lastVersion);
        assertEquals(VERSION26_4, VParticle.NOXIOUS_GAS.lastVersion);
        assertEquals(VERSION26_4, VRawDamageSource.SULFUR_CUBE_HOT.maxVersion);
        assertEquals(VERSION26_4, VSoundType.entity_sulfur_cube_bounce.lastVersion);
    }

    @Test
    public void testMinecraft263RegistryEntries() {
        assertEquals(VERSION26_3, VMaterial.POPLAR_PLANKS.firstVersion);
        assertEquals(VERSION26_3, VMaterial.WHITE_CUSHION.firstVersion);
        assertEquals(VERSION26_3, VMaterial.BURIED_TREASURE_MAP.firstVersion);
        assertEquals(1, VMaterial.POPLAR_BOAT.maxStackSize);
        assertEquals(16, VMaterial.POPLAR_SIGN.maxStackSize);
        assertEquals(16, VMaterial.STRAW_BED.maxStackSize);
        assertEquals(16, VMaterial.WHITE_CUSHION.maxStackSize);
        assertEquals(64, VMaterial.BURIED_TREASURE_MAP.maxStackSize);
        assertEquals(VERSION26_3, VBlockType.STRAW_BED.firstVersion);
        assertEquals(VERSION26_3, VBlockType.RED_WOOL_STAIRS.firstVersion);
        assertEquals(VERSION26_3, VBlockType.BLUE_CONCRETE_SLAB.firstVersion);
        assertEquals(VERSION26_3, VEntityType.CUSHION.firstVersion);
        assertEquals(VERSION26_3, VEntityType.POPLAR_BOAT.firstVersion);
        assertEquals(VERSION26_3, VBiome.dappled_forest.firstVersion);
        assertEquals(VERSION26_3, VParticle.RED_POPLAR_LEAVES.firstVersion);
        assertEquals(VERSION26_3, VSoundType.entity_cushion_sit.firstVersion);
        assertEquals("entity.cushion.sit", VSoundType.entity_cushion_sit.key);
        assertEquals(VERSION26_3, VFuel.POPLAR_PLANKS.firstVersion);
        assertEquals(VERSION26_3, VFuel.RED_WOOL_SLAB.firstVersion);
        assertEquals(VERSION26_3, VFurnaceInput.POPLAR_LOG.firstVersion);
        assertEquals(VERSION26_3, VFurnaceInput.RED_POPLAR_LEAVES.firstVersion);
    }

    @Test
    public void testMinecraft264RegistryEntries() {
        assertEquals(VERSION26_4, VMaterial.ICICLE.firstVersion);
        assertEquals(VERSION26_4, VMaterial.SNOW_BRICKS.firstVersion);
        assertEquals(VERSION26_4, VMaterial.POLISHED_CALCITE_BRICK_WALL.firstVersion);
        assertEquals(16, VMaterial.ICE_BALL.maxStackSize);
        assertEquals(1, VMaterial.MUSIC_DISC_FLURRY.maxStackSize);
        assertEquals(64, VMaterial.FROSTBITE_SPAWN_EGG.maxStackSize);
        assertEquals(VERSION26_4, VBlockType.BRITTLE_ICE.firstVersion);
        assertEquals(VERSION26_4, VBlockType.ICE_CRYSTAL.firstVersion);
        assertEquals(VERSION26_4, VEntityType.FROSTBITE.firstVersion);
        assertEquals(VERSION26_4, VEntityType.ICE_BALL.firstVersion);
        assertEquals(VERSION26_4, VBiome.ice_caves.firstVersion);
        assertEquals(VERSION26_4, VParticle.FREEZING.firstVersion);
        assertEquals(VERSION26_4, VEffectType.freezing.firstVersion);
        assertEquals(VERSION26_4, VSoundType.block_icicle_land.firstVersion);
        assertEquals("block.icicle.land", VSoundType.block_icicle_land.key);
        assertEquals(VERSION26_4, VSoundType.music_disc_flurry.firstVersion);
        assertEquals(VERSION26_4, VMaterial.POPLAR_PLANKS.lastVersion);
    }

    @Test
    public void testMinecraft264RemovedEntriesEndAt263() {
        assertEquals(VERSION26_3, VParticle.ITEM_SNOWBALL.lastVersion);
        assertEquals(VERSION26_3, VSoundType.intentionally_empty.lastVersion);
    }
}
