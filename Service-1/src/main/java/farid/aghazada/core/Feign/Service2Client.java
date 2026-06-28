package farid.aghazada.core.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import farid.aghazada.core.Component.WorkloadClientFallback;
import farid.aghazada.core.DTO.Trainer.TrainerSummaryResponseDto;
import farid.aghazada.core.DTO.Workload.WorkloadCreationDto;

@FeignClient(name = "SERVICE2", fallback = WorkloadClientFallback.class)
public interface Service2Client {

    @PostMapping("/workload")
    ResponseEntity<Void> createWorkload(@RequestBody WorkloadCreationDto workloadCreationDto);

    @GetMapping("/workload/{trainerUsername}")
    ResponseEntity<TrainerSummaryResponseDto> getWorkloadByTrainerUsername(@PathVariable String trainerUsername);
}
