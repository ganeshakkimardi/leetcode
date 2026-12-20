| Topic | Question | Difficulty | Details |
|---|---|---|---|
| Array | **LC169 – Majority Element** | Easy | **Boyer–Moore Majority Vote Algorithm** → Maintain `count` and `number`. If the current number is the same, increment `count`. If different, decrement `count`. If `count` becomes `0`, update `number` to the current element. |
| Array | **LC414 – Third Maximum Number** | Easy | Sort the array. If the count of unique elements is `3`, return the third maximum; otherwise, return the maximum. |
| Array | **LC229 – Majority Element II** | Medium | At most **2 elements** can be in the answer. Use a map to count all numbers. If `count > threshold (length / 3)`, add it to the result array. |
| Array | **LC189 – Rotate Array** | Medium | Use extra array logic: `rotated[(i + k) % len] = nums[i];` |
| Array | **LC287 – Find the Duplicate Number** | Medium | Get index `ind`. For each iteration, update `nums[ind] = -nums[ind]`. If `nums[ind] < 0`, return `ind`. |
| Array | **LC238 – Product of Array Except Self** | Medium | Use prefix and suffix product arrays. |
| Backtracking | **LC46 – Permutations** | Medium | Use DFS (backtracking) with a `used` set to track visited elements. |
| Binary Search | **LC704 – Binary Search** | Easy | Divide and conquer approach. If not found, update `high = mid - 1` or `low = mid + 1`. |
| Binary Search | **LC33 – Search in Rotated Sorted Array** | Medium | Apply binary search with conditions based on sorted halves. |
| Binary Search | **LC74 – Search a 2D Matrix** | Medium | Treat the matrix as a 1D array. Use binary search to find the target. |
| Binary Search | **LC153 – Find Minimum in Rotated Sorted Array** | Medium | Use binary search to find the pivot (minimum element). |
| Binary Search | **LC875 – Koko Eating Bananas** | Medium | Apply binary search on eating speed. |
| Binary Search | **LC981 – Time Based Key-Value Store** | Medium | Store key with a list of `(timestamp, value)` pairs and use binary search on timestamps. |
| Binary Search | **LC4 – Median of Two Sorted Arrays** | Hard | Take a new array, add both arrays to it, sort it, and return the middle element or `(mid + mid+1) / 2`. |
| DP | **LC746 – Min Cost Climbing Stairs** | Easy | 1D DP. Start iterating from `i = 2` and calculate `cost[i] + Math.min(dp[i-1], dp[i-2])`. |
| DP | **LC53 – Maximum Subarray** | Medium | Maintain `currentSum` and `maxSum` while iterating through the array. Add each element to `currentSum`, update `maxSum` whenever `currentSum` is larger, and reset `currentSum = 0` if it becomes negative. |
| DP | **LC63 – Unique Paths II** | Medium | Use a single 1D DP array. Update the DP array for each row, checking whether the current cell is an obstacle before updating the number of paths. |
| DP | **LC198 – House Robber** | Medium | Use 1D DP. At each index, calculate `dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i])`. |
| DP | **LC213 – House Robber II** | Medium | Call the House Robber method twice: once for indices `0` to `n-2` and once for indices `1` to `n-1`. Use 1D DP. |
| DP | **LC300 – Longest Increasing Subsequence** | Medium | Use DP where `dp[i]` stores the length of the longest increasing subsequence ending at index `i`. For each element, check all previous elements; if `nums[j] < nums[i]`, update `dp[i] = Math.max(dp[i], dp[j] + 1)`. |
| DP | **LC123 – Best Time to Buy and Sell Stock III** | Hard | Track four variables: `b1 = Math.min(b1, price)`, `s1 = Math.max(s1, price - b1)`, `b2 = Math.min(b2, price - s1)`, `s2 = Math.max(s2, price - b2)`. |
| Greedy | **LC121 – Best Time to Buy and Sell Stock I** | Easy | Track minimum price and calculate max profit using `Math.max(maxProfit, prices[i] - minPrice)`. |
| Greedy | **LC55 – Jump Game** | Medium | Start from the second last index. Check if `i + nums[i] >= goal`. If yes, update `goal = i`. Finally, return `goal == 0`. |
| Greedy | **LC122 – Best Time to Buy and Sell Stock II** | Medium | Sum all positive differences. If `prices[i] > prices[i-1]`, then `profit += prices[i] - prices[i-1]`. |
| Greedy | **LC45 – Jump Game II** | Medium | Track `currentEnd` and `farthest` reach. Increment jumps only when the current range ends. `farthest = Math.max(farthest, i + nums[i])`; if `i == currentEnd`, increment jumps and update `currentEnd = farthest`. |
| Greedy | **LC134 – Gas Station** | Medium | If `totalGas < totalCost`, return `-1`. Calculate `currentGas += gas[i] - cost[i]`. If `currentGas < 0`, reset it to `0` and update `start = i + 1`. Return `start`. |
| Greedy | **LC435 – Non Overlapping Intervals** | Medium | Greedy choice: on overlap, keep the interval with the smaller end and remove the other. Sort by end. If `curr.start < end`, increment `remove`; otherwise, update `end = curr.end`. |
| Linked List | **LC141 – Linked List Cycle** | Easy | Floyd’s cycle detection algorithm (slow and fast pointers). |
| Linked List | **LC206 – Reverse Linked List** | Easy | Iterative pointer reversal: `while (head != null) { ListNode temp = head.next; head.next = node; node = head; head = temp; } return node;` |
| Linked List | **LC21 – Merge Two Sorted Lists** | Easy | Iteratively merge by comparing `list1.val` and `list2.val`. |
| Linked List | **LC876 – Middle of the Linked List** | Easy | Use fast and slow pointers. Move slow by one step and fast by two steps. |
| Linked List | **LC19 – Remove Nth Node From End of List** | Medium | Use two pointers. Move `fast` pointer `n` times, then move both `slow` and `fast`. When `fast` becomes null, remove the node pointed by `slow`. |
| Linked List | **LC24 – Swap Nodes in Pairs** | Medium | Add a dummy (`prev`) node at the beginning. Set `first` and `second` to the first two nodes, swap them, and update `prev = first`. |
| Linked List | **LC138 – Copy List With Random Pointer** | Medium | Use hashmap or node-copying technique to clone nodes and random pointers. |
| Linked List | **LC143 – Reorder List** | Medium | Split list using fast/slow pointers, reverse the second half, then merge first list with reversed second list. |
| Set | **LC217 – Contains Duplicate** | Easy | Use a set. If `set.contains(i)` return true; otherwise false. |
| Set | **LC2441 – Largest Positive Integer That Exists With Its Negative** | Easy | Use a set to store all elements. Iterate again and check `set.contains(-nums[i])`. Return the maximum positive number found. |
| Set | **LC128 – Longest Consecutive Sequence** | Medium | Start counting only from sequence heads. |
| Set | **LC1461 – Check If String Contains All Binary Codes of Size K** | Medium | Use a set and add `s.substring(i, i + k)`. If `set.size() == 2^k`, return true. |
| Sliding Window | **LC1876 – Substrings of Size Three With Distinct Characters** | Easy | Use left and right pointers with a map. If window size is 3 and map size is 3, increment count. |
| Sliding Window | **LC3 – Longest Substring Without Repeating Characters** | Medium | Expand sliding window and shrink when repetition occurs. |
| Sliding Window | **LC187 – Repeated DNA Sequences** | Medium | Use sliding window + set to track repeated sequences. |
| Sliding Window | **LC424 – Longest Repeating Character Replacement** | Medium | Sliding window approach while tracking max frequency. |
| Sliding Window | **LC567 – Permutation in String** | Medium | Use frequency count and sliding window. |
| Sliding Window | **LC1423 – Maximum Points You Can Obtain From Cards** | Medium | Use sliding window on total sum and subtract minimum subarray. |
| Sliding Window | **LC2461 – Maximum Sum of Distinct Subarrays With Length K** | Medium | Sliding window using set and sum tracking. |
| Sliding Window | **LC209 – Minimum Size Subarray Sum** | Medium | Use the sliding window technique with left and right pointers. Expand the window by moving right and shrink it by moving left whenever the target sum is reached. |
| Sliding Window | **LC76 – Minimum Window Substring** | Hard | Use `int[] arr = new int[128]`. Read all characters from `t` into the array. Iterate through `s`: if `arr[s[end++]]-- > 0`, decrement `count`. While `count == 0`, update minimum window length and move the start pointer. |
| Stack | **LC20 – Valid Parentheses** | Easy | Use stack to match brackets. |
| Stack | **LC155 – Min Stack** | Medium | Use auxiliary stack or store `(value, min)` pairs. |
| Stack | **LC150 – Evaluate Reverse Polish Notation** | Medium | Use stack to store operands. |
| Stack | **LC739 – Daily Temperatures** | Medium | Use a decreasing stack. Store indices and pop while `temperatures[stack.peek()] < temperatures[i]`. |
| Stack | **LC853 – Car Fleet** | Medium | Sort cars by position and process using stack logic. |
| String | **LC14 – Longest Common Prefix** | Easy | Compare characters across all strings. |
| String | **LC409 – Longest Palindrome** | Easy | Create an array of size `128` and count character frequencies. For even counts, add the full count; for odd counts, add `count - 1`. If any odd count exists, add `1` to the result. |
| String | **LC13 – Roman to Integer** | Easy | Add all Roman numeral values using a map and subtract when a smaller value precedes a larger value. |
| String | **LC6 – Zigzag Conversion** | Medium | Simulate zigzag row traversal. |
| String | **LC8 – String to Integer (atoi)** | Medium | Trim spaces, handle sign, and manage overflow. |
| String | **LC12 – Integer to Roman** | Medium | Use `int[] values = {1000,900,500,400,100,90,50,40,10,9,5,4,1}` and corresponding symbols. Use StringBuilder and subtract values while `num >= values[i]`. |
| String | **LC5 – Longest Palindromic Substring** | Medium | Expand around center technique. |
| Two Pointers | **LC26 – Remove Duplicates From Sorted Array** | Easy | If `nums[i] != nums[j]`, assign `nums[i+1] = nums[j]` and increment `i`. |
| Two Pointers | **LC283 – Move Zeroes** | Easy | Use `left` and `right` pointers. Iterate using `right`. If `nums[right] != 0`, swap `left` and `right`, then increment `left`. |
| Two Pointers | **LC11 – Container With Most Water** | Medium | Use left and right pointers. Move the pointer with the smaller height and calculate max area. |
| Two Pointers | **LC16 – 3Sum Closest** | Medium | Sort array. Fix one index and use two pointers. Update closest sum using absolute difference comparison. |
| Two Pointers | **LC80 – Remove Duplicates From Sorted Array II** | Medium | Initialize `i = j = 2`. If `nums[i] != nums[j-2]`, assign `nums[j] = nums[i]` and increment `j`. |
| Two Pointers | **LC42 – Trapping Rain Water** | Hard | Maintain `leftMax` and `rightMax`. |