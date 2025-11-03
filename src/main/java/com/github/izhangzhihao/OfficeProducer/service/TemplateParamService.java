package com.github.izhangzhihao.OfficeProducer.service;

import com.github.izhangzhihao.OfficeProducer.entity.TemplateParam;

import java.util.List;
import java.util.Optional;

public interface TemplateParamService {
    /**
     * 添加模板参数
     * @param param 模板参数对象
     * @return 保存后的模板参数对象
     */
    TemplateParam addParam(TemplateParam param);

    /**
     * 更新模板参数
     * @param param 模板参数对象
     * @return 更新后的模板参数对象
     */
    TemplateParam updateParam(TemplateParam param);

    /**
     * 删除模板参数
     * @param id 参数ID
     */
    void deleteParam(Long id);

    /**
     * 根据模板ID查询参数列表
     * @param templateId 模板ID
     * @return 参数列表
     */
    List<TemplateParam> listParamsByTemplateId(Long templateId);

    /**
     * 根据参数ID查询参数详情
     * @param id 参数ID
     * @return 参数对象（可能为空）
     */
    Optional<TemplateParam> getParamById(Long id);
}