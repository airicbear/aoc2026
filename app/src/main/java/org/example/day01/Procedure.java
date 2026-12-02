package org.example.day01;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Procedure {
  private Inventory inventory;

  public Procedure() {
    this.inventory = new Inventory();
  }

  public Procedure(Inventory inventory) {
    this.inventory = inventory;
  }

  public List<String> getTopThreeIds() {
    List<String> topThreeIds = new ArrayList<>();
    PriorityQueue<Map.Entry<String, Integer>> priorityQueue = new PriorityQueue<>((a, b) -> {
        return Integer.compare(b.getValue(), a.getValue());
    });

    for (Map.Entry<String, Integer> entry : inventory.getIdCount().entrySet()) {
      priorityQueue.add(entry);
    }

    for (int i = 0; i < 3; i++) {
      topThreeIds.add(priorityQueue.poll().getKey());
    }

    return topThreeIds;
  }

  public List<String> getBottomThreeIds() {
    List<String> topThreeIds = new ArrayList<>();
    PriorityQueue<Map.Entry<String, Integer>> priorityQueue = new PriorityQueue<>((a, b) -> {
        return Integer.compare(a.getValue(), b.getValue());
    });

    for (Map.Entry<String, Integer> entry : inventory.getIdCount().entrySet()) {
      priorityQueue.add(entry);
    }

    for (int i = 0; i < 3; i++) {
      topThreeIds.add(priorityQueue.poll().getKey());
    }

    return topThreeIds;
  }

  public int getProduct(List<String> ids) {
    int product = 1;

    for (String id : ids) {
      product *= Integer.parseInt(id);
    }

    return product;
  }

  public Inventory readInventory(String path) throws IOException {
    String input = this.readResource(path);
    var lines = input.lines().toList();

    Inventory inventory = new Inventory();

    for (String line : lines) {
      inventory.addId(line);
    }

    this.inventory = inventory;

    return inventory;
  }

  public String readResource(String path) throws IOException {
    try (var stream = getClass().getResourceAsStream(path)) {
      if (stream == null) {
        throw new IOException("Resource not found: " + path);
      }

      return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
    }
  }
}
