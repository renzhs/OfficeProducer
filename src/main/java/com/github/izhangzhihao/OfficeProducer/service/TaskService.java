package com.github.izhangzhihao.OfficeProducer.service;

import com.github.izhangzhihao.OfficeProducer.entity.Task;
import com.github.izhangzhihao.OfficeProducer.entity.TaskParam;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Optional;
import java.util.Map;

public interface TaskService {
    /**
     * 创建生成任务
     * @param taskName 任务名称
     * @param templateId 模板ID
     * @param outputType 输出类型（docx或pdf）
     * @param params 参数映射
     * @return 创建后的任务对象
     */
    Task createTask(String taskName, Long templateId, String outputType, Map<String, String> params);

    /**
     * 批量创建生成任务
     * @param taskNamePrefix 任务名称前缀
     * @param templateId 模板ID
     * @param outputType 输出类型（docx或pdf）
     * @param paramsList 参数映射列表
     * @return 创建后的任务对象列表
     */
    List<Task> createBatchTasks(String taskNamePrefix, Long templateId, String outputType, List<Map<String, String>> paramsList);

    /**
     * 启动任务执行
     * @param taskId 任务ID
     * @return 任务执行结果
     */
    boolean startTask(Long taskId);

    /**
     * 批量启动任务执行
     * @param taskIds 任务ID列表
     * @return 任务执行结果列表
     */
    List<Boolean> startBatchTasks(List<Long> taskIds);

    /**
     * 查询任务列表
     * @return 任务列表
     */
    List<Task> listTasks();

    /**
     * 根据任务ID查询任务详情
     * @param taskId 任务ID
     * @return 任务对象（可能为空）
     */
    Optional<Task> getTaskById(Long taskId);

    /**
     * 下载任务结果
     * @param taskId 任务ID
     * @param response HTTP响应对象
     */
    void downloadTaskResult(Long taskId, HttpServletResponse response);

    /**
     * 批量下载任务结果
     * @param taskIds 任务ID列表
     * @param response HTTP响应对象
     */
    void downloadBatchTaskResults(List<Long> taskIds, HttpServletResponse response);
}