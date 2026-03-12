package com.kwkj.collaborativeoffice.service.impl.sysOpLog;

import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.sysLog.SysOperationLog;
import com.kwkj.collaborativeoffice.mapper.sysOperationLog.SysOperationLogMapper;
import com.kwkj.collaborativeoffice.service.sysOpLog.SysOperationLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class SysOperationLogImpl extends BaseService<SysOperationLogMapper, SysOperationLog> implements SysOperationLogService {
    @Resource
    private SysOperationLogMapper sysoperationLogMapper;

    @Override
    public boolean save(SysOperationLog log) {
        return super.save(log);
    }
}
