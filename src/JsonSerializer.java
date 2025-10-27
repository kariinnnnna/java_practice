import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

public class JsonSerializer {

    public static String toJson(Object obj) {
        if (obj == null) return "null";

        Map<String, String> jsonPairs = new LinkedHashMap<>();

        Class<?> c = obj.getClass();
        for (Field f : c.getDeclaredFields()) {
            JsonField jf = f.getAnnotation(JsonField.class);
            if (jf == null) continue;

            String jsonName = jf.name();
            f.setAccessible(true);
            try {
                Object value = f.get(obj);
                jsonPairs.put(jsonName, toJsonValue(value));
            } catch (IllegalAccessException e) {
                jsonPairs.put(jsonName, "null");
            }
        }

        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> e : jsonPairs.entrySet()) {
            if (!first) sb.append(", ");
            first = false;
            sb.append("\"").append(escape(e.getKey())).append("\": ").append(e.getValue());
        }
        sb.append("}");
        return sb.toString();
    }

    private static String toJsonValue(Object v) {
        if (v ==  null) return "null";
        if (v instanceof String) {
            return "\"" + escape((String) v) + "\"";
        }
        if (v instanceof Character) {
            return "\"" + escape(String.valueOf(v)) + "\"";
        }
        if (v instanceof Number || v instanceof Boolean) {
            return String.valueOf(v);
        }
        if (v.getClass().isEnum()) {
            return "\"" + escape(((Enum<?>) v).name()) + "\"";
        }

        return "\"" + escape(String.valueOf(v)) + "\"";
    }

    private static String escape(String s) {
        return s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
