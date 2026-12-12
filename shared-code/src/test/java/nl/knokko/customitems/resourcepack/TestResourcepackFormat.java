package nl.knokko.customitems.resourcepack;

import org.junit.jupiter.api.Test;

import static nl.knokko.customitems.MCVersions.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestResourcepackFormat {

    // The values are the resource_major and resource_minor of each release's version.json.
    @Test
    public void testYearReleasesUseTheGamesOwnPackVersion() {
        assertFormat(VERSION26_1_0, 84, 0, "84");
        assertFormat(VERSION26_1_2, 84, 0, "84");
        assertFormat(VERSION26_2, 88, 0, "88");
        assertFormat(VERSION26_3, 97, 1, "[97, 1]");
        assertFormat(VERSION26_4, 104, 0, "104");
    }

    @Test
    public void testOlderAndUnknownReleasesHaveNoYearFormat() {
        assertNull(ResourcepackFormat.forYearRelease(VERSION1_21_11));
        assertNull(ResourcepackFormat.forYearRelease(VERSION1_12_2));
        assertNull(ResourcepackFormat.forYearRelease(version(26, 5, 0)));
    }

    @Test
    public void testEveryYearReleaseTheGeneratorsSupportHasAFormat() {
        for (int version : SUPPORTED_VERSIONS) {
            if (getMajor(version) >= 26) {
                assertNotNull(ResourcepackFormat.forYearRelease(version), createString(version));
            }
        }
    }

    private static void assertFormat(int mcVersion, int major, int minor, String metaValue) {
        ResourcepackFormat format = ResourcepackFormat.forYearRelease(mcVersion);
        assertNotNull(format);
        assertEquals(major, format.major);
        assertEquals(minor, format.minor);
        assertEquals(metaValue, format.toMetaValue());
    }
}
