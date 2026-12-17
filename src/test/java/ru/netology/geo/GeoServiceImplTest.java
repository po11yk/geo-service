package ru.netology.geo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;

public class GeoServiceImplTest {

    @Test
    public void testByIp_russianSegment_returnsRussia() {
        GeoServiceImpl geoService = new GeoServiceImpl();

        Location location = geoService.byIp("172.123.12.19");

        Assertions.assertNotNull(location);
        Assertions.assertEquals(Country.RUSSIA, location.getCountry());
    }
}
