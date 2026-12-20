package es.metroideus.resource_service.util.geo;

import es.metroideus.resource_service.dto.LocationDTO;

public class GeoUtil {

    private GeoUtil(){}

    private static final double EARTH_RADIUS_METERS = 6_371_000;

    public static int calculateDistance(
            LocationDTO location1,
            LocationDTO location2) {

        double lat1 = Math.toRadians(location1.getLatitude());
        double lat2 = Math.toRadians(location2.getLatitude());

        double deltaLat = Math.toRadians(location2.getLatitude() - location1.getLatitude());
        double deltaLon = Math.toRadians(location2.getLongitude() - location2.getLatitude());

        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return (int)( EARTH_RADIUS_METERS * c) / 1000;
    }
}
