package org.txf.baxianadminservice.map.constant;

/**
 * 存放与地图相关的常量类
 */
public class MapConstants {
    /**
     * 城市级别的常亮
     */
    public static String REGION_CITY_LEVEL = "2";

    /**
     * 城市列表的缓存kye
     */
    public static String MAP_CITY_KEY = "map:cityList";

    /**
     * 存A-Z的城市列表的缓存key
     */
    public static String MAP_CITY_PINYIN_KEY = "map:cityListPinYin";

    /**
     * 查询子区域的key的前缀
     */
    public static String REGION_CHILD_KEY_PREFIX = "map:childList:";

    /**
     * 热门城市的key
     */
    public static String HOT_CITY_KEY = "map:hotCityList";

    /**
     * qq地图关键词输入提示的接口地址
     */
    public static String QQMAP_API_PLACE_SUGGESTION = "/ws/place/v1/suggestion";


    /**
     * qq邮箱逆地址解析接口地址
     */
    public static String QQMAP_GEOCODER = "/ws/geocoder/v1";
}
