package net.countercraft.movecraft.util;

import net.countercraft.movecraft.MovecraftLocation;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.WorldBorder;
import org.junit.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WorldBorderTest {
    // A border of size 1000 centered on 0,0 spans -500.0 to 500.0, so it holds blocks -500 to 499
    private final World world = stub(World.class, "getWorldBorder",
            stub(WorldBorder.class, "getSize", 1000.0, "getCenter", new Location(null, 0, 0, 0)));

    @Test
    public void testBlocksInsideBorder() {
        assertTrue(within(-500, 0));
        assertTrue(within(499, 0));
        assertTrue(within(0, -500));
        assertTrue(within(0, 499));
    }

    @Test
    public void testBlocksOutsideBorder() {
        assertFalse(within(-501, 0));
        assertFalse(within(500, 0));
        assertFalse(within(0, -501));
        assertFalse(within(0, 500));
    }

    private boolean within(int x, int z) {
        return MathUtils.withinWorldBorder(world, new MovecraftLocation(x, 64, z));
    }

    private static <T> T stub(Class<T> type, Object... methodsAndValues) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, (proxy, method, args) -> {
            for (int i = 0; i < methodsAndValues.length; i += 2) {
                if (method.getName().equals(methodsAndValues[i]))
                    return methodsAndValues[i + 1];
            }
            throw new UnsupportedOperationException(method.getName());
        }));
    }
}
