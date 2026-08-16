package ru.netology.sender;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.i18n.LocalizationService;

import java.util.Map;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MessageSenderImplTest {

    @Mock
    private GeoService geoService;

    @Mock
    private LocalizationService localizationService;

    @InjectMocks
    private MessageSenderImpl messageSender;

    @Test
    void shouldSendEnglishMessageForUsIp() {
        String ip = "96.123.45.67";
        Location location = new Location(null, Country.USA, null, 0);

        when(geoService.byIp(ip)).thenReturn(location);
        when(localizationService.locale(Country.USA)).thenReturn("Welcome");

        // ✅ передаём Map с нужным заголовком
        Map<String, String> headers = Map.of("x-real-ip", ip);
        messageSender.send(headers);

        verify(geoService).byIp(ip);
        verify(localizationService, atLeastOnce()).locale(Country.USA);
    }

    @Test
    void shouldSendRussianMessageForRussianIp() {
        String ip = "172.16.0.1";
        Location location = new Location(null, Country.RUSSIA, null, 0);

        when(geoService.byIp(ip)).thenReturn(location);
        when(localizationService.locale(Country.RUSSIA)).thenReturn("Добро пожаловать");

        // ✅ передаём Map с нужным заголовком
        Map<String, String> headers = Map.of("x-real-ip", ip);
        messageSender.send(headers);

        verify(geoService).byIp(ip);
        verify(localizationService, atLeastOnce()).locale(Country.RUSSIA);
    }
}