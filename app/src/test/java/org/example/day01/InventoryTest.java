package org.example.day01;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

class InventoryTest {
    @Test
    void addId_givenId_addsIdToInventory() {
      // Arrange
      Inventory inventory = new Inventory();

      // Act
      inventory.addId("57");

      // Assert
      assertThat(inventory.getIds()).contains("57");
    }

  @Test
  void getIdCount_givenIds_returnsExpectedIdCount() {
    // Arrange
    Inventory inventory = new Inventory();

    // Act
    inventory.addId("57");
    inventory.addId("57");
    inventory.addId("55");
    inventory.addId("57");
    inventory.addId("76");
    inventory.addId("78");

    // Assert
    assertThat(inventory.getIdCount()).isEqualTo(Map.of(
                                                     "57", 3,
                                                     "55", 1,
                                                     "76", 1,
                                                     "78", 1
));
  }
}
