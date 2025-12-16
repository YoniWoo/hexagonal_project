package com.simplecash.application.service;

import com.simplecash.application.port.in.AuditUseCase;
import com.simplecash.dto.AuditGlobalDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
@RequiredArgsConstructor
public class AuditService implements AuditUseCase {

    @Override
    public AuditGlobalDTO getAuditInfo() {
        return new AuditGlobalDTO(0, 0, BigDecimal.ZERO, 0, 0);
    }
}

