package pasajerosquito.gob.ec.zone_manager.constants;

public final class GlobalConstant {
    public static final String API = "/api";
    public static final String API_VERSION = "/v1";
    public static final String API_URL = API + API_VERSION;
    public static final String CORRIDOR_PATH = API_URL + "/corridors";
    public static final String FLEET_PATH = API_URL + "/fleets";
    public static final String PARISH_PATH = API_URL + "/parishes";
    public static final String STOP_PATH = API_URL + "/stops";
    public static final String ZONAL_ADMINISTRATION_PATH = API_URL + "/zonal_administrations";
    public static final String NEIGBORHOOD_PATH = API_URL + "/neighborhoods";

    private GlobalConstant() {
    }
}
