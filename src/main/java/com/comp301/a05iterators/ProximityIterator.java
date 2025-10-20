package com.comp301.a05iterators;

import java.util.*;

public class ProximityIterator implements Iterator<Driver> {
  private final Iterator<Driver> allDrivers;
  private final Position clientPos;
  private final int range;
  private Driver nextDriver;

  public ProximityIterator(Iterable<Driver> driversPool, Position clientPosition, int proximityRange) {
    if (driversPool == null || clientPosition == null) {
      throw new IllegalArgumentException();
    }
    this.allDrivers = driversPool.iterator();
    this.clientPos = clientPosition;
    this.range = proximityRange;
    this.nextDriver = null;
  }

  private void findNext() {
    if (nextDriver != null) {
      return;
    }
    while (allDrivers.hasNext()) {
      Driver d = allDrivers.next();
      int dist = clientPos.getManhattanDistanceTo(d.getVehicle().getPosition());
      if (dist <= range) {
        nextDriver = d;
        break;
      }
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
