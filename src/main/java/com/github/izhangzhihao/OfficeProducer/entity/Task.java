package com.github.izhangzhihao.OfficeProducer.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "task_name", nullable = false, length = 100)
    private String taskName;

    @Column(name = "template_id", nullable = false)
    private Long templateId;

    @Column(name = "task_status", nullable = false, length = 20)
    private String taskStatus;

    @Column(name = "output_type", nullable = false, length = 10)
    private String outputType;

    @Column(name = "create_time", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createTime;

    @Column(name = "update_time", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date updateTime;

    @Column(name = "completed_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date completedTime;

    @Column(name = "error_message", length = 500)
    private String errorMessage;

    @Column(name = "output_path", length = 255)
    private String outputPath;

    // 与TaskParam的一对多关系
    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TaskParam> params;
}