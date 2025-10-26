import java.util.Comparator;

public class SelectionSort {
    // Generic selection sort that uses a Comparator<T>
    public static <T> void selectionSort(java.util.List<T> list, Comparator<? super T> cmp) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                T a = list.get(j);
                T b = list.get(minIdx);
                if (cmp.compare(a, b) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                T tmp = list.get(i);
                list.set(i, list.get(minIdx));
                list.set(minIdx, tmp);
            }
        }
    }
}
