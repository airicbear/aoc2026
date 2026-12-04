package org.example.day02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;

class Robot {
  private char currentWaypoint;
  private long distanceTraveled;
  private String waypoints;
  private Map<Long, List<Long>> waypointMap;

  public Robot() {
    this.currentWaypoint = 'r';
    this.distanceTraveled = 0L;
    this.waypoints = "roygbv";
    this.waypointMap = new HashMap<>();
  }

  public Map<Character, Long> calculateProgramWaypointCount(String program) {
    Map<Character, Long> programWaypointCount = new HashMap<>();

    for (char waypoint : program.toCharArray()) {
      programWaypointCount.merge(waypoint, 1L, Long::sum);
    }

    return programWaypointCount;
  }

  public Map<Character, Long> calculateDistances(char waypointA) {
    Map<Character, Long> distances = new HashMap<>();

    for (char waypointB : this.waypoints.toCharArray()) {
      distances.put(waypointB, this.calculateDistance(waypointA, waypointB));
    }

    return distances;
  }

  public List<Character> calculatePriority(char waypointA) {
    Map<Character, Long> distances = this.calculateDistances(waypointA);
    PriorityQueue<Map.Entry<Character, Long>> priorityQueue = new PriorityQueue<>((a, b) -> Long.compare(b.getValue(), a.getValue()));

    List<Character> priority = new ArrayList<>();

    for (Map.Entry<Character, Long> entry : distances.entrySet()) {
      priorityQueue.add(entry);
    }

    while (!priorityQueue.isEmpty()) {
      priority.add(priorityQueue.poll().getKey());
    }

    return priority;
  }

  public long calculateDistance(char waypointA, char waypointB) {
    long indexA = this.waypoints.indexOf(waypointA);
    long indexB = this.waypoints.indexOf(waypointB);

    if (indexA == indexB) {
      return this.waypoints.length();
    } else if (indexA < indexB) {
      return indexB - indexA;
    } else {
      return this.waypoints.length() - (indexA - indexB);
    }
  }

  public Map<Character, List<Character>> calculatePriorities() {
    Map<Character, List<Character>> priorities = new HashMap<>();

    for (char waypoint : this.waypoints.toCharArray()) {
      priorities.put(waypoint, this.calculatePriority(waypoint));
    }

    return priorities;
  }

  public Optional<Character> findNext(char waypoint, Map<Character, Long> programWaypointCount, Map<Character, List<Character>> priorities) {
    List<Character> priority = priorities.get(waypoint);

    for (char c : priority) {
      if (programWaypointCount.getOrDefault(c, 0L) > 0L) {
        programWaypointCount.merge(c, -1L, Long::sum);

        return Optional.of(c);
      }
    }

    return Optional.empty();
  }

  public String optimize(String program) {
    StringBuilder stringBuilder = new StringBuilder();
    Map<Character, List<Character>> priorities = this.calculatePriorities();
    Map<Character, Long> programWaypointCount = this.calculateProgramWaypointCount(program);
    
    char waypoint = 'r';
    Optional<Character> nextWaypoint = this.findNext(waypoint, programWaypointCount, priorities);

    while (nextWaypoint.isPresent()) {
      stringBuilder.append(nextWaypoint.get());
      nextWaypoint = this.findNext(waypoint, programWaypointCount, priorities);
    }

    assert (stringBuilder.length() == program.length());
    
    return stringBuilder.toString();
  }

  public void runProgram(String program) {
    for (char nextWaypoint : program.toCharArray()) {
      this.distanceTraveled += calculateDistance(this.currentWaypoint, nextWaypoint);
      this.currentWaypoint = nextWaypoint;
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
