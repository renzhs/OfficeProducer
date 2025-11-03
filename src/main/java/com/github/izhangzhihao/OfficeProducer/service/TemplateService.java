package com.github.izhangzhihao.OfficeProducer.service;

import com.github.izhangzhihao.OfficeProducer.entity.Template;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface TemplateService {
    /**
     * 上传模板文件
     * @param file 上传的文件
     * @param name 模板名称
     * @param description 模板描述
     * @return 保存后的模板对象
     */
    Template uploadTemplate(MultipartFile file, String name, String description);

    /**
     * 删除模板文件
     * @param id 模板ID
     */
    void deleteTemplate(Long id);

    /**
     * 查询模板列表
     * @return 模板列表
     */
    List<Template> listTemplates();

    /**
     * 根据ID查询模板详情
     * @param id 模板ID
     * @return 模板对象（可能为空）
     */
    Optional<Template> getTemplateById(Long id);
}