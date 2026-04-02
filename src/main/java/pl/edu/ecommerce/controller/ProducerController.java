package pl.edu.ecommerce.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.edu.ecommerce.dto.ProducerResponse;
import pl.edu.ecommerce.service.ProducerService;

import java.util.List;

@RestController
@RequestMapping("/producers")
@AllArgsConstructor
public class ProducerController {

    private final ProducerService producerService;

    @GetMapping
    public ResponseEntity<List<ProducerResponse>> getAll(){
        return ResponseEntity.ok(producerService.getAll());
    }
}
