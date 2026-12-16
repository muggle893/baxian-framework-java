package org.txf.baxiancommonredis.service;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.txf.baxiancommoncore.utils.JsonUtil;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RedisService {
    @Autowired
    private RedisTemplate redisTemplate;


    //************************ 操作String类型 ***************************
    /**
     * 缓存String数据 （将数据转为Json字符串存⼊）
     *
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param <T> 对象类型
     */
    public <T> void setCacheObject(final String key, final T value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 缓存String数据，并设置有效时间 （将数据转为Json字符串存⼊）
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param timeout 时间
     * @param timeUnit 时间颗粒度
     * @param <T> 对象类型
     */
    public <T> void setCacheObject(final String key, final T value, final
    Long timeout, final TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
    }

    /**
     * 缓存String数据，如果该键不存在则存储，若已存在则不存储。
     *
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param timeout 时间
     * @param timeUnit 时间颗粒度
     * @param <T> 对象类型
     * @return 是否缓存了对象 如果key已经存在，则返回false，否则返回true
     */
    public <T> Boolean setCacheObjectIfAbsent(final String key, final T
            value, final Long timeout, final TimeUnit timeUnit) {
        return redisTemplate.opsForValue().setIfAbsent(key, value, timeout,
                timeUnit);
    }

    /**
     * 获得缓存的数据（将缓存的数据反序列化为指定类型返回）
     * @param key 缓存键值
     * @param clazz 对应数据的类
     * @return 缓存键值对应的数据
     * @param <T> 对应数据的类型
     */
    public <T> T getCacheObject(final String key, Class<T> clazz) {
        ValueOperations<String, T> operation = redisTemplate.opsForValue();
        T t = operation.get(key);
        if (t == null){
            return null;
        }
        return JsonUtil.strToObj(JsonUtil.objToStr(t), clazz);
    }

    /**
     * 获得缓存的数据 （将缓存的数据反序列化为指定类型返回，⽀持复杂的泛型）
     * @param key 缓存键值
     * @param reference 类型模板
     * @return 缓存键值对应的数据
     * @param <T> 对象类型
     */
    public <T> T getCacheObject(final String key, TypeReference<T> reference) {
        ValueOperations<String, T> operation = redisTemplate.opsForValue();
        T t = operation.get(key);
        if (t == null){
            return null;
        }
        return JsonUtil.strToObj(JsonUtil.objToStr(t), reference);
    }

    public void removeKey(final String key) {
        log.info("删除:{}", key);
        Boolean delete = redisTemplate.delete(key);
        if (delete){
            log.info("删除key成功.");
        } else {
            log.info("删除key失败.");
        }
    }

    //************************ 操作List类型 ***************************
    /**
     * 缓存List数据
     * @param key 缓存的键值
     * @param dataList 待缓存的List数据
     * @return 添加元素后 Redis 列表的⻓度
     * @param <T> 对象类型
     */
    public <T> long setCacheList(final String key, final List<T> dataList) {
        Long count = redisTemplate.opsForList().rightPushAll(key, dataList);
        return count == null ? 0 : count;
    }

    /**
     * 从List结构左侧插⼊数据（头插、⼊队）
     * @param key key
     * @param value 缓存的对象
     * @param <T> 值类型
     */
    public <T> void leftPushForList(String key, final T value) {
        redisTemplate.opsForList().leftPush(key, value);
    }
    /**
     * 从List结构右侧插⼊数据（尾插、插⼊单个数据）
     * @param key key
     * @param value 缓存的对象
     * @param <T> 值类型
     */
    public <T> void rightPushForList(String key, final T value) {
        redisTemplate.opsForList().rightPush(key, value);
    }
    /**
     * 删除左侧第⼀个数据 （头删）
     * @param key key
     */
    public void leftPopForList(String key) {
        redisTemplate.opsForList().leftPop(key);
    }
    /**
     * 删除右侧第⼀个数据 （尾删）
     * @param key key
     */
    public void rightPopForList(String key) {
        redisTemplate.opsForList().rightPop(key);
    }
    /**
     * 移除List第⼀个匹配的元素
     *
     * @param key key
     * @param value 值
     * @param <T> 值类型
     */
    public <T> void removeForList(final String key, T value) {
        redisTemplate.opsForList().remove(key, 1L, value);
    }
    /**
     * 移除List中匹配的所有列表元素
     *
     * @param key key
     * @param value 值
     * @param <T> 值类型
     */
    public <T> void removeAllForList(final String key, T value) {
        redisTemplate.opsForList().remove(key, 0, value);
    }
    /**
     * 移除key下的所有列表元素
     *
     * @param key key
     */
    public void removeForAllList(final String key) {
        redisTemplate.opsForList().trim(key, -1, 0);
    }
    /**
     * 修改指定下标数据
     * @param key key
     * @param index 下标
     * @param newValue 修改后新值
     * @param <T> 值类型
     */
    public <T> void setElementAtIndex(final String key, int index, T newValue)
    {
        redisTemplate.opsForList().set(key, index, newValue);
    }
    /**
     * 获得缓存的list对象
     * @param key key 缓存的键值
     * @param clazz 对象的类
     * @return 列表
     * @param <T> 对象类型
     */
    public <T> List<T> getCacheList(final String key, Class<T> clazz) {
        List list = redisTemplate.opsForList().range(key, 0, -1);
        return JsonUtil.strToList(JsonUtil.objToStr(list), clazz);
    }
    /**
     * 获得缓存的list对象 （⽀持复杂的泛型嵌套）
     * @param key key信息
     * @param typeReference 类型模板
     * @return list对象
     * @param <T> 对象类型
     */
    public <T> List<T> getCacheList(final String key, TypeReference<List<T>>
            typeReference) {
        List list = redisTemplate.opsForList().range(key, 0, -1);
        List<T> res = JsonUtil.strToObj(JsonUtil.objToStr(list),
                typeReference);
        return res;
    }
    /**
     * 根据范围获取List
     *
     * @param key key
     * @param start 开始位置
     * @param end 结束位置
     * @param clazz 类信息
     * @return List列表
     * @param <T> 类型
     */
    public <T> List<T> getCacheListByRange(final String key, long start, long
            end, Class<T> clazz) {
        List range = redisTemplate.opsForList().range(key, start, end);
        return JsonUtil.strToList(JsonUtil.objToStr(range), clazz);
    }
    /**
     * 根据范围获取List（⽀持复杂的泛型嵌套 ）
     *
     * @param key key
     * @param start 开始
     * @param end 结果
     * @param typeReference 类型模板
     * @return list列表
     * @param <T> 类型信息
     */
    public <T> List<T> getCacheListByRange(final String key, long start, long
            end, TypeReference<List<T>> typeReference) {
        List range = redisTemplate.opsForList().range(key, start, end);
        return JsonUtil.strToObj(JsonUtil.objToStr(range), typeReference);
    }
    /**
     * 获取指定列表⻓度
     * @param key key信息
     * @return 列表⻓度
     */
    public long getCacheListSize(final String key) {
        Long size = redisTemplate.opsForList().size(key);
        return size == null ? 0L : size;
    }
}
