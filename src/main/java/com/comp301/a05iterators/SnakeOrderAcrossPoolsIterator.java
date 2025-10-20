package com.comp301.a05iterators;

import java.util.*;

public class SnakeOrderAcrossPoolsIterator implements Iterator<Driver> {
  private final List<Iterator<Driver>> pools;
  private int idx;
  private boolean right;
  private Driver pending;
  private int exhaustedCount;

  public SnakeOrderAcrossPoolsIterator(List<Iterable<Driver>> driverPools) {
    pools = new ArrayList<>();
    for (Iterable<Driver> p : driverPools) {
      pools.add(p.iterator());
    }
    idx = 0;
    right = true;
    pending = null;
    exhaustedCount = 0;
  }

  private void loadNext() {
    if (pending != null) {
      return;
    }

    int safety = pools.size() * 4; // 防止死循环
    int steps = 0;

    while (steps < safety && exhaustedCount < pools.size()) {
      if (idx < 0 || idx >= pools.size()) {
        right = !right;
        idx = right ? 0 : pools.size() - 1;
        steps++;
        continue;
      }

      Iterator<Driver> it = pools.get(idx);

      if (it != null && it.hasNext()) {
        pending = it.next();
        idx += right ? 1 : -1;
        return;
      } else {
        if (it != null) {
          pools.set(idx, null);
          exhaustedCount++;
        }
        idx += right ? 1 : -1;
        steps++;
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
