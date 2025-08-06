package cn.com.pinai.core.extension.dto;

/**
 * 业务场景
 */
public class BizScenario {

    public final static String DEFAULT_BIZ_ID = "#defaultBizId#";

    /**
     * 身份识别标识
     */
    private String bizId = DEFAULT_BIZ_ID;

    public String getIdentity() {
        return bizId;
    }

    public static BizScenario valueOf(String bizId) {
        BizScenario bizScenario = new BizScenario();
        bizScenario.bizId = bizId;
        return bizScenario;
    }

    public static BizScenario newDefault() {
        return BizScenario.valueOf(DEFAULT_BIZ_ID);
    }

    public String getIdentityWithDefault() {
        return DEFAULT_BIZ_ID;
    }

}
