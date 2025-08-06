package cn.com.pinai.core.constant;

/**
 * @author sw
 * @date 2021/12/29 11:31
 */
public class BatchHandleResultConstant {


    public static final String FACTORY = "工厂";
    public static final String WORK_SHOP = "车间";
    public static final String MATERIAL = "物料";
    public static final String WORK_PROCEDURE = "工序";
    public static final String PROCESS_ROUTE = "工艺流程";

    public static final String CHECK_OPERATION = "审核：%s";
    public static final String CHECK_SUCCESS = "单据编号为%s的%s，审核成功！";
    public static final String NO_NEED_CHECK = "单据编号%s已审核，无需再次审核！";
    public static final String CHECK_FAIL = "单据编号为%s的%s因未知原因审核失败，请知悉！";

    public static final String DE_APPROVAL_OPERATION = "反审核：%s";
    public static final String DE_APPROVAL_SUCCESS = "单据编号为%s的%s，反审核成功！";
    public static final String NO_NEED_DE_APPROVAL = "单据编号%s状态为未审核，无需再次反审核！";
    public static final String DE_APPROVAL_FAIL = "单据编号为%s的%s因未知原因反审核失败，请知悉！";
    public static final String DE_APPROVAL_ASSOCIATED = "单据编号为%s的%s，已被%s关联，不可反审核！";

    public static final String DELETE_OPERATION = "删除：%s";
    public static final String DELETE_SUCCESS = "单据编号为%s的%s，删除成功！";
    public static final String DELETE_CHECKED = "单据编号为%s的%s，单据状态为未审核时才允许删除！";
    public static final String DELETE_ASSOCIATED = "单据编号为%s的%s，已被%s关联，不可删除！";
    public static final String DELETE_FAIL = "单据编号为%s的%s因未知原因删除失败，请知悉！";

    public static final String NEW_PRODUCTION_CODE_IS_NOT_EXIST = "新序列号 %s 信息为空";
    public static final String OLD_PRODUCTION_CODE_IS_EXIST = "原序列号 %s 已被使用";
    public static final String PRODUCTION_CODE_DELETE_SUCCESS = "序号为%s的喷码，删除成功！";


    public static String formatCode(String prefix, Object... args) {
        return String.format(prefix, args);
    }

}
