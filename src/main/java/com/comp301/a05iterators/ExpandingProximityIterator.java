package com.comp301.a05iterators;

import java.util.*;

public class ExpandingProximityIterator implements Iterator<Driver> {
  private final Iterable<Driver> pool;
  private final Position clientP;
  private final int step;
  private int curLimit;
  private final Set<Driver> visited;
  private Driver pending;
  private boolean stillSearching;

  public ExpandingProximityIterator(Iterable<Driver> driversPool, Position clientPosition, int expansionStep) {
    this.pool = driversPool;
    this.clientP = clientPosition;
    this.step = expansionStep;
    this.curLimit = 1;
    this.visited = new HashSet<>();
    this.pending = null;
    this.stillSearching = true;
  }

  private void loadNext() {
    if (pending != null || !stillSearching) {
      return;
    }

    boolean found = false;

    Iterator<Driver> it = pool.iterator();
    while (it.hasNext()) {
      Driver d = it.next();
      if (visited.contains(d)) {
        continue;
      }
      int dist = clientP.getManhattanDistanceTo(d.getVehicle().getPosition());

      if ((curLimit == 1 && dist <= 1) ||
          (curLimit > 1 && dist <= curLimit && dist > curLimit - step)) {
        pending = d;
        visited.add(d);
        found = true;
        break;
      }
    }

    if (!found) {
      boolean hasUnvisited = false;
      for (Driver d : pool) {
        if (!visited.contains(d)) {
          hasUnvisited = true;
          break;
        }
      }
      if (hasUnvisited) {
        curLimit += step;
      } else {
        stillSearching = false;
      }
    }
  }

  @Override
  public boolean hasNext() {
    loadNext();
    return pending != null;
  }

  @Override
  public Driver next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }
    Driver result = pending;
    pending = null;
    return result;
  }
}
