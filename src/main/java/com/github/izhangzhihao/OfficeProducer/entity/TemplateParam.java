package com.github.izhangzhihao.OfficeProducer.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "template_params")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateParam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id", nullable = false)
    private Template template;

    @Column(name = "param_name", nullable = false, length = 50)
    private String paramName;

    @Column(name = "param_type", nullable = false, length = 20)
    private String paramType;

    @Column(name = "default_value", length = 100)
    private String defaultValue;

    @Column(name = "description", length = 200)
    private String description;

    @Column(name = "is_required", nullable = false)
    private Boolean isRequired = false;

    @Column(name = "create_time", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date updateTime;
}