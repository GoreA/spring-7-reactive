package guru.spring.springreactive.repositories;

import static org.junit.jupiter.api.Assertions.*;

import guru.spring.springreactive.config.DatabaseConfig;
import guru.spring.springreactive.domain.Beer;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.context.annotation.Import;
import tools.jackson.databind.ObjectMapper;

@DataR2dbcTest
@Import(DatabaseConfig.class)
public class BeerRepositoryTest {

  @Autowired
  BeerRepository beerRepository;

  @Test
  void testCreateJson() {
    ObjectMapper objectMapper = new ObjectMapper();

    System.out.println(objectMapper.writeValueAsString(getTestBeer()));
  }

  @Test
  void saveNewBeer() {
    beerRepository.save(getTestBeer())
        .subscribe(beer -> {
          System.out.println(beer.toString());
        });
  }

  public static Beer getTestBeer() {
    return Beer.builder()
        .beerName("Space Dust")
        .beerStyle("IPA")
        .price(BigDecimal.TEN)
        .quantityOnHand(12)
        .upc("123213")
        .build();
  }
}