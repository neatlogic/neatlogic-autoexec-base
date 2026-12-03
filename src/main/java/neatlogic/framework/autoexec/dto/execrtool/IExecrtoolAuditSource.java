package neatlogic.framework.autoexec.dto.execrtool;

import neatlogic.framework.common.constvalue.IEnum;
import neatlogic.framework.common.dto.ValueTextVo;

import java.util.Arrays;
import java.util.List;

/** 各业务模块维护的直接执行审计来源，供通用枚举接口按当前语言汇总。 */
public interface IExecrtoolAuditSource extends IEnum<ValueTextVo> {
    @Override
    String getValue();

    /** 返回当前界面语言的来源名称。 */
    String getText();

    /** 把本模块的来源转换为列表和筛选共用的选项。 */
    static List<ValueTextVo> options(IExecrtoolAuditSource[] sources) {
        return Arrays.stream(sources)
                .map(source -> new ValueTextVo(source.getValue(), source.getText()))
                .toList();
    }
}
