package neatlogic.framework.autoexec.constvalue;

import neatlogic.framework.exception.type.ParamInvalidException;

/** 工具读写属性独立于执行方式和风险等级。 */
public final class AutoexecActionType {
    private AutoexecActionType() {}

    /** 兼容未声明分类的旧工具，显式错误不能获得免确认资格。 */
    public static String normalize(String value) {
        if (value == null || "autoexec".equals(value)) return "autoexec";
        if ("readonly".equals(value)) return value;
        throw new ParamInvalidException("actionType", value);
    }
}
