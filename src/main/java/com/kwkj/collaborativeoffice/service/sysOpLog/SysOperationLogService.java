package com.kwkj.collaborativeoffice.service.sysOpLog;

import com.kwkj.collaborativeoffice.bean.entity.sysLog.SysOperationLog;

public interface SysOperationLogService {
    boolean save(SysOperationLog log);
}
