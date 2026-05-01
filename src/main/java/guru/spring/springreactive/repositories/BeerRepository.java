package guru.spring.springreactive.repositories;

import guru.spring.springreactive.domain.Beer;
import guru.spring.springreactive.model.BeerDTO;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface BeerRepository extends ReactiveCrudRepository<Beer, Integer> {
  public Flux<Beer> getBeerByBeerStyle(String beerStyle);
}
