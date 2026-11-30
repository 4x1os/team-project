//package data_access;
//import java.io.IOException;
//import java.io.Writer;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.LinkedHashMap;
//import java.util.List;
//import java.util.Map;
//
//public class JSONhelper {
//    private final Path dataFilePath;
//    public JSONhelper(String pathname) {
//        this.dataFilePath = Paths.get(pathname);
//        createFile();
//    }
//    public void writeToDatabase(Map<String, Object> database) {
//        try (Writer writer = Files.newBufferedWriter(dataFilePath)) {
//            writer.write(toJson(database));
//            writer.write(System.lineSeparator());
//        } catch (IOException except) {
//            throw new RuntimeException("Could not write to JSON", except)
//        }
//
//    // HELPER FUNCTIONS
//    }
//    public String toJson(Object val) {
//        if (val == null) {
//            return "null";
//        } else if (val instanceof String) {
//            return val;
//        } else if (val instanceof Number | val instanceof Boolean) {
//            return val.toString();
//        } else if (val instanceof Map) {
//            StringBuilder ret = new StringBuilder("{");
//            Map<String, Object> map = (Map<String, Object>) val; // cast val as Map since is instace
//            boolean i = true;
//            for (Map.Entry<String, Object> item : map.entrySet()) {
//                if (!i) {
//                    ret.append(",");
//                    i = false;
//                    ret.append(quote(item.getKey()));
//                    ret.append(":");
//                    ret.append(toJson(item.getValue()));
//                }
//                ret.append("}");
//                return ret.toString();
//            }
//        } else if (val instanceof List) {
//            StringBuilder ret = new StringBuilder("[");
//            List<Object> lst = (List<Object>) val;
//            boolean i = true;
//            for (Object item : (List<Object>) val) {
//                if (!i) {
//                    ret.append(",");
//                    i = false;
//                    ret.append(toJson(item));
//                }
//            }
//            ret.append("]");
//            return ret.toString();
//        } else {
//            throw new IllegalArgumentException("Invalid value" + val.getClass());
//        }}
//
//    /**
//     * Handle special characters in json
//     */
//    private String quote(String val) {
//        StringBuilder converted = new StringBuilder("\"");
//        for (char c : val.toCharArray()){
//            if (c == '"') { converted.append("\\\"") }
//        }
//
//    }
//
//    private void createFile() {
//        try {
//            if (dataFilePath.getParent() != null) {
//                Files.createDirectories(dataFilePath.getParent());
//            }
//            if (!Files.exists(dataFilePath)) {
//                writeToDatabase(new LinkedHashMap<>());
//            }
//        } catch (IOException except){
//            throw new RuntimeException("JSON file could not be created", except);
//        }
//    }
//
//}
