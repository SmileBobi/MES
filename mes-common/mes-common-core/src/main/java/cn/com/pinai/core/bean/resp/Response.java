package cn.com.pinai.core.bean.resp;

import cn.com.pinai.core.constant.ResponseCode;
import lombok.Data;

@Data
public class Response<T> extends Transfer {

    public static final Response OK_VOID = Response.ok(null);

    private boolean success;

    private String code;

    private String message;

    private T data;

    public static <T> Response<T> ok(T data) {
        Response<T> response = new Response();
        response.setSuccess(true);
        response.setData(data);
        return response;
    }

    public static <T> Response<T> ok(T data, ResponseCode responseCode) {
        Response<T> response = ok(data);
        if (responseCode != null) {
            response.setMessage(responseCode.getMessage());
        }
        return response;
    }

    public static <T> Response<T> error(T data, ResponseCode responseCode) {
        Response<T> response = new Response<>();
        if (responseCode != null) {
            response.setSuccess(false);
            response.setMessage(responseCode.getMessage());
        }
        response.setSuccess(false);
        return response;
    }

    public static <T> Response<T> ok(ResponseCode responseCode) {
        return ok(null, responseCode);
    }

    public static <T> Response<T> fail(ResponseCode responseCode, Object... args) {
        return fail(responseCode.getCode(),
                String.format(responseCode.getMessage(), args));
    }

    public static <T> Response<T> fail(String code, String message) {
        Response<T> response = new Response<>();
        response.setSuccess(false);
        response.setCode(code);
        response.setMessage(message);
        return response;
    }

}
