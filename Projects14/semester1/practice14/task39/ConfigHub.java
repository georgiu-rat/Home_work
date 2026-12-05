package semester1.practice14.task39;

import java.util.*;
import java.util.concurrent.*;

public class ConfigHub {
    private final EnumMap<Environment, ConcurrentHashMap<String, String>> configs =
            new EnumMap<>(Environment.class);
    public ConfigHub() {
        for (Environment env : Environment.values()) {
            configs.put(env, new ConcurrentHashMap<>());
        }
    }
    public void setConfig(Environment env, String key, String value) {
        if (env == null || key == null || value == null) {
            return;
        }
        configs.get(env).put(key, value);
    }
    public String getConfig(Environment env, String key, String fallback) {
        if (env == null || key == null) {
            return fallback;
        }
        ConcurrentHashMap<String, String> envMap = configs.get(env);
        if (envMap == null) {
            return fallback;
        }
        return envMap.getOrDefault(key, fallback);
    }
    public Properties exportAsProperties(Environment env) {
        Properties props = new Properties();
        if (env == null) {
            return props;
        }
        ConcurrentHashMap<String, String> envMap = configs.get(env);
        if (envMap != null) {
            for (Map.Entry<String, String> entry : envMap.entrySet()) {
                props.setProperty(entry.getKey(), entry.getValue());
            }
        }
        return props;
    }
}
