package com.epam.mjc.collections.set;

import java.util.HashSet;
import java.util.Set;

public class SetCombinationCreator {
    public Set<String> createSetCombination(Set<String> firstSet, Set<String> secondSet, Set<String> thirdSet) {
        Set<String> result = new HashSet<>();

        Set<String> temp = new HashSet<>(firstSet);
        temp.retainAll(secondSet);
        temp.removeAll(thirdSet);

        Set<String> temp2 = new HashSet<>(thirdSet);
        temp2.removeAll(firstSet);
        temp2.removeAll(secondSet);

        result.addAll(temp);
        result.addAll(temp2);

        return result;
    }
}
