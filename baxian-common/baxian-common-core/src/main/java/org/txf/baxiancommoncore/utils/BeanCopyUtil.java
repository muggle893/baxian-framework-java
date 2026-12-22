package org.txf.baxiancommoncore.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@Slf4j
public class BeanCopyUtil extends BeanUtils {
    /**
     * 把源List中的Bean，拷贝到一个新的List中
     * @param srcList   源List, 不允许为null
     * @param supplier  创建目标类型对象的函数式接口，不允许为null
     * @return      返回拷贝后的List。拷贝失败或者参数错误的时候都会返回null
     * @param <S>   源类型
     * @param <T>   目标类型
     */
    public static <S, T>  List<T> copyListProperties(List<S> srcList, Supplier<T> supplier) {
        if (srcList == null  || supplier == null) {
            return null;
        }
        try {
            List<T> tarList = new ArrayList<>(srcList.size());
            for (S srcObj: srcList) {
                T tarObj = supplier.get();
                BeanUtils.copyProperties(srcObj, tarObj);
                tarList.add(tarObj);
            }
            return tarList;
        } catch (Exception e) {
            log.warn("bean copy list fail.", e);
            return null;
        }
    }
}
