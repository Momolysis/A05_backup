package com.comp301.a05iterators;

import java.util.*;

public class ProximityIterator implements Iterator<Driver> {
  private Iterator<Driver> allDrivers;
  private Position clientP;
  private int range;
  private Driver pending;

  public ProximityIterator(Iterable<Driver> driversPool, Position clientPosition, int proximityRange) {
    this.allDrivers = driversPool.iterator();
    this.clientP = clientPosition;
    this.range = proximityRange;
  }

  private void loadNext() {
    if (pending != null) return;
    while (allDrivers.hasNext()) {
      Driver d = allDrivers.next();
      if (clientP.getManhattanDistanceTo(d.getVehicle().getPosition()) <= range) {
        pending = d;
        break;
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
    if (!hasNext()) throw new NoSuchElementException();
    Driver tmp = pending;
    pending = null;
    return tmp;
  }
}
