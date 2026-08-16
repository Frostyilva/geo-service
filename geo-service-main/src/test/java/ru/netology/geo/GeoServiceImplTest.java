package ru.netology.geo;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;

import static org.junit.jupiter.api.Assertions.*;

public class GeoServiceImplTest {

    private final GeoService geoService = new GeoServiceImpl();

    @Test
    void shouldReturnRussiaForMoscowIp() {
        Location location = geoService.byIp("172.0.32.11");

        assertNotNull(location);
        assertEquals(Country.RUSSIA, location.getCountry());
        assertEquals("Moscow", location.getCity());
    }

    @Test
    void shouldReturnRussiaForIpStartingWith172() {
        Location location = geoService.byIp("172.123.45.67");

        assertNotNull(location);
        assertEquals(Country.RUSSIA, location.getCountry());
        assertEquals("Moscow", location.getCity());
    }

    @Test
    void shouldReturnUsaForNewYorkIp() {
        Location location = geoService.byIp("96.44.183.149");

        assertNotNull(location);
        assertEquals(Country.USA, location.getCountry());
        assertEquals("New York", location.getCity());
    }

    @Test
    void shouldReturnUsaForIpStartingWith96() {
        Location location = geoService.byIp("96.123.45.67");

        assertNotNull(location);
        assertEquals(Country.USA, location.getCountry());
        assertEquals("New York", location.getCity());
    }
}