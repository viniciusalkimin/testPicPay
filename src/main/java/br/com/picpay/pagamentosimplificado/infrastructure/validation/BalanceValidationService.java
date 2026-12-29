package br.com.picpay.pagamentosimplificado.infrastructure.validation;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@AllArgsConstructor
public class BalanceValidationService {

    private final WebClient webClient;

    @Value("${balance.api.path}")
    private String path;

    public Mono<BigDecimal> getCurrentBalance(UUID accountId) {

        return webClient
                .get()
                .uri(path + "/{accountId}/currentBalance", accountId)
                .retrieve()
                .bodyToMono(BigDecimal.class);
    }

}
