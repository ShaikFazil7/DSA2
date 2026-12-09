package W3D3T4;


import java.util.*;

public class DuplicateOpt {
    public static void main(String[] args) {

        int arr[] = {101, 205, 301, 205, 405, 101, 501};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new LinkedHashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println("Duplicate IDs: " + duplicates);
    }
}

