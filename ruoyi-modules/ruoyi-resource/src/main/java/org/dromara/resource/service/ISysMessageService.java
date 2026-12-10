package org.dromara.resource.service;

import org.dromara.common.core.domain.PageResult;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.push.dto.PushPayloadDTO;
import org.dromara.resource.domain.bo.SysMessageQueryBo;
import org.dromara.resource.domain.vo.SysMessageBoxVo;
import org.dromara.resource.domain.vo.SysMessageVo;

import java.util.List;

/**
 * 消息记录服务接口
 *
 * @author Lion Li
 */
public interface ISysMessageService {

    /**
     * 分页查询当前用户的消息，并按消息分类筛选。
     *
     * @param userId    当前用户ID
     * @param query     查询条件
     * @param pageQuery 分页参数
     * @return 消息分页数据
     */
    PageResult<SysMessageVo> queryPageList(Long userId, SysMessageQueryBo query, PageQuery pageQuery);

    /**
     * 查询当前用户消息盒子数据
     * 按系统消息、通知公告、工作流消息分类返回
     *
     * @param userId 用户ID
     * @return 消息盒子数据
     */
    SysMessageBoxVo queryMessageBox(Long userId);

    /**
     * 存储全局广播消息到数据库
     *
     * @param payload 消息推送体
     * @return 回填消息ID后的消息体
     */
    PushPayloadDTO storeAll(PushPayloadDTO payload);

    /**
     * 存储指定用户消息到数据库
     *
     * @param userIds 用户ID集合
     * @param payload 消息推送体
     * @return 回填消息ID后的消息体
     */
    PushPayloadDTO storeUsers(List<Long> userIds, PushPayloadDTO payload);
}
