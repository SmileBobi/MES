package cn.com.pinai.service.excel.listener;

import cn.com.pinai.service.excel.base.IExcelBase;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * 监听类
 * @author sw
 * @date 2021/12/20 15:25
 */
@Slf4j
public class ExcelListener extends AnalysisEventListener<Object> {
    private IExcelBase excelBase;

    public ExcelListener(){}

    public ExcelListener(IExcelBase excelBase){
        this.excelBase = excelBase;
    }

    /**
     * 每隔1000条存储数据库，实际使用中可以3000条，然后清理list ，方便内存回收
     */
    private static final int BATCH_COUNT = 1000;
    List<Object> list = new ArrayList<Object>();

    @Override
    public void invoke(Object data, AnalysisContext context) {
        list.add(data);
//        log.info("解析到一条数据:{}", JSON.toJSONString(data));
        if (list.size() >= BATCH_COUNT) {
            saveData();
            list.clear();
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        saveData();
        log.info("所有数据解析完成！");
    }

    /**
     * 存储到数据库
     */
    private void saveData() {
        log.info("{}条数据，开始存储数据库！", list.size());
        excelBase.batchSaveDto(list);
        log.info("存储数据库成功！");
    }

    /**
     * 返回list
     */
    public List<Object> getData() {
        return this.list;
    }
}
