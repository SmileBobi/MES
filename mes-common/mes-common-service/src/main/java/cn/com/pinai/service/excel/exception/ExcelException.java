package cn.com.pinai.service.excel.exception;

/**
 * Excel 解析 Exception
 * @author sw
 * @date 2021/12/20 15:30
 */
public class ExcelException extends RuntimeException{
    public ExcelException(String message) {
        super(message);
    }
}
