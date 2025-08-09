import java.util.HashSet;

public class ArrSequence {

    // Method to find the longest consecutive sequence in an unsorted array
    public int find(int[] nums) {
        // Create a HashSet to store the elements for O(1) lookup
        HashSet<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int longestStreak = 0;

        // Iterate through each number in the array
        for (int num : nums) {
            // Check if it's the start of a sequence
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                // Check consecutive numbers
                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }

                // Update longest streak
                longestStreak = Math.max(longestStreak, currentStreak);
            }
        }

        return longestStreak;
    }

    public static void main(String[] args) {
        ArrSequence arrSequence = new ArrSequence();
        int[] sampleArray = {49, 1, 3, 200, 2, 4, 70, 5};
        System.out.println("The longest consecutive elements sequence length is: " + arrSequence.find(sampleArray));
    }
}

