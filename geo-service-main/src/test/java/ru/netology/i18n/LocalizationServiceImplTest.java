package ru.netology.i18n;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LocalizationServiceImplTest {

    private final LocalizationService localizationService = new LocalizationServiceImpl();

    @Test
    void shouldReturnRussianMessageForRussia() {
        String result = localizationService.locale(Country.RUSSIA);
        assertEquals("Добро пожаловать", result);
    }

    @Test
    void shouldReturnEnglishMessageForUsa() {
        String result = localizationService.locale(Country.USA);
        assertEquals("Welcome", result);
    }

    @Test
    void shouldReturnEnglishMessageForOtherCountry() {
        String result = localizationService.locale(Country.GERMANY);
        assertEquals("Welcome", result);
    }
}