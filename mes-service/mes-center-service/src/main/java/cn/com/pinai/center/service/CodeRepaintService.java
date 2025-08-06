package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.CodeRepaintCheckReq;
import cn.com.pinai.center.bean.api.req.CodeRepaintReq;
import cn.com.pinai.center.bean.entity.CodeRepaintDelEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;

import java.util.List;

/**
* <p>
* 序列号重绘表 服务类
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
public interface CodeRepaintService  {
    void add(CodeRepaintEntity codeRepaintEntity);

    void edit(CodeRepaintEntity codeRepaintEntity);

    PageResult<CodeRepaintEntity> pageQuery(CodeRepaintQueryEntity codeRepaintQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<CodeRepaintEntity> listQuery(CodeRepaintQueryEntity codeRepaintQueryEntity);

    Response importSingleData(CodeRepaintEntity codeRepaint);

    Response<HandleResultOutInfo> delete(CodeRepaintDelEntity codeRepaintEntity);

    void repaint(CodeRepaintReq codeRepaintReq);

    Response repaintCheck(CodeRepaintCheckReq codeRepaintCheckReq);

    Response updateRepaintSign(String materialProductionCode);
}
