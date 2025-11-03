package com.github.izhangzhihao.OfficeProducer;

import java.util.HashMap;

public class GeneratePDF {
    public static void main(String[] args) {
        try {
            // 模板文件路径
            String templatePath = "10.docx";
            
            // 参数设置
            HashMap<String, String> parameters = new HashMap<>();
            parameters.put("colour", "白色");
            parameters.put("icecream", "肯德基冰激凌");
            
            // 段落参数（无特殊需求，传null）
            HashMap<String, String> paragraphParameters = null;
            
            // 图片参数（无特殊需求，传null）
            HashMap<String, String> imageParameters = null;
            
            // 生成的PDF保存路径
            String savePath = "output.pdf";
            
            // 调用方法生成PDF
            DocxProducer.CreatePDFFromDocxTemplate(templatePath, parameters, paragraphParameters, imageParameters, savePath);
            
            System.out.println("PDF文件生成成功！");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("PDF文件生成失败：" + e.getMessage());
        }
    }
}