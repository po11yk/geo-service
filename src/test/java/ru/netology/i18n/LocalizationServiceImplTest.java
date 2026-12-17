package ru.netology.i18n;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;

public class LocalizationServiceImplTest {

    @Test
    public void testLocale_russia_returnsRussianGreeting() {
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();

        String result = localizationService.locale(Country.RUSSIA);

        Assertions.assertEquals("Добро пожаловать", result);
    }
}
