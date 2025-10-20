package com.comp301.a05iterators;

import java.util.*;

public class SnakeOrderAcrossPoolsIterator implements Iterator<Driver> {
  private List<Iterator<Driver>> pools;
  private int idx;
  private boolean right;
  private Driver pending;

  public SnakeOrderAcrossPoolsIterator(List<Iterable<Driver>> driverPools) {
    pools = new ArrayList<>();
    for (Iterable<Driver> p : driverPools) {
      pools.add(p.iterator());
    }
    idx = 0;
    right = true;
  }

  private void loadNext() {
    if (pending != null) return;
    while (!pools.isEmpty()) {
      if (idx < 0 || idx >= pools.size()) {
        right = !right;
        idx = right ? 0 : pools.size() - 1;
        continue;
      }
      Iterator<Driver> it = pools.get(idx);
      if (it != null && it.hasNext()) {
        pending = it.next();
        idx += right ? 1 : -1;
        return;
      } else {
        idx += right ? 1 : -1;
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
