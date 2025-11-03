package com.github.izhangzhihao.OfficeProducer.service.impl;

import com.github.izhangzhihao.OfficeProducer.entity.Template;
import com.github.izhangzhihao.OfficeProducer.dao.TemplateDAO;
import com.github.izhangzhihao.OfficeProducer.service.TemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TemplateServiceImpl implements TemplateService {

    @Autowired
    private TemplateDAO templateDAO;

    // 模板文件存储路径
    private static final String UPLOAD_PATH = "src/main/webapp/uploads/";

    @Override
    public Template uploadTemplate(MultipartFile file, String name, String description) {
        try {
            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String uniqueFilename = UUID.randomUUID().toString() + fileExtension;

            // 保存文件到服务器
            File saveFile = new File(UPLOAD_PATH + uniqueFilename);
            file.transferTo(saveFile);

            // 创建模板对象
            Template template = new Template();
            template.setName(name);
            template.setDescription(description);
            template.setFilePath(UPLOAD_PATH + uniqueFilename);
            template.setFileName(originalFilename);
            template.setFileSize(file.getSize());
            template.setContentType(file.getContentType());
            template.setCreateTime(new Date());
            template.setUpdateTime(new Date());
            template.setIsActive(true);

            // 保存模板到数据库
            return templateDAO.save(template);
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteTemplate(Long id) {
        Optional<Template> templateOptional = templateDAO.findById(id);
        if (templateOptional.isPresent()) {
            Template template = templateOptional.get();
            // 删除服务器上的文件
            File file = new File(template.getFilePath());
            if (file.exists()) {
                file.delete();
            }
            // 删除数据库中的模板
            templateDAO.deleteById(id);
        } else {
            throw new RuntimeException("模板不存在: ID = " + id);
        }
    }

    @Override
    public List<Template> listTemplates() {
        return templateDAO.findAll();
    }

    @Override
    public Optional<Template> getTemplateById(Long id) {
        return templateDAO.findById(id);
    }
}