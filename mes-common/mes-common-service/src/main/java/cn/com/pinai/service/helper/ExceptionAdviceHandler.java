package cn.com.pinai.service.helper;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@Slf4j
@RestControllerAdvice
public class ExceptionAdviceHandler {

    @ExceptionHandler(NotLoginException.class)
    public Response notLoginExceptionHandler(NotLoginException e) {
        return Response.fail(CommonResponseCode.NO_LOGIN);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Response methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e) {
        String errorMessage = e.getAllErrors().get(0).getDefaultMessage();
        return Response.fail(CommonResponseCode.ILLEGAL_ARGUMENT.getCode(), String.format(CommonResponseCode.ILLEGAL_ARGUMENT.getMessage(), errorMessage));
    }

    @ExceptionHandler(value = MaxUploadSizeExceededException.class)
    public Response maxUploadSizeException(MaxUploadSizeExceededException e) {
        return Response.fail(CommonResponseCode.UPLOAD_FILE_SIZE_EXCEED);
    }

    /**
     * 无权限统一异常处理
     * @param e
     * @return
     */
    @ExceptionHandler(value = NotPermissionException.class)
    public Response exceptionNotPermission(NotPermissionException e){
        return Response.fail(CommonResponseCode.NO_PERMISSION.getCode(), String.format(CommonResponseCode.NO_PERMISSION.getMessage(), e));
    }

    @ExceptionHandler(Exception.class)
    public Response exceptionHandler(Exception e) {
        log.error("未捕获到的异常信息", e);
        return Response.fail(CommonResponseCode.SERVER_ERROR);
    }

}
