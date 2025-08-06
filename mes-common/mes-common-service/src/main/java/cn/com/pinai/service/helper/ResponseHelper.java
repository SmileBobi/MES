package cn.com.pinai.service.helper;

import cn.com.pinai.core.bean.resp.Response;
import com.alibaba.fastjson.JSON;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ResponseHelper {

    public static void writeJsonInfo(HttpServletResponse response, Response responseData) throws IOException {
        response.reset();
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        response.getWriter().println(JSON.toJSONString(responseData));
    }

}
