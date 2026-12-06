package org.example.day03;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

class ForestSurveyTest {
    @Test
    void getSize_givenForest_returnExpectedSize() {
      // Arrange
      ForestSurvey forestSurvey = new ForestSurvey();

      // Act
      forestSurvey.survey("#...#\n.....\n.....\n.....\n#...#");

      // Assert
      assertThat(forestSurvey.getSize()).isEqualTo(new int[]{5, 5});
    }

    @Test
    void countSquaresFrom_givenForest_returnExpectedCount() {
      // Arrange
      ForestSurvey forestSurvey = new ForestSurvey();
      String forest = "#...#\n.....\n.....\n.....\n#...#";

      forestSurvey.printForest(forest);

      // Act
      char[][] forestArray = forestSurvey.toCharArray(forestSurvey.toLines(forest));
      long numSquares = forestSurvey.countSquaresFrom(0, 0, forestArray);

      // Assert
      assertThat(numSquares).isEqualTo(1L);
    }
}
