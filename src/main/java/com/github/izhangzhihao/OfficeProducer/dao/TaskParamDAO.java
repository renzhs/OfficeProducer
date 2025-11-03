package com.github.izhangzhihao.OfficeProducer.dao;

import com.github.izhangzhihao.OfficeProducer.entity.TaskParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskParamDAO extends JpaRepository<TaskParam, Long> {
    // 可以在这里添加自定义的查询方法
}