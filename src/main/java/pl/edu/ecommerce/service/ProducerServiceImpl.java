package pl.edu.ecommerce.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.edu.ecommerce.dto.ProducerResponse;
import pl.edu.ecommerce.repository.ProducerRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ProducerServiceImpl implements ProducerService {

    private final ProducerRepository producerRepository;

    @Override
    public List<ProducerResponse> getAll() {
        return producerRepository.findAllByOrderByNameAsc().stream()
                .map(producer -> new ProducerResponse(
                        producer.getId(),
                        producer.getName(),
                        producer.getCountry()
                ))
                .toList();
    }
}
