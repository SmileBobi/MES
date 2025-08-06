package cn.com.pinai.service.excel.base;

import java.util.Collection;

/**
 * 让service继承该接口重写保存逻辑
 * @author sw
 * @date 2021/12/20 15:24
 */
public interface IExcelBase {
    /**
     * 保存单个对象
     * @param obj
     * @return
     */
    public boolean saveDto(Object obj);

    /**
     * 保存多个对象
     * @param list
     * @return
     */
    public boolean batchSaveDto(Collection<Object> list);
}
