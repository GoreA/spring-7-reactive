package guru.spring.springreactive.controllers;

import static guru.spring.springreactive.repositories.BeerRepositoryTest.getTestBeer;

import guru.spring.springreactive.domain.Beer;
import guru.spring.springreactive.model.BeerDTO;
import guru.spring.springreactive.repositories.BeerRepositoryTest;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@SpringBootTest
@AutoConfigureWebTestClient
class BeerControllerTest {

  @Autowired
  WebTestClient webTestClient;

  @Test
  @Order(999)
  void deleteById() {
    webTestClient.delete()
        .uri(BeerController.BEER_PATH_ID, 1)
        .exchange()
        .expectStatus().isNoContent();
  }

  @Test
  @Order(999)
  void deleteByIdNotFound() {
    webTestClient.delete()
        .uri(BeerController.BEER_PATH_ID, 10000)
        .exchange()
        .expectStatus().isNotFound();
  }

  @Test
  @Order(4)
  void testUpdateBeer() {
    webTestClient.put()
        .uri(BeerController.BEER_PATH_ID, 1)
        .body(Mono.just(getTestBeer()), BeerDTO.class)
        .exchange()
        .expectStatus().isNoContent();
  }

  @Test
  @Order(4)
  void testUpdateBeerNotFound() {
    webTestClient.put()
        .uri(BeerController.BEER_PATH_ID, 0)
        .body(Mono.just(getTestBeer()), BeerDTO.class)
        .exchange()
        .expectStatus().isNoContent();
  }

  @Test
  @Order(4)
  void testUpdateBeerBadRequest() {
    Beer testBeer = BeerRepositoryTest.getTestBeer();
    testBeer.setBeerStyle("");

    webTestClient.put()
        .uri(BeerController.BEER_PATH_ID, 1)
        .body(Mono.just(testBeer), BeerDTO.class)
        .exchange()
        .expectStatus().isBadRequest();
  }

  @Test
  //@Order(3)
  void testCreateBeer() {

    webTestClient.post().uri(BeerController.BEER_PATH)
        .body(Mono.just(getTestBeer()), BeerDTO.class)
        .header("Content-Type", "application/json")
        .exchange()
        .expectStatus().isCreated()
        .expectHeader().location("http://localhost:8080/api/v2/beer/4");
  }

  @Test
  void testCreateBeerBadData() {
    Beer testBeer = BeerRepositoryTest.getTestBeer();
    testBeer.setBeerName("");

    webTestClient.post().uri(BeerController.BEER_PATH)
        .body(Mono.just(testBeer), BeerDTO.class)
        .header("Content-Type", "application/json")
        .exchange()
        .expectStatus().isBadRequest();
  }

  @Test
  @Order(1)
  void testGetById() {
    webTestClient.get().uri(BeerController.BEER_PATH_ID, 1)
        .exchange()
        .expectStatus().isOk()
        .expectHeader().valueEquals("Content-type", "application/json")
        .expectBody(BeerDTO.class);
  }

  @Test
  @Order(1)
  void testGetByIdNotFound() {
    webTestClient.get().uri(BeerController.BEER_PATH_ID, 0)
        .exchange()
        .expectStatus().isNotFound();
  }

  @Test
  @Order(2)
  void testListBeers() {
    webTestClient.get().uri(BeerController.BEER_PATH)
        .exchange()
        .expectStatus().isOk()
        .expectHeader().valueEquals("Content-type", "application/json")
        .expectBody().jsonPath("$.size()").isEqualTo(3);
  }
}