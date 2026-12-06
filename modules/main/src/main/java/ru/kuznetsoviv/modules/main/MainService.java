package ru.kuznetsoviv.modules.main;

import ru.kuznetsoviv.modules.library.LibraryService;

public class MainService {

    public static void accept(String data) {
        System.out.println("Data: " + data + " is accepted!");
        LibraryService.process(data);
    }

}
