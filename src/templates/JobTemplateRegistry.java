package templates;

import java.util.HashMap;
import java.util.Map;

public class JobTemplateRegistry {

    private final Map<String, JobPrototype> registry = new HashMap<>();

    public void addTemplate(String key, JobPrototype template) {
        registry.put(key, template);
    }

    public JobPrototype getTemplate(String key) {
        return registry.get(key);
    }
}
