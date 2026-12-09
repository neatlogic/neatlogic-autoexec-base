/*
 *
 * Copyright (C) 2025  TechSure Co., Ltd.  All Rights Reserved.
 * This file is part of the NeatLogic software.
 * Licensed under the NeatLogic Sustainable Use License (NSUL), Version 4.x – 2025.
 * You may use this file only in compliance with the License.
 * See the LICENSE file distributed with this work for the full license text.
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 */

package neatlogic.framework.autoexec.crossover;

import com.alibaba.fastjson.JSONObject;
import neatlogic.framework.autoexec.dto.combop.AutoexecCombopVersionConfigVo;
import neatlogic.framework.autoexec.dto.job.AutoexecJobVo;
import neatlogic.framework.autoexec.dto.node.AutoexecNodeVo;
import neatlogic.framework.cmdb.dto.resourcecenter.ResourceVo;
import neatlogic.framework.crossover.ICrossoverService;

import java.util.List;

/**
 * @author longrf
 * @date 2022/5/23 7:00 下午
 */
public interface IAutoexecJobCrossoverService extends ICrossoverService {

    List<AutoexecJobVo> searchJob(AutoexecJobVo jobVo);

    void saveAutoexecCombopJob(AutoexecJobVo jobVo);


    /**
     * 获取目标节点并入库
     * @param jobVo 作业
     * @param resourceVoList 资产列表
     * @param userName 执行用户
     * @param protocolId 协议id
     */
    void updateJobPhaseNode(AutoexecJobVo jobVo, List<ResourceVo> resourceVoList, String userName, Long protocolId);

    /** 核验选定资源的执行权限和地址，并回填资源中心记录。 */
    void checkSelectedTargets(Long combopId, JSONObject preCondition, List<AutoexecNodeVo> nodes);

    /** 核对业务模块已完成应用授权的资源，只查询指定编号并保留工具前置条件。 */
    List<ResourceVo> checkApplicationTargets(Long combopId, JSONObject preCondition, List<AutoexecNodeVo> nodes);

    /** 在组合工具可执行范围内，将输入地址解析为唯一资源。 */
    List<AutoexecNodeVo> resolveInputTargets(Long combopId, JSONObject preCondition, String ip);

    /** 按已解析的作业配置逐台校验 Tagent 协议、凭据及执行器路由。 */
    void validateTagentRoutes(AutoexecCombopVersionConfigVo config, List<AutoexecNodeVo> nodes);

    /** 批量读取有权查看的作业概要。 */
    List<AutoexecJobVo> getVisibleJobs(List<Long> ids);
}
