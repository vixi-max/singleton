package org.example;

import java.util.HashMap;
import java.util.Map;

public class DataAdapter {

    // Convertit InternalData en format attendu par l'API
    public Map<String, Object> adapt(InternalData data) {
        Map<String, Object> adapted = new HashMap<>();
        adapted.put("name", data.fullName);  // conversion clé "fullName" → "name"
        adapted.put("user_age", data.age);   // conversion clé "age" → "user_age"
        return adapted;
    }
}

