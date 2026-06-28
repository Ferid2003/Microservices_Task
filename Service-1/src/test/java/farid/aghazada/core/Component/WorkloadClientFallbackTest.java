package farid.aghazada.core.Component;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import farid.aghazada.core.DTO.Trainer.TrainerSummaryResponseDto;
import farid.aghazada.core.DTO.Workload.ActionType;
import farid.aghazada.core.DTO.Workload.WorkloadCreationDto;

class WorkloadClientFallbackTest {

    private final WorkloadClientFallback fallback = new WorkloadClientFallback();

    @Test
    void createWorkloadReturns503ServiceUnavailable() {
        WorkloadCreationDto dto = new WorkloadCreationDto(
                "John.Smith", "John", "Smith", true, "2026-07-01", 60L, ActionType.ADD);

        ResponseEntity<Void> result = fallback.createWorkload(dto);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
        assertThat(result.getBody()).isNull();
    }

    @Test
    void getWorkloadByTrainerUsernameReturns503ServiceUnavailable() {
        ResponseEntity<TrainerSummaryResponseDto> result = fallback.getWorkloadByTrainerUsername("John.Smith");

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
        assertThat(result.getBody()).isNull();
    }
}
