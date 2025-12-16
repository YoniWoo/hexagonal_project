package com.simplecash.application.port.in;

import com.simplecash.dto.AuditGlobalDTO;

public interface AuditUseCase {
    AuditGlobalDTO getAuditInfo();
}
