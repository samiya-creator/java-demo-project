package dev.learnjava;

import dev.learnjava.oop.Person;
import java.lang.annotation.*;
import java.lang.reflect.Field;

public final class ReflectionDemo {
    private ReflectionDemo() {}
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface LabTopic { String value(); }

    @LabTopic("runtime metadata")
    static class AnnotatedSample { private String secret = "reflection"; }

    public static void run() {
        BasicsDemo.heading("14. Annotations and reflection");
        LabTopic topic = AnnotatedSample.class.getAnnotation(LabTopic.class);
        System.out.println("annotation=" + topic.value());
        for (Field field : AnnotatedSample.class.getDeclaredFields()) {
            System.out.println("field=" + field.getName() + ", type=" + field.getType().getSimpleName());
        }
        System.out.println("Person methods=" + Person.class.getDeclaredMethods().length);
    }
}
