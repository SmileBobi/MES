package cn.com.pinai.center.bean.api.req;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ShiftsQueryReq {

    private Date date;
    private List<String> codeList;

}
