package com.comp301.a05iterators;

import java.util.*;

public class ExpandingProximityIterator implements Iterator<Driver> {
  private Iterable<Driver> pool;
  private Position clientPos;
  private int step;
  private int curRange;
  private Set<Driver> used;
  private Driver nextDriver;
  private boolean currentlyActive;

  public ExpandingProximityIterator(Iterable<Driver> driversPool, Position clientPosition, int expansionStep) {
    this.pool = driversPool;
    this.clientPos = clientPosition;
    this.step = expansionStep;
    this.curRange = 1;
    this.used = new HashSet<>();
    this.nextDriver = null;
    this.currentlyActive = true;
  }

  private void findNext() {
    if (nextDriver != null) {
      return;
    }
    Iterator<Driver> it = pool.iterator();
    Driver maybe = null;
    while (it.hasNext()) {
      Driver d = it.next();
      if (used.contains(d)) {
        continue;
      }
      Position pos = d.getVehicle().getPosition();
      int dist = clientPos.getManhattanDistanceTo(pos);
      boolean inRange = dist <= curRange;
      boolean tooClose = dist <= curRange - step;

      if (inRange && !tooClose) {
        maybe = d;
        used.add(d);
        break;
      }
    }
    if (maybe != null) {
      nextDriver = maybe;
    }
    boolean anyLeft = false;
    for (Driver d : pool) {
      if (!used.contains(d)) {
        anyLeft = true;
        break;
      }
    }
    if (anyLeft) {
      curRange += step;
      findNext();
    } else {
      currentlyActive = false;
    }
  }

  @Override
  public boolean hasNext() {
    findNext();
    return nextDriver != null;
  }

  @Override
  public Driver next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }
    Driver d = nextDriver;
    nextDriver = null;
    return d;
  }
}








