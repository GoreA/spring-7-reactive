package guru.spring.springreactive.services;

import guru.spring.springreactive.model.BeerDTO;
import reactor.core.CorePublisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BeerService {
  Flux<BeerDTO> listBeers();

  Mono<BeerDTO> getBeerById(Integer beerId);

  Flux<BeerDTO> getBeerByStyle(String beerStyle);

  Mono<BeerDTO> saveNewBeer(BeerDTO beerDTO);

  Mono<BeerDTO> updateBeer(Integer beerId, BeerDTO beerDTO);

  Mono<Void> deleteBeer(Integer beerId);
}
