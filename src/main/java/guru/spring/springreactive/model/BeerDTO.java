package guru.spring.springreactive.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeerDTO {

  private Integer id;
  @NotBlank
  @Size(min = 3, max = 255)
  private String beerName;

  @Size(min = 3, max = 255)
  private String beerStyle;

  @Size(min = 3, max = 55)
  private String upc;

  @NotNull
  private Integer quantityOnHand;
  private BigDecimal price;
  private LocalDateTime createdDate;
  private LocalDateTime lastModifiedDate;

}
