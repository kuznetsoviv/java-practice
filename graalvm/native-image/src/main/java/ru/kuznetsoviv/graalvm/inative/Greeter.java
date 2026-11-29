package ru.kuznetsoviv.graalvm.inative;

public class Greeter {

    public String sayHello(String name) {
        return "Hello from Native Image, " + name + "!";
    }

}
