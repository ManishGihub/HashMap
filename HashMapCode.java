import java.util.*;

public class HashMapCode{

    static class HashMap<K,V>{
        private class Node{
            K key;
            V value;

            punlic Node(K key, V value){
                this.key = key;
                this.value = value;
            }
        }

        // @SuppressWarnings("unchecked");
        private int n; //n = no.of nodes
        private int N; //N = number of buckets;
        private LinkedList<Node> buckets[];

        public HashMap(){
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0;i<4;i++){
                this.buckets[i] = new LinkedList<>();
            }
        }
    }

    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("India", 190);
        map.put("US", 100);
        map.put("China", 150);
    }
}