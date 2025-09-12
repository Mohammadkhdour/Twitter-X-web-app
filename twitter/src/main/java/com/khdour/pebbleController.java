package com.khdour;

import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import io.pebbletemplates.pebble.loader.ClasspathLoader;

import com.google.inject.Inject;
import com.google.inject.name.Named;

import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.template.PebbleTemplate;

public class pebbleController {
    Map<String, Object> context = new HashMap<>();

    PebbleEngine engine = new PebbleEngine.Builder().loader(new ClasspathLoader()).build();
    PebbleTemplate compiledTemplate;
    Writer writer;
    String template;

    public pebbleController(String template) {
            this.template = template;
    }

    public String render(Map<String, Object> context) {
        compiledTemplate = engine.getTemplate(template);
        writer = new StringWriter();
        try {
            compiledTemplate.evaluate(writer, context);
        } catch (Exception e) {
            e.printStackTrace();
        }

        String output = writer.toString();
        return output;

    }
}
