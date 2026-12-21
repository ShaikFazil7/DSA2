import java.util.ArrayList;
import java.util.List;

public class SummaryRange {
    public List<String> summaryRanges(int[] nums)
    {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < nums.length) {
            int start = nums[i];
            while (i + 1 < nums.length && (long) nums[i + 1] == (long) nums[i] + 1) {
                i++;
            }
            result.add(start == nums[i] ? String.valueOf(start) : start + "->" + nums[i]);
            i++;
        }
        return result;
    }
}
