package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author junhe
 * @since 2024-04-18 10:50:23
 */
public interface GaugeLiftService {


    /**
     * 治具回流升降机解绑
     * @param gaugeCode
     * @return
     */
    List<GaugeLiftUnbindReturnDataEntity>  gaugeLiftUnbind(String gaugeCode);

}
