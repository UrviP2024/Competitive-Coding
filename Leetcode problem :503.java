Intuition

To efficiently find the next greater element for each position in a circular array:

If we scan rightwards and wrap around, some elements’ greater values may occur after the end — so simulate circular behavior.

Instead of checking every element (which is slow), we use a monotonic stack that helps track potential next greater elements.

We iterate twice over the array (from end to start) using modulo, so every element can see all elements ahead in circular order.

  🔧 Approach

Result Array: Create an int[] ans with default values (e.g., -1) — if a greater value isn’t found, it stays -1.

Monotonic Stack: Use a stack that will store potential greater elements as we traverse.

Traverse Twice: Loop from 2 * n - 1 down to 0, and use i % n to access circular elements.

Pop from the stack while the top is less than or equal to the current number — those values can’t be next greater elements anymore.

After popping smaller values, if the stack still has elements, the top is the next greater element for nums[i % n].

Then push the current value onto the stack — it may serve as a candidate for future elements further left.

  📈 Complexity

Time Complexity:
✔️ O(n)
Each element is pushed and popped at most once from the stack; scanning the virtual “2n” elements only results in linear work overall.

Space Complexity:
✔️ O(n)
Extra space for the result array and the stack holding at most n elements.

solution:

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        LinkedList<Integer> stack = new  LinkedList <>();
        int[] ans = new int [nums.length];
        int n = nums.length;

        for(int i= 2*n-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peekLast() <=nums[i%n]){
                stack.removeLast();
            }
            ans[i%n] = stack.isEmpty() ? -1: stack.peekLast();

            stack.addLast(nums[i%n]);
        }
        return ans;
    }
}
