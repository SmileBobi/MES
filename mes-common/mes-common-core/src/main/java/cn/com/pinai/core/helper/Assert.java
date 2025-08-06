package cn.com.pinai.core.helper;

import cn.com.pinai.core.constant.ResponseCode;
import cn.com.pinai.core.exception.BaseException;
import cn.com.pinai.core.exception.BusinessException;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.apache.poi.ss.formula.functions.T;

import java.util.Collection;
import java.util.function.Supplier;

public class Assert {


    public static <X extends BaseException> void isTrue(boolean expression, Supplier<? extends X> errorSupplier) {
        if (!expression) {
            throw errorSupplier.get();
        }
    }

    public static void isTrue(boolean expression, ResponseCode responseCode, Object... args) throws IllegalArgumentException {
        isTrue(expression, () -> new BusinessException(responseCode, args));
    }

    public static <X extends BaseException> void isFalse(boolean expression, Supplier<? extends X> errorSupplier) {
        if (expression) {
            throw errorSupplier.get();
        }
    }

    public static void isFalse(boolean expression, ResponseCode responseCode, Object... args) throws IllegalArgumentException {
        isFalse(expression, () -> new BusinessException(responseCode, args));
    }

    public static <T, X extends BaseException> T notNull(T object, Supplier<X> errorSupplier) {
        if (null == object) {
            throw errorSupplier.get();
        }
        return object;
    }

    public static void notEmpty(Collection<?> collection, ResponseCode responseCode, Object... args) {
        notEmpty(collection, () -> new BusinessException(responseCode, args));
    }

    public static <X extends BaseException> void notEmpty(Collection<?> collection, Supplier<X> errorSupplier) {
        if (CollectionUtil.isEmpty(collection)) {
            throw errorSupplier.get();
        }
    }

    public static <T> T notNull(T object, ResponseCode responseCode, Object... args) {
        return notNull(object, () -> new BusinessException(responseCode, args));
    }

    public static <T, X extends BaseException> T isNull(T object, Supplier<X> errorSupplier) {
        if (object != null) {
            throw errorSupplier.get();
        }
        return object;
    }

    public static <T> T isNull(T object, ResponseCode responseCode, Object... args) {
        return isNull(object, () -> new BusinessException(responseCode, args));
    }

    public static <T, V, X extends BaseException> T equals(T object, V value, Supplier<X> errorSupplier) {
        if (!ObjectUtil.equals(object, value)) {
            throw errorSupplier.get();
        }
        return object;
    }

    public static <T, V> T equals(T object, V value, ResponseCode responseCode, Object... args) {
        return equals(object, value, () -> new BusinessException(responseCode, args));
    }

    public static <T, V, X extends BaseException> T notEquals(T object, V value, Supplier<X> errorSupplier) {
        if (ObjectUtil.equals(object, value)) {
            throw errorSupplier.get();
        }
        return object;
    }

    public static <T, V> T notEquals(T object, V value, ResponseCode responseCode, Object... args) {
        return notEquals(object, value, () -> new BusinessException(responseCode, args));
    }

    public static <X extends BaseException> String notBlank(String object, Supplier<X> errorSupplier) {
        if (StrUtil.isBlank(object)) {
            throw errorSupplier.get();
        }
        return object;
    }

    public static String notBlank(String str, ResponseCode responseCode, Object... args) {
        return notBlank(str, () -> new BusinessException(responseCode, args));
    }

    public static String notNull(String object, ResponseCode responseCode, Object... args) {
        return notNull(object, () -> new BusinessException(responseCode, args));
    }

}
