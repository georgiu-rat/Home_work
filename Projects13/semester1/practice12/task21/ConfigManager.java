package semester1.practice12.task21;

import java.util.HashMap;

public class ConfigManager {
    private HashMap<String, String> params = new HashMap<>();
    public void setParam(String key, String value) {
        if (key == null || key.trim().isEmpty()) {
            return;
        }
        params.put(key, value);
    }
    public String getParam(String key, String defaultValue) {
        return params.getOrDefault(key, defaultValue);
    }
    public HashMap<String, String> getAllParamsCopy() {
        return new HashMap<>(this.params);
    }
}
