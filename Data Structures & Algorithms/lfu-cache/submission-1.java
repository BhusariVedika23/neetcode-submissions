
public class LFUCache {
    private final int capacity;
    private int minFreq;
    private final Map<Integer, Node> keyToNode;
    private final Map<Integer, LinkedHashSet<Integer>> freqToKeys;

    private static class Node {
        int value;
        int freq;
        Node(int value, int freq) {
            this.value = value;
            this.freq = freq;
        }
    }

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        this.keyToNode = new HashMap<>();
        this.freqToKeys = new HashMap<>();
    }

    public int get(int key) {
        if (!keyToNode.containsKey(key)) return -1;
        Node node = keyToNode.get(key);
        updateFrequency(key, node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity <= 0) return;

        if (keyToNode.containsKey(key)) {
            Node node = keyToNode.get(key);
            node.value = value;
            updateFrequency(key, node);
            return;
        }

        if (keyToNode.size() >= capacity) {
            LinkedHashSet<Integer> minFreqKeys = freqToKeys.get(minFreq);
            int lfuKey = minFreqKeys.iterator().next(); // oldest key (LRU)
            minFreqKeys.remove(lfuKey);
            keyToNode.remove(lfuKey);
        }

        keyToNode.put(key, new Node(value, 1));
        freqToKeys.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    private void updateFrequency(int key, Node node) {
        int oldFreq = node.freq;
        LinkedHashSet<Integer> oldSet = freqToKeys.get(oldFreq);
        oldSet.remove(key);

        if (oldSet.isEmpty()) {
            freqToKeys.remove(oldFreq);
            if (oldFreq == minFreq) {
                minFreq++;
            }
        }

        node.freq++;
        freqToKeys.computeIfAbsent(node.freq, k -> new LinkedHashSet<>()).add(key);
    }
}