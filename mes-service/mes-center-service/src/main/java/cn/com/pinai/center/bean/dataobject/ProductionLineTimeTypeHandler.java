package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.center.bean.entity.ProductionLineTimeEntity;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;

import java.util.List;

@MappedJdbcTypes(JdbcType.VARCHAR)
public class ProductionLineTimeTypeHandler extends AbstractJsonTypeHandler<List<ProductionLineTimeEntity>> {
    @Override
    protected List<ProductionLineTimeEntity> parse(String json) {
        return JSONUtil.toList(json, ProductionLineTimeEntity.class);
    }

    @Override
    protected String toJson(List<ProductionLineTimeEntity> obj) {
        return JSONUtil.toJsonStr(obj);
    }
}
