package com.github.izhangzhihao.OfficeProducer.dao;

import com.github.izhangzhihao.OfficeProducer.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskDAO extends JpaRepository<Task, Long> {
    // 可以在这里添加自定义的查询方法
}