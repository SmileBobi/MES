package cn.com.pinai.service.adapter;

import cn.com.pinai.core.bean.resp.Response;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;

@Slf4j
public class FeignExecutor {

    public static <T, R> R execute(Function<T, ? extends Response<R>> function, T request) {
        Response<R> response = function.apply(request);
        if (response.isSuccess()) {
            return response.getData();
        }
        log.error("failed to execute feign , request : {}, response : {}", request, response);
        return null;
    }

    public static <T, R> List<R> executeForList(Function<T, ? extends Response<List<R>>> function, T request) {
        Response<List<R>> response = function.apply(request);
        if (response.isSuccess()) {
            return response.getData();
        }
        log.error("failed to execute feign , request : {}, response : {}", request, response);
        return Collections.emptyList();
    }

}
