package org.example.day02;

import java.util.Map;

class Robot {
  private char currentWaypoint;
  private long distanceTraveled;
  private String waypoints;

  public Robot() {
    this.currentWaypoint = 'r';
    this.distanceTraveled = 0L;
    this.waypoints = "roygbv";
  }

  public void runProgram(String program) {
    printCurrentPosition();
    
    for (char nextWaypoint : program.toCharArray()) {
      long X = this.waypoints.indexOf(this.currentWaypoint);
      long Y = this.waypoints.indexOf(nextWaypoint);

      if (X == Y) {
        this.distanceTraveled += this.waypoints.length();
      } else if (X < Y) {
        this.distanceTraveled += Y - X;
      } else if (X > Y) {
        this.distanceTraveled += this.waypoints.length() - (X - Y);
      }

      // [0, 0] -> 6
      // [0, 1] -> 1
      // [0, 2] -> 2
      // [0, 3] -> 3
      // [0, 4] -> 4
      // [0, 5] -> 5
      // [1, 0] -> 5
      // [2, 0] -> 4
      // [3, 0] -> 3
      // [4, 0] -> 2
      // [5, 0] -> 1
      // [5, 1] -> 2
      // [5, 2] -> 3
      // [5, 3] -> 4
      // [5, 4] -> 5
      // [1, 1] -> 6
      // [1, 2] -> 1
      // [1, 3] -> 2
      // [1, 4] -> 3
      // [1, 5] -> 4
      // [4, 4] -> 6
      // [4, 5] -> 1
      // [5, 4] -> 5
      
      // if X == Y, 6 else |X - Y|

      System.out.println("Next stop: " + nextWaypoint);
      System.out.println("X="+X);
      System.out.println("Y="+Y);
      System.out.println();

      this.currentWaypoint = nextWaypoint;

      printCurrentPosition();
    }
  }

  public long getDistanceTraveled() {
    return this.distanceTraveled;
  }

  public void printCurrentPosition() {
    for (int i = 0; i < 20; i++) {
      System.out.print(this.waypoints.charAt(i % this.waypoints.length()));
    }

    System.out.println();

    for (long i = 0; i < this.distanceTraveled; i++) {
      System.out.print(" ");
    }

    System.out.print("^");

    System.out.println();
    System.out.println("distanceTraveled = " + this.distanceTraveled);
  }
}
