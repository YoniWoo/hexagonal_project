package com.simplecash.application.port.in;

import com.simplecash.dto.VirementDTO;
import com.simplecash.dto.VirementResultDTO;

public interface VirementUseCase {
    VirementResultDTO virement(VirementDTO request);
}
