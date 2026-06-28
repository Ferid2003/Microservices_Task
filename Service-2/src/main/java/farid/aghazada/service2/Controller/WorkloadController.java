package farid.aghazada.service2.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import farid.aghazada.service2.DTO.TrainerSummaryResponseDto;
import farid.aghazada.service2.DTO.WorkloadCreationDto;
import farid.aghazada.service2.Service.WorkloadService;

@RestController
@RequestMapping("/workload")
public class WorkloadController {

    private final WorkloadService workloadService;

    public WorkloadController(WorkloadService workloadService) {
        this.workloadService = workloadService;
    }

    @PostMapping
    public ResponseEntity<Void> createWorkload(@RequestBody WorkloadCreationDto workloadCreationDto) {
        workloadService.createWorkload(workloadCreationDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{trainerUsername}")
    public ResponseEntity<TrainerSummaryResponseDto> getWorkloadByTrainerUsername(@PathVariable String trainerUsername) {
        return ResponseEntity.ok(workloadService.getWorkloadByTrainerUsername(trainerUsername));
    }

}
