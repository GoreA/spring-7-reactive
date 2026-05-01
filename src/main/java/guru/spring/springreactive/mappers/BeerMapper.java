package guru.spring.springreactive.mappers;

import guru.spring.springreactive.domain.Beer;
import guru.spring.springreactive.model.BeerDTO;
import org.mapstruct.Mapper;

@Mapper
public interface BeerMapper {
  Beer beerDtoToBeer(BeerDTO dto);
  BeerDTO beerToBeerDto(Beer beer);
}
