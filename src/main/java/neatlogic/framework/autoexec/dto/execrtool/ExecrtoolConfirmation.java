package neatlogic.framework.autoexec.dto.execrtool;

import neatlogic.framework.autoexec.dto.AutoexecOperationVo;
import neatlogic.framework.autoexec.dto.AutoexecParamVo;

import java.util.List;

/** 在内置 AI 通过 MCP 直接执行时调用，由执行服务提供已鉴权的实际工具及版本。 */
@FunctionalInterface
public interface ExecrtoolConfirmation {
    String SOURCE = "aiMcp";
    String EXECUTION_FAILED = ExecrtoolConfirmation.class.getName() + ".failed";

    /** 返回本次领取的确认编号。只读豁免或已暂停时无编号，暂停由调用上下文单独判定。 */
    Long confirm(ExecrtoolRequest request, AutoexecOperationVo operation, Long version,
                 List<AutoexecParamVo> fields);
}
