package dev.lukiiy.mosaic;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class MosaicPlugins { // registry, ig
    private static final Map<String, List<String>> MOSAIC = new ConcurrentHashMap<>(); // plugins that have mixin
    private static final Set<String> BLOCKED = ConcurrentHashMap.newKeySet();
    private static final Set<String> SHARED = ConcurrentHashMap.newKeySet();
    private static volatile @Nullable Function<String, Class<?>> pluginLookup;
    private static final ThreadLocal<Boolean> LOOKING = new ThreadLocal<>();

    private MosaicPlugins() {

    }

    static void register(final @NonNull String plugin, final @NonNull List<String> configs) {
        MOSAIC.put(plugin, configs);
    }

    static void block(final @NonNull String plugin, final @NonNull String reason) {
        BLOCKED.add(plugin);

        MosaicMixinService.LOGGER.warn("[Mosaic] not loading plugin '" + plugin + "': " + reason);
    }

    public static boolean is(final @NonNull String plugin) {
        return MOSAIC.containsKey(plugin);
    }

    public static boolean isBlocked(final @NonNull String plugin) {
        return BLOCKED.contains(plugin);
    }

    public static @NonNull List<String> configsOf(final @NonNull String plugin) {
        return MOSAIC.getOrDefault(plugin, List.of());
    }

    static @NonNull String ownerOf(final @NonNull String config) {
        return MOSAIC.entrySet().stream().filter(e -> e.getValue().contains(config)).map(Map.Entry::getKey).findFirst().orElse("Mosaic");
    }

    static void share(final @NonNull String pkg) {
        SHARED.add(pkg + ".");
    }

    static @NonNull String @NonNull [] shared() {
        return SHARED.toArray(String @NonNull []::new);
    }

    /** Launcher & paper bridge */
    public static void setPluginLookup(@Nullable Function<String, @Nullable Class<?>> lookup) {
        pluginLookup = lookup;
    }

    /** Finds a class through the loader. Returns null if the class isn't found or already looking (becasue it would probably cause an infinite loop here) */
    static @Nullable Class<?> findPluginClass(final String name) {
        Function<String, @Nullable Class<?>> lookup = pluginLookup;

        if (lookup == null || LOOKING.get() != null) return null;
        LOOKING.set(Boolean.TRUE);

        try {
            return lookup.apply(name);
        } finally {
            LOOKING.remove();
        }
    }
}
