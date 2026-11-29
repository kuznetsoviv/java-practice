package ru.kuznetsoviv.graalvm.inative;

import java.lang.reflect.Method;

public class Main {

    public static void main(String[] args) throws Exception {
        String className = args.length > 0 ? args[0] : "ru.kuznetsoviv.graalvm.inative.Greeter";
        Class<?> clazz = Class.forName(className);
        Object instance = clazz.getDeclaredConstructor().newInstance();
        Method method = clazz.getMethod("sayHello", String.class);

        System.out.println(method.invoke(instance, "GraalVM"));
    }

}
