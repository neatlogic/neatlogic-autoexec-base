package neatlogic.framework.autoexec.crossover;

import com.alibaba.fastjson.JSONObject;
import neatlogic.framework.autoexec.dto.execrtool.ExecrtoolRequest;

/** 服务端创建的脚本执行会话，封装商业调度状态与整轮资源释放。 */
public interface IAutoexecScriptExecutionSession extends AutoCloseable {
    Long getJobId();
    /** 仅供服务端在确认时保存调度信息，不包含输出、参数或凭据。 */
    JSONObject checkpoint();
    /** 使用原执行服务执行，不允许客户端构造或替换会话。 */
    Object execute(ExecrtoolRequest request) throws Exception;
    /** 仅释放资源，不运行补偿脚本。 */
    @Override void close();
}
