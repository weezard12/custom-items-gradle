package nl.knokko.customitems.resourcepack;

import nl.knokko.customitems.MCVersions;

/**
 * The resource pack version of a year-based Minecraft release (26.1 and later): its major and minor number, as the
 * game's own version.json states them. A pack for such a release declares the major as its pack_format and the whole
 * version as its min_format and max_format. Both resource pack generators read it from here.
 */
public final class ResourcepackFormat {

    public final int major;
    public final int minor;

    private ResourcepackFormat(int major, int minor) {
        this.major = major;
        this.minor = minor;
    }

    /**
     * Returns the resource pack version of the given year-based release, or null for a release before 26.1 or one
     * that this version of the plug-in does not know yet.
     */
    public static ResourcepackFormat forYearRelease(int mcVersion) {
        if (MCVersions.getMajor(mcVersion) != 26) return null;
        switch (MCVersions.getMinor(mcVersion)) {
            case 1: return new ResourcepackFormat(84, 0);
            case 2: return new ResourcepackFormat(88, 0);
            case 3: return new ResourcepackFormat(97, 1);
            case 4: return new ResourcepackFormat(104, 0);
            default: return null;
        }
    }

    /**
     * The value of min_format and max_format in pack.mcmeta: the major alone when the minor is 0, and [major, minor]
     * otherwise.
     */
    public String toMetaValue() {
        return minor == 0 ? Integer.toString(major) : "[" + major + ", " + minor + "]";
    }

    @Override
    public String toString() {
        return major + "." + minor;
    }
}
