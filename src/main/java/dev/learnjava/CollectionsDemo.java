package dev.learnjava;

import java.util.*;

public final class CollectionsDemo {
    private CollectionsDemo() {}
    public static void run() {
        BasicsDemo.heading("8. Collections framework");
        List<String> list = new ArrayList<>(List.of("pear", "apple", "pear"));
        list.sort(Comparator.naturalOrder());
        Set<String> unique = new LinkedHashSet<>(list);
        Map<String, Integer> counts = new HashMap<>();
        for (String word : list) counts.merge(word, 1, Integer::sum);
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("first"); queue.offer("second");
        System.out.println("list=" + list + ", set=" + unique + ", counts=" + counts);
        System.out.println("queue poll=" + queue.poll());
        Iterator<String> iterator = unique.iterator();
        while (iterator.hasNext()) System.out.println("item=" + iterator.next());
    }
}
