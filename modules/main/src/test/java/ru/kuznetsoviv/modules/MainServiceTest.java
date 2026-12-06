package ru.kuznetsoviv.modules;

import org.junit.jupiter.api.Test;
import ru.kuznetsoviv.modules.main.MainService;

public class MainServiceTest {

    @Test
    void testDataProcessing() {
        MainService.accept("important data");
    }

}
