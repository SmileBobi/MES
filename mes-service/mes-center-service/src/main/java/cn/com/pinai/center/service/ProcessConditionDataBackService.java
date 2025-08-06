package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 前制程追溯 服务类
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
public interface ProcessConditionDataBackService {

    List<ProcessConditionDataBackEntity> listDB(String turnoverLabel);

}
