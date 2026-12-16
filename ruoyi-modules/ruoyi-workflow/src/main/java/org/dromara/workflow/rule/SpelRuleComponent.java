package org.dromara.workflow.rule;

import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.system.api.RemoteDeptService;
import org.dromara.workflow.common.ConditionalOnEnable;
import org.dromara.warm.plugin.modes.sb.annotation.FlowExpressionBean;
import org.springframework.stereotype.Component;

/**
 * spel表达式规则组件
 * <p>
 * 通过该组件统一管理流程定义中的spel表达式
 * </p>
 *
 * @author Michelle.Chung
 */
@ConditionalOnEnable
@Slf4j
@Component
@RequiredArgsConstructor
@FlowExpressionBean
public class SpelRuleComponent {

    private final RemoteDeptService deptService;

    /**
     * 通过发起人部门id获取部门负责人
     */
    public Long selectDeptLeaderById(Long initiatorDeptId) {
        Long leaderId = deptService.selectDeptLeaderById(initiatorDeptId);
        if (ObjectUtil.isNull(leaderId)) {
            throw new ServiceException("当前部门未设置负责人，请联系管理员操作。");
        }
        return leaderId;
    }

}
