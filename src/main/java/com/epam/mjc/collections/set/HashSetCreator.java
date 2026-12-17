package com.epam.mjc.collections.set;

import java.util.HashSet;
import java.util.List;

public class HashSetCreator {
    public HashSet<Integer> createHashSet(List<Integer> sourceList) {
        HashSet<Integer> result = new HashSet<>(sourceList.size());
        for (Integer number : sourceList) {
            int current = number;
            if (current % 2 == 0) {
                while (current % 2 == 0) {
                    result.add(current);
                    current /= 2;
                }
                result.add(current);
            } else {
                result.add(current);
                result.add(current * 2);
            }
        }
        return result;
    }
}
