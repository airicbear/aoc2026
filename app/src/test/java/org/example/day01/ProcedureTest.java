package org.example.day01;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

class ProcedureTest {
  @Test
  void getTopThreeIds_givenIds_returnsExpectedIds() {
    // Arrange
    Inventory inventory = new Inventory();

    inventory.addId("57");
    inventory.addId("57");
    inventory.addId("55");
    inventory.addId("57");
    inventory.addId("76");
    inventory.addId("78");
    inventory.addId("57");
    inventory.addId("45");
    inventory.addId("43");
    inventory.addId("78");
    inventory.addId("43");
    inventory.addId("76");
    inventory.addId("43");
    inventory.addId("78");
    inventory.addId("57");
    inventory.addId("45");
    inventory.addId("57");
    inventory.addId("76");
    inventory.addId("43");
    inventory.addId("43");
    inventory.addId("76");

    Procedure procedure = new Procedure(inventory);
    
    // Act
    List<String> topThreeIds = procedure.getTopThreeIds();
    int topThreeIdsProduct = procedure.getProduct(topThreeIds);

    // Assert
    assertThat(topThreeIds).contains("57", "76", "43");
    assertThat(topThreeIdsProduct).isEqualTo(186276);
  }

  @Test
  void getProduct_givenTopIds_returnsExpectedProduct() throws IOException {
    // Arrange
    Procedure procedure = new Procedure();
    procedure.readInventory("/day01/input.txt");

    // Act
    int topThreeIdsProduct = procedure.getProduct(procedure.getTopThreeIds());

    // Assert
    assertThat(topThreeIdsProduct).isEqualTo(126865256);
  }

  @Test
  void getProduct_givenBottomIds_returnsExpectedProduct() throws IOException {
    // Arrange
    Procedure procedure = new Procedure();
    procedure.readInventory("/day01/input.txt");

    // Act
    int topThreeIdsProduct = procedure.getProduct(procedure.getBottomThreeIds());

    // Assert
    assertThat(topThreeIdsProduct).isEqualTo(22929900);
  }
}
