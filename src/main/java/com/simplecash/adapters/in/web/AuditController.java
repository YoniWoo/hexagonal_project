package com.simplecash.adapters.in.web;

import com.simplecash.application.port.in.AuditUseCase;
import com.simplecash.dto.AuditGlobalDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditUseCase auditUseCase;

    @GetMapping("/global")
    public AuditGlobalDTO getAuditGlobal() {
        return auditUseCase.getAuditInfo();
    }
}
