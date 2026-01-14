package es.inditex.pricing.infrastructure.config;


import es.inditex.pricing.application.port.out.PriceRepositoryPort;
import es.inditex.pricing.application.service.PriceApplicationService;
import es.inditex.pricing.infrastructure.adapter.out.jpa.repository.PriceRepositoryAdapter;
import es.inditex.pricing.infrastructure.adapter.out.jpa.repository.SpringDataPriceRepository;
import es.inditex.pricing.infrastructure.mapper.PriceInfrastructureMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public PriceRepositoryPort priceRepositoryPort(SpringDataPriceRepository springDataPriceRepository, PriceInfrastructureMapper priceInfrastructureMapper) {
        return new PriceRepositoryAdapter(springDataPriceRepository, priceInfrastructureMapper);
    }

    @Bean
    public PriceApplicationService getPriceApplicationService(PriceRepositoryPort repositoryPort) {
        return new PriceApplicationService(repositoryPort);
    }
}
