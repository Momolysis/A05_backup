package com.comp301.a05iterators;

import java.util.*;

public class ExpandingProximityIterator implements Iterator<Driver> {
  private final List<Driver> drivers;
  private final Position clientPos;
  private final int step;
  private int range;
  private final Set<Driver> used;
  private Driver pending;

  public ExpandingProximityIterator(Iterable<Driver> pool, Position pos, int step) {
    if (pool == null || pos == null) {
      throw new IllegalArgumentException();
    }
    this.drivers = new ArrayList<>();
    for (Driver d : pool) {
      this.drivers.add(d);
    }
    this.clientPos = pos;
    this.step = step;
    this.range = 1;
    this.used = new HashSet<>();
    this.pending = null;
  }

  private void findNext() {
    if (pending != null) return;

    boolean found = false;
    int maxDist = Integer.MAX_VALUE;

    while (!found && !drivers.isEmpty()) {
      for (Driver d : drivers) {
        if (used.contains(d)) continue;
        int dist = clientPos.getManhattanDistanceTo(d.getVehicle().getPosition());
        if ((range == 1 && dist <= 1) ||
            (range > 1 && dist <= range && dist > range - step)) {
          pending = d;
          used.add(d);
          found = true;
          break;
        }
        if (dist < maxDist) {
          maxDist = dist;
        }
      }

      if (!found) {
        boolean allUsed = true;
        for (Driver d : drivers) {
          if (!used.contains(d)) {
            allUsed = false;
            break;
          }
        }
        if (allUsed) break;
        range += step;
      }
    }
  }

  @Override
  public boolean hasNext() {
    findNext();
    return pending != null;
  }

  @Override
  public Driver next() {
    if (!hasNext()) throw new NoSuchElementException();
    Driver d = pending;
    pending = null;
    return d;
  }
}
