package org.example.day03;

class ForestSurvey {
  private int[] size;

  ForestSurvey() {
    this.size = new int[]{0, 0};
  }

  public void survey(String forest) {
    String[] lines = forest.split("\n");

    this.size[0] = lines.length;
    this.size[1] = lines[0].length();

    
  }

  public int[] getSize() {
    return this.size;
  }

  public long countSquaresFrom(int row, int col, char[][] forest) {
    if (forest[row][col] != '#') {
      return 0L;
    }

    long count = 0L;
    
    for (int i = row; i < forest.length - 1; i++) {
      if (forest[row + i][col + i] == '#' && forest[row + i][col] == '#' && forest[row][col + i] == '#') {
        printForest(forest);
        System.out.println("row = " + row);
        System.out.println("col = " + col);
        System.out.println("i = " + i);
        System.out.println("count = " + count);
        count++;
      }
    }

    return count;
  }

  public String[] toLines(String forest) {
    return forest.split("\n");
  }

  public char[][] toCharArray(String[] forestLines) {
    char[][] array = new char[forestLines.length][forestLines[0].length()];

    for (int i = 0; i < forestLines.length; i++) {
      for (int j = 0; j < forestLines[i].length(); j++) {
        array[i][j] = forestLines[i].charAt(j);
      }
    }

    return array;
  }

  public void printForest(String forest) {
    System.out.println(forest);
  }

  public void printForest(char[][] forest) {
    for (int i = 0; i < forest.length; i++) {
      for (int j = 0; j < forest[i].length; j++) {
        System.out.print(forest[i][j]);
      }
      System.out.println();
    }
  }
}
