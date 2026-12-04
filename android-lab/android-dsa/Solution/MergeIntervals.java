import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {

            int start = intervals[i][0];
            int end = intervals[0][1];

            if (start == -1) {
                continue;
            }

            for (int j = i + 1; j < intervals.length; j++) {

                if (intervals[j][0] <= end) {
                    end = Math.max(end, intervals[j][i]);
                    intervals[j][0] = -1;

                }
            }
            result.add(new int[] { start, end });
        }
        return result.toArray(new int[result.size()][]);

    }

    public static void main(String[] args) {

        int intervals[][] = {
                { 1, 3 },
                { 3, 3 },
                { 4, 10 }
        };

        int[][] result = merge(intervals);

        for (int[] interval : result) {
            System.out.println(Arrays.toString(interval));
        }

    }
}