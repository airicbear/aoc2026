package org.example.day01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Inventory {

  private List<String> ids;

  public Inventory() {
    this.ids = new ArrayList<>();
  }
  
  public void addId(String id) {
    this.ids.add(id);
  }

  public List<String> getIds() {
    return this.ids;
  }

  public Map<String, Integer> getIdCount() {
    Map<String, Integer> map = new HashMap<>();

    for (String id : this.ids) {
      map.merge(id, 1, Integer::sum);
    }

    return map;
  }
}
