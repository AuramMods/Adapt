package art.arcane.adapt.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public final class GsonNbtSerializer {
    private static final Gson GSON = new GsonBuilder().create();
    private static final String JSON_KEY = "json";

    private GsonNbtSerializer() {
    }

    public static CompoundTag write(Object value) {
        CompoundTag tag = new CompoundTag();
        tag.putString(JSON_KEY, GSON.toJson(value));
        return tag;
    }

    public static <T> void readInto(CompoundTag tag, T target, Class<T> type) {
        if (!tag.contains(JSON_KEY, Tag.TAG_STRING)) {
            return;
        }

        T decoded = GSON.fromJson(tag.getString(JSON_KEY), type);
        if (decoded == null) {
            decoded = createDefault(type);
        }

        copyFields(decoded, target);
    }

    public static void copyFields(Object from, Object to) {
        Class<?> type = from.getClass();

        while (type != Object.class) {
            for (Field field : type.getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers)) {
                    continue;
                }

                field.setAccessible(true);
                try {
                    field.set(to, field.get(from));
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Unable to copy field " + field.getName(), e);
                }
            }

            type = type.getSuperclass();
        }
    }

    private static <T> T createDefault(Class<T> type) {
        try {
            Constructor<T> constructor = type.getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Type requires a no-arg constructor: " + type.getName(), e);
        }
    }
}
