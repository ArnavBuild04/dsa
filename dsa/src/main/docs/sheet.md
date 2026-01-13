# 🚀 DSA Pattern Master Sheet
> **Goal:** LeetCode Guardian | **Strategy:** Pattern Recognition + Deliberate Practice

---

## 📋 Quick Navigation

| Category | Patterns |
|----------|----------|
| [Fundamentals](#-fundamentals) | Arrays, Strings, Math, Recursion |
| [Sorting](#-sorting-algorithms) | All major sorts + Custom comparators |
| [Two Pointers](#-two-pointers) | Array & String manipulation |
| [Sliding Window](#-sliding-window) | Fixed & Dynamic size |
| [Prefix Sum](#-prefix-sum) | Range queries, Subarray sums |
| [Binary Search](#-binary-search) | Search space reduction |
| [Hashing](#-hashing) | Frequency, Prefix sum combos |
| [Matrix](#-matrix-patterns) | Traversals, Spiral, Rotations |
| [Intervals](#-intervals--line-sweep) | Merge, Insert, Line sweep |
| [Stack & Queue](#-stack--queue) | Monotonic, Design patterns |
| [Linked List](#-linked-list) | Pointer manipulation |
| [Trees](#-trees) | Binary, BST, N-ary |
| [Heap](#-heap-priority-queue) | Top-K, Merge patterns |
| [Graphs](#-graphs) | BFS, DFS, Shortest paths, DSU |
| [Greedy](#-greedy-algorithms) | Local optimal choices |
| [Dynamic Programming](#-dynamic-programming) | All major DP patterns |
| [Backtracking](#-recursion--backtracking) | Generate all solutions |
| [Advanced DP](#-advanced-dp) | Bitmask, Digit, Trees |
| [String Algorithms](#-string-algorithms) | KMP, Z-algo, Rabin-Karp |
| [Bit Manipulation](#-bit-manipulation) | Bitwise operations & tricks |
| [Advanced DS](#-advanced-data-structures) | Tries, Segment Tree, Fenwick |

---

## 🔧 Fundamentals

### Arrays Basics
| Problem | Difficulty | Key Concept |
|---------|------------|-------------|
| Two Sum | Easy | Hash map lookup |
| Best Time to Buy and Sell Stock | Easy | Track min, compute max profit |
| Product of Array Except Self | Medium | Prefix + Suffix products |
| First Missing Positive | Hard | Index as hash key |

### Strings Basics
| Problem | Difficulty | Key Concept |
|---------|------------|-------------|
| Valid Anagram | Easy | Frequency counting |
| Longest Substring Without Repeating | Medium | Sliding window + set |
| Group Anagrams | Medium | Sorted string as key |

### Math Essentials
| Problem | Difficulty | Key Concept |
|---------|------------|-------------|
| Reverse Integer | Medium | Modulo operations |
| GCD/LCM of Two Numbers | Easy | Euclidean algorithm |
| Count Primes (Sieve) | Medium | Sieve of Eratosthenes |
| Trailing Zeroes in Factorial | Medium | Count factor 5 |
| Pow(x, n) | Medium | Fast exponentiation |

### Recursion Fundamentals
| Problem | Difficulty | Key Concept |
|---------|------------|-------------|
| Fibonacci Number | Easy | Base case + recurrence |
| Power of Three | Easy | Recursive division |
| Climbing Stairs | Easy | Recursion → DP transition |

---

## 📊 Sorting Algorithms

### Comparison-Based Sorts
| Algorithm | Time | Space | Stability | When to Use |
|-----------|------|-------|-----------|-------------|
| Merge Sort | O(n log n) | O(n) | ✅ | Linked lists, stability needed |
| Quick Sort | O(n log n) avg | O(log n) | ❌ | General purpose, in-place |
| Heap Sort | O(n log n) | O(1) | ❌ | Space constrained |

### Non-Comparison Sorts
| Algorithm | Time | When to Use |
|-----------|------|-------------|
| Counting Sort | O(n + k) | Small range integers |
| Radix Sort | O(d × n) | Fixed-length integers |
| Bucket Sort | O(n) avg | Uniformly distributed floats |

### Must-Solve Sorting Problems
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Sort Colors (Dutch Flag) | Medium | Three-way partition |
| Merge Intervals | Medium | Sort + merge |
| Count Inversions | Medium | Merge sort modification |
| Largest Number | Medium | Custom comparator |
| Find Kth Largest | Medium | Quick select |

---

## 👆 Two Pointers

### Pattern Types
```
1. Opposite Direction: Start from both ends → meet in middle
2. Same Direction: Fast-slow pointers, or two consecutive
3. Partition: Separate elements based on condition
```

### Core Problems
| Problem | Difficulty | Technique |
|---------|------------|-----------|
| Valid Palindrome | Easy | Opposite ends |
| Remove Duplicates from Sorted Array | Easy | Same direction overwrite |
| 3Sum | Medium | Fix one + two pointers |
| Container With Most Water | Medium | Greedy shrink |
| Trapping Rain Water | Hard | Two pointer / Stack |
| Next Permutation | Medium | Find pivot + swap + reverse |

---

## 🪟 Sliding Window

### Fixed Size Window
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Maximum Average Subarray I | Easy | Maintain sum, slide |
| Find All Anagrams in String | Medium | Frequency match in window |
| Sliding Window Maximum | Hard | Monotonic deque |

### Variable Size Window
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Longest Substring Without Repeating | Medium | Expand right, shrink left on duplicate |
| Minimum Window Substring | Hard | Expand to valid, shrink to optimal |
| Longest Repeating Character Replacement | Medium | Max freq + window size logic |
| Subarray Product Less Than K | Medium | Shrink when product exceeds |
| Subarrays with K Different Integers | Hard | Exactly K = AtMost(K) - AtMost(K-1) |

---

## ➕ Prefix Sum

### Core Concept
```
prefix[i] = sum(arr[0...i])
sum(arr[l...r]) = prefix[r] - prefix[l-1]
```

### 1D Prefix Sum
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Range Sum Query - Immutable | Easy | Basic prefix sum |
| Subarray Sum Equals K | Medium | prefix[j] - prefix[i] = k |
| Subarray Sums Divisible by K | Medium | Modulo + pigeonhole |
| Find Pivot Index | Easy | Left sum = Right sum |
| Product of Array Except Self | Medium | Prefix & suffix products |

### 2D Prefix Sum
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Range Sum Query 2D - Immutable | Medium | Inclusion-exclusion |
| Maximal Square | Medium | DP with prefix concept |
| Number of Submatrices That Sum to Target | Hard | 2D prefix + hashmap |

### Difference Array (Inverse of Prefix Sum)
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Range Addition | Medium | Mark boundaries only |
| Corporate Flight Bookings | Medium | Apply diff, then prefix |
| Car Pooling | Medium | Capacity at each point |

---

## 🔍 Binary Search

### Template
```python
def binary_search(arr, target):
    lo, hi = 0, len(arr) - 1
    while lo <= hi:
        mid = lo + (hi - lo) // 2
        if arr[mid] == target:
            return mid
        elif arr[mid] < target:
            lo = mid + 1
        else:
            hi = mid - 1
    return lo  # or -1 based on problem
```

### Pattern Categories
| Pattern | Problems |
|---------|----------|
| **Classic Search** | Search Insert Position, First & Last Position |
| **Rotated Array** | Search in Rotated Sorted Array, Find Minimum |
| **Answer Space** | Koko Eating Bananas, Capacity to Ship Packages |
| **Matrix** | Search 2D Matrix, Kth Smallest in Sorted Matrix |
| **MinMax** | Aggressive Cows, Magnetic Force Between Balls |

### Must-Solve
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Binary Search | Easy | Classic |
| Search in Rotated Sorted Array | Medium | Rotated |
| Find Peak Element | Medium | Mountain |
| Koko Eating Bananas | Medium | Answer on range |
| Median of Two Sorted Arrays | Hard | Binary search on answer |
| Split Array Largest Sum | Hard | Minimize maximum |

---

## #️⃣ Hashing

### Core Patterns
| Pattern | Example Problem |
|---------|-----------------|
| Frequency Count | Majority Element, Top K Frequent |
| Two Sum Pattern | Two Sum, 4Sum II |
| Prefix Sum + Hash | Subarray Sum Equals K, Subarrays Divisible by K |
| Grouping | Group Anagrams, Isomorphic Strings |

### Must-Solve
| Problem | Difficulty | Technique |
|---------|------------|-----------|
| Two Sum | Easy | Complement lookup |
| Subarray Sum Equals K | Medium | Prefix sum + hashmap |
| Longest Consecutive Sequence | Medium | Set + expansion |
| LRU Cache | Medium | HashMap + Doubly Linked List |
| First Missing Positive | Hard | Index as hash |

---

## 🔲 Matrix Patterns

### Traversal Patterns
| Pattern | Code Direction | Problem |
|---------|----------------|---------|
| Spiral | Right→Down→Left→Up | Spiral Matrix |
| Diagonal | (i+j) grouping | Diagonal Traverse |
| Anti-diagonal | (i-j) grouping | Print diagonals |
| Layer-by-layer | Outer to inner | Rotate Image |

### Must-Solve
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Spiral Matrix | Medium | Boundary shrinking |
| Rotate Image | Medium | Transpose + Reverse |
| Set Matrix Zeroes | Medium | Use first row/col as marker |
| Search a 2D Matrix | Medium | Binary search |
| Valid Sudoku | Medium | Set per row/col/box |
| Game of Life | Medium | Encode states |
| Maximal Rectangle | Hard | Histogram per row |

---

## 📏 Intervals & Line Sweep

### Interval Pattern Types
```
1. Merge Overlapping: Sort by start, extend end
2. Insert Interval: Find position, merge neighbors  
3. Count Overlaps: Line sweep with +1/-1
4. Min Platforms: Count max concurrent
```

### Must-Solve Intervals
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Merge Intervals | Medium | Sort + merge |
| Insert Interval | Medium | Find + merge |
| Non-overlapping Intervals | Medium | Greedy by end time |
| Meeting Rooms II | Medium | Min heap / line sweep |
| Minimum Number of Arrows | Medium | Sort by end |
| My Calendar I/II/III | Medium | Line sweep variants |

### Line Sweep Template
```python
events = []
for start, end in intervals:
    events.append((start, +1))  # interval begins
    events.append((end, -1))    # interval ends
events.sort()
active = max_active = 0
for _, delta in events:
    active += delta
    max_active = max(max_active, active)
```

---

## 📚 Stack & Queue

### Monotonic Stack Pattern
```
Use when: Need to find next/previous greater/smaller element
Key: Maintain increasing/decreasing order in stack
```

| Problem | Difficulty | Stack Type |
|---------|------------|------------|
| Next Greater Element I | Easy | Decreasing |
| Daily Temperatures | Medium | Decreasing |
| Largest Rectangle in Histogram | Hard | Increasing |
| Trapping Rain Water | Hard | Decreasing |
| Sum of Subarray Minimums | Medium | Increasing |

### Stack Essentials
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Valid Parentheses | Easy | Matching brackets |
| Min Stack | Medium | Auxiliary min tracking |
| Evaluate Reverse Polish | Medium | Operand stack |
| Basic Calculator II | Medium | Operator precedence |
| Longest Valid Parentheses | Hard | Stack + index tracking |
| Remove K Digits | Medium | Monotonic + greedy |
| Decode String | Medium | Nested stack |

### Queue Patterns
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Sliding Window Maximum | Hard | Monotonic deque |
| Design Circular Queue | Medium | Array with pointers |
| Jump Game VI | Medium | Deque DP |

---

## 🔗 Linked List

### Core Techniques
```
1. Two Pointers: Fast & slow (cycle, middle)
2. Dummy Head: Simplify edge cases
3. Reversal: Iterative or recursive
4. Merge: Two sorted lists
```

### Must-Solve
| Problem | Difficulty | Technique |
|---------|------------|-----------|
| Reverse Linked List | Easy | Pointer reversal |
| Linked List Cycle II | Medium | Floyd's algorithm |
| Merge Two Sorted Lists | Easy | Two pointer merge |
| Remove Nth Node From End | Medium | Two pointer gap |
| Copy List with Random Pointer | Medium | Hash map + clone |
| Merge K Sorted Lists | Hard | Heap + merge |
| Reverse Nodes in K-Group | Hard | Iterative reversal |
| LRU Cache | Medium | DLL + HashMap |

---

## 🌳 Trees

### Binary Tree Traversals
| Traversal | Order | Use Case |
|-----------|-------|----------|
| Preorder | Root → Left → Right | Serialize, copy tree |
| Inorder | Left → Root → Right | BST sorted order |
| Postorder | Left → Right → Root | Delete, calculate height |
| Level Order | BFS | Level-by-level processing |

### Must-Solve Binary Tree
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Maximum Depth | Easy | DFS height |
| Invert Binary Tree | Easy | Recursive swap |
| Diameter of Binary Tree | Easy | DFS + global max |
| Lowest Common Ancestor | Medium | Path intersection |
| Binary Tree Level Order | Medium | BFS |
| Serialize and Deserialize | Hard | Preorder + queue |
| Binary Tree Maximum Path Sum | Hard | DFS + global max |
| Construct from Preorder & Inorder | Medium | Recursive build |
| Flatten BT to Linked List | Medium | Preorder + rewire |

### Binary Search Tree
| Problem | Difficulty | Key Concept |
|---------|------------|-------------|
| Validate BST | Medium | Range validation |
| Kth Smallest Element | Medium | Inorder traversal |
| Convert Sorted Array to BST | Easy | Divide and conquer |
| Delete Node in BST | Medium | Three cases handling |
| Recover BST | Medium | Inorder + detect swap |

---

## ⛰️ Heap (Priority Queue)

### Pattern Types
| Pattern | Use Case |
|---------|----------|
| Top K Elements | Kth largest, K frequent |
| K-Way Merge | Merge K sorted lists |
| Two Heaps | Find median, sliding window median |
| Interval Problems | Meeting rooms, scheduling |

### Must-Solve
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Kth Largest Element | Medium | Min heap of size K |
| Top K Frequent Elements | Medium | Bucket sort / heap |
| Merge K Sorted Lists | Hard | Min heap merge |
| Find Median from Data Stream | Hard | Two heaps |
| Task Scheduler | Medium | Max heap + greedy |
| Sliding Window Median | Hard | Two heaps + lazy deletion |
| Meeting Rooms II | Medium | Min heap for end times |
| Reorganize String | Medium | Max heap + cooldown |

---

## 🕸️ Graphs

### BFS vs DFS Decision
| Use BFS | Use DFS |
|---------|---------|
| Shortest path (unweighted) | Detect cycles |
| Level-order exploration | Path finding |
| Minimum steps | Connected components |

### Graph Patterns & Problems
| Pattern | Problems |
|---------|----------|
| **BFS/DFS Basics** | Number of Islands, Clone Graph |
| **Cycle Detection** | Course Schedule, Graph Valid Tree |
| **Topological Sort** | Course Schedule II, Alien Dictionary |
| **Dijkstra** | Network Delay Time, Cheapest Flights |
| **Union-Find (DSU)** | Redundant Connection, Accounts Merge |
| **MST** | Min Cost to Connect All Points |
| **Bellman-Ford** | Negative edges, K stops |
| **Floyd-Warshall** | All pairs shortest path |

### Must-Solve
| Problem | Difficulty | Algorithm |
|---------|------------|-----------|
| Number of Islands | Medium | BFS/DFS flood fill |
| Clone Graph | Medium | BFS + hashmap |
| Course Schedule II | Medium | Topological sort |
| Word Ladder | Hard | BFS shortest path |
| Network Delay Time | Medium | Dijkstra |
| Cheapest Flights K Stops | Medium | Bellman-Ford / BFS with state |
| Accounts Merge | Medium | Union-Find |
| Critical Connections | Hard | Tarjan's algorithm |
| Pacific Atlantic Water Flow | Medium | Multi-source DFS |
| Alien Dictionary | Hard | Topological sort |

---

## 🤑 Greedy Algorithms

### When to Use Greedy
```
✅ Local optimal choice leads to global optimal
✅ Problem has optimal substructure
✅ No dependency on future choices
❌ Need to explore all possibilities → use DP/Backtracking
```

### Common Greedy Patterns
| Pattern | Strategy |
|---------|----------|
| Activity Selection | Sort by end time, pick non-overlapping |
| Fractional Knapsack | Sort by value/weight ratio |
| Huffman Coding | Always merge two smallest |
| Job Scheduling | Sort by deadline/profit |
| Interval Covering | Sort and sweep |

### Must-Solve
| Problem | Difficulty | Strategy |
|---------|------------|----------|
| Jump Game | Medium | Track max reachable |
| Jump Game II | Medium | BFS levels / greedy |
| Gas Station | Medium | Net gain tracking |
| Candy | Hard | Two-pass L→R, R→L |
| Task Scheduler | Medium | Most frequent first |
| Non-overlapping Intervals | Medium | Sort by end time |
| Minimum Platforms | Medium | Sort arrivals & departures |
| Partition Labels | Medium | Track last occurrence |
| Queue Reconstruction by Height | Medium | Sort + insert |
| Assign Cookies | Easy | Sort both, greedy match |
| Lemonade Change | Easy | Greedy change giving |
| Boats to Save People | Medium | Two pointers greedy |

---

## 🎯 Dynamic Programming

### DP Framework
```
1. Define state: dp[i] represents...
2. Base case: dp[0] = ...
3. Transition: dp[i] = f(dp[i-1], ...)
4. Answer: dp[n] or max(dp)
```

### DP Pattern Categories

#### Linear DP
| Problem | Difficulty | State Definition |
|---------|------------|------------------|
| Climbing Stairs | Easy | dp[i] = ways to reach step i |
| House Robber | Medium | dp[i] = max money at house i |
| Coin Change | Medium | dp[i] = min coins for amount i |
| Longest Increasing Subsequence | Medium | dp[i] = LIS ending at i |
| Word Break | Medium | dp[i] = can segment s[0:i] |
| Decode Ways | Medium | dp[i] = ways to decode s[0:i] |
| Perfect Squares | Medium | dp[i] = min squares summing to i |

#### Kadane's Algorithm (Maximum Subarray)
```python
max_sum = curr_sum = arr[0]
for num in arr[1:]:
    curr_sum = max(num, curr_sum + num)  # extend or restart
    max_sum = max(max_sum, curr_sum)
```

| Problem | Difficulty | Variant |
|---------|------------|---------|
| Maximum Subarray | Medium | Classic Kadane |
| Maximum Product Subarray | Medium | Track min & max |
| Maximum Sum Circular Subarray | Medium | Max(kadane, total - min_subarray) |
| Longest Turbulent Subarray | Medium | Two-state Kadane |

#### 2D Grid DP
| Problem | Difficulty | State Definition |
|---------|------------|------------------|
| Unique Paths | Medium | dp[i][j] = paths to (i,j) |
| Minimum Path Sum | Medium | dp[i][j] = min sum to (i,j) |
| Maximal Square | Medium | dp[i][j] = largest square ending at (i,j) |
| Dungeon Game | Hard | dp[i][j] = min HP needed |
| Cherry Pickup II | Hard | Two robots, meet in middle |

#### Knapsack Pattern
| Problem | Difficulty | Type |
|---------|------------|------|
| Partition Equal Subset Sum | Medium | 0/1 Knapsack |
| Coin Change II | Medium | Unbounded Knapsack |
| Target Sum | Medium | 0/1 with +/- |
| Ones and Zeroes | Medium | 2D Knapsack |
| Rod Cutting | Medium | Unbounded |

#### String DP
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Longest Common Subsequence | Medium | 2D LCS |
| Edit Distance | Medium | Levenshtein |
| Longest Palindromic Substring | Medium | Expand / DP |
| Longest Palindromic Subsequence | Medium | LCS variant |
| Regular Expression Matching | Hard | 2D with wildcards |
| Distinct Subsequences | Hard | Count patterns |
| Shortest Common Supersequence | Hard | LCS + reconstruction |

#### Interval DP (Matrix Chain)
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Burst Balloons | Hard | Range DP |
| Minimum Cost Tree From Leaf | Medium | MCM pattern |
| Palindrome Partitioning II | Hard | Min cuts |
| Stone Game | Medium | Game theory DP |
| Minimum Cost to Cut Stick | Hard | MCM variant |

#### State Machine DP
| Problem | Difficulty | States |
|---------|------------|--------|
| Best Time Buy Sell Stock II | Easy | Hold / Not hold |
| Best Time with Cooldown | Medium | Hold / Sold / Rest |
| Best Time with Fee | Medium | Hold / Cash |
| Best Time Buy Sell III | Hard | 4 states |
| Best Time Buy Sell IV | Hard | k transactions |

---

## 🧬 Recursion & Backtracking

### Backtracking Template
```python
def backtrack(path, choices):
    if is_solution(path):
        result.append(path.copy())
        return
    for choice in choices:
        if is_valid(choice):
            path.append(choice)
            backtrack(path, remaining_choices)
            path.pop()  # undo
```

### Must-Solve
| Problem | Difficulty | Pattern |
|---------|------------|---------|
| Subsets | Medium | Include/exclude |
| Subsets II | Medium | Skip duplicates |
| Permutations | Medium | Swap positions |
| Permutations II | Medium | Used array |
| Combination Sum | Medium | Unlimited picks |
| Combination Sum II | Medium | Each element once |
| N-Queens | Hard | Row-by-row placement |
| Sudoku Solver | Hard | Cell-by-cell fill |
| Word Search | Medium | Grid DFS |
| Palindrome Partitioning | Medium | Valid partition |
| Generate Parentheses | Medium | Open/close counting |
| Letter Combinations of Phone | Medium | Digit to letters |

### Cyclic Sort Pattern
```
When: Array of n numbers in range [1, n] or [0, n-1]
Key: Each number should be at index (num - 1) or (num)
```
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Missing Number | Easy | N numbers in [0, n] |
| Find All Duplicates | Medium | Mark as negative |
| First Missing Positive | Hard | In-place cyclic sort |
| Find the Duplicate Number | Medium | Floyd's cycle |

---

## 🧠 Advanced DP

### DP with Bitmask
```
When: Small set (n ≤ 20), need subset combinations
State: dp[mask] where mask represents selected elements
```

| Problem | Difficulty | State |
|---------|------------|-------|
| Partition to K Equal Sum Subsets | Medium | dp[mask] = can partition |
| Shortest Path Visiting All Nodes | Hard | dp[mask][node] |
| Parallel Courses II | Hard | Semester + courses mask |
| Minimum Cost to Connect Two Groups | Hard | dp[i][mask] |
| Can I Win | Medium | Game state as mask |

### Digit DP
```
When: Count numbers in range [L, R] with property P
State: dp[pos][tight][...property states]
```

| Problem | Difficulty | Property |
|---------|------------|----------|
| Numbers At Most N Given Digit Set | Hard | Use only given digits |
| Numbers With Repeated Digits | Hard | Has duplicate digit |
| Count Numbers with Unique Digits | Medium | All unique |
| Non-negative Integers without Consecutive Ones | Hard | No consecutive 1s in binary |

### DP on Trees
| Problem | Difficulty | State |
|---------|------------|-------|
| House Robber III | Medium | Rob this node or not |
| Binary Tree Cameras | Hard | Monitor states |
| Longest ZigZag Path | Medium | Direction state |
| Maximum Sum BST in Binary Tree | Hard | BST properties as state |
| Sum of Distances in Tree | Hard | Re-rooting technique |

### Game Theory DP
| Problem | Difficulty | Key Insight |
|---------|------------|-------------|
| Stone Game | Medium | First player always wins |
| Predict the Winner | Medium | Max your score - opponent's |
| Stone Game II | Medium | dp[i][M] = max stones |
| Can I Win | Medium | Memoize game states |
| Cat and Mouse | Hard | 3-state game |

---

## 🔤 String Algorithms

### KMP (Knuth-Morris-Pratt)
```
Use: Find pattern in text in O(n + m)
Key: Build failure function (LPS array)
```
| Problem | Difficulty | Application |
|---------|------------|-------------|
| Find the Index of First Occurrence | Easy | Basic KMP |
| Repeated Substring Pattern | Easy | s in (s+s)[1:-1] |
| Shortest Palindrome | Hard | KMP on s + reverse(s) |
| Longest Happy Prefix | Hard | LPS of pattern |

### Z-Algorithm
```
Use: All positions where pattern occurs
Key: Z[i] = length of longest substring starting at i that matches prefix
```

### Rabin-Karp (Rolling Hash)
```
Use: Multiple pattern search, plagiarism detection
Key: Hash(s[i:i+m]) computed from Hash(s[i-1:i-1+m]) in O(1)
```
| Problem | Difficulty | Application |
|---------|------------|-------------|
| Longest Duplicate Substring | Hard | Binary search + hash |
| Repeated DNA Sequences | Medium | Rolling hash |
| Find All Anagrams | Medium | Alternative to sliding window |

### Must-Know String Problems
| Problem | Difficulty | Technique |
|---------|------------|-----------|
| Longest Palindromic Substring | Medium | Expand around center / Manacher |
| Minimum Window Substring | Hard | Sliding window |
| Group Anagrams | Medium | Sorted key |
| Zigzag Conversion | Medium | Row-wise simulation |
| String to Integer (atoi) | Medium | State machine |

---

## 🔢 Bit Manipulation

### Essential Operations
| Operation | Code | Use |
|-----------|------|-----|
| Check bit | `n & (1 << i)` | Is ith bit set? |
| Set bit | `n \| (1 << i)` | Set ith bit |
| Clear bit | `n & ~(1 << i)` | Clear ith bit |
| Toggle bit | `n ^ (1 << i)` | Flip ith bit |
| Count bits | `n & (n-1)` remove last | Brian Kernighan |
| Lowest set bit | `n & (-n)` | Isolate rightmost 1 |
| Is power of 2 | `n & (n-1) == 0` | Only one bit set |

### Must-Solve
| Problem | Difficulty | Technique |
|---------|------------|-----------|
| Single Number | Easy | XOR all |
| Single Number II | Medium | Bit counting |
| Single Number III | Medium | Divide by differing bit |
| Number of 1 Bits | Easy | Brian Kernighan |
| Counting Bits | Easy | dp[i] = dp[i >> 1] + (i & 1) |
| Subsets | Medium | Bitmask iteration |
| Reverse Bits | Easy | Bit by bit |
| Missing Number | Easy | XOR with indices |
| Sum of Two Integers | Medium | Bit manipulation add |
| Maximum XOR of Two Numbers | Hard | Bit trie |

### XOR Properties
```
a ^ a = 0       (self-cancellation)
a ^ 0 = a       (identity)
a ^ b = b ^ a   (commutative)
(a^b)^c = a^(b^c)  (associative)
```

---

## 🏗️ Advanced Data Structures

### Tries (Prefix Trees)
| Problem | Difficulty | Use Case |
|---------|------------|----------|
| Implement Trie | Medium | Foundation |
| Word Search II | Hard | Multiple word search |
| Design Autocomplete System | Hard | Prefix + frequency |
| Maximum XOR of Two Numbers | Hard | Bit trie |
| Palindrome Pairs | Hard | Trie + reverse check |

### Segment Tree
```
Use: Range queries with point/range updates in O(log n)
Operations: Range sum, min, max, GCD, etc.
```
| Problem | Difficulty | Query Type |
|---------|------------|------------|
| Range Sum Query - Mutable | Medium | Point update, range sum |
| Count of Smaller Numbers After | Hard | Build while traversing |
| Range Minimum Query | Medium | Static min queries |
| Falling Squares | Hard | Range max update |

### Fenwick Tree (Binary Indexed Tree)
```
Use: Prefix sums with point updates in O(log n)
Simpler than segment tree but less flexible
```
| Problem | Difficulty | Application |
|---------|------------|-------------|
| Range Sum Query - Mutable | Medium | Alternative to segment tree |
| Count of Smaller Numbers After | Hard | Coordinate compression + BIT |
| Reverse Pairs | Hard | BIT for counting |

### Union-Find (Disjoint Set Union)
```python
def find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])  # path compression
    return parent[x]

def union(x, y):
    px, py = find(x), find(y)
    if px != py:
        if rank[px] < rank[py]:
            px, py = py, px
        parent[py] = px
        if rank[px] == rank[py]:
            rank[px] += 1
```

---

## 📈 Study Plan: 12-Week Guardian Path

### Phase 1: Foundation (Weeks 1-3)
- [ ] Arrays & Strings (Two Pointers, Sliding Window)
- [ ] Prefix Sum patterns
- [ ] Binary Search (All patterns)
- [ ] Hashing fundamentals

### Phase 2: Data Structures (Weeks 4-6)
- [ ] Stack & Queue (especially Monotonic)
- [ ] Linked List patterns
- [ ] Trees (Binary Tree, BST)
- [ ] Heaps
- [ ] Matrix patterns

### Phase 3: Graphs (Weeks 7-8)
- [ ] BFS/DFS mastery
- [ ] Shortest path algorithms (Dijkstra, Bellman-Ford)
- [ ] Union-Find
- [ ] Topological Sort

### Phase 4: Dynamic Programming (Weeks 9-11)
- [ ] Linear & Grid DP
- [ ] Knapsack variants
- [ ] String DP (LCS, Edit Distance)
- [ ] Interval DP
- [ ] State Machine DP

### Phase 5: Advanced & Contest Prep (Week 12)
- [ ] Greedy problems
- [ ] Tries & Bit manipulation
- [ ] Segment Trees / Fenwick
- [ ] Bitmask DP
- [ ] Weekly contest practice

---

## 🎖️ Key Tips for Guardian Level

1. **Pattern Recognition > Problem Count**: Master patterns, not just problems
2. **Time Yourself**: Solve mediums in 20-25 min, hards in 40-45 min
3. **Review Mistakes**: Maintain an error log
4. **Weekly Contests**: Participate consistently for rating
5. **Template Code**: Have ready templates for common patterns
6. **Edge Cases**: Always check empty input, single element, duplicates
7. **Complexity Analysis**: Always analyze time AND space
8. **Multiple Solutions**: Know 2-3 approaches for popular problems

---

## 📝 Quick Reference: Problem → Pattern

| If you see... | Think... |
|---------------|----------|
| "Subarray sum", "Range query" | Prefix Sum |
| "K elements", "Top K", "Kth" | Heap / Quick Select |
| "Sorted array", "Search", "Minimize max" | Binary Search |
| "Substring", "Contiguous" | Sliding Window |
| "Previous/Next greater" | Monotonic Stack |
| "Shortest path", "Minimum steps" | BFS |
| "All paths", "Detect cycle" | DFS |
| "Overlapping subproblems" | DP |
| "All combinations/permutations" | Backtracking |
| "Intervals", "Overlapping" | Sort by end + Greedy |
| "Connected components" | Union-Find / DFS |
| "Prefix matching", "Autocomplete" | Trie |
| "XOR", "Bit count" | Bit Manipulation |
| "Maximum/Minimum of expression" | Greedy or DP |

---

> 💡 **Remember**: Consistency beats intensity. 2-3 quality problems daily > 10 rushed ones weekly.

*Last Updated: January 2026*

---

## 📊 Complete Problem Index with LeetCode Links

> **150+ curated problems** organized by topic with direct links. Bookmark this for quick access!

### Arrays & Hashing
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 1 | Two Sum | Easy | Hash Map | [LC #1](https://leetcode.com/problems/two-sum/) |
| 2 | Contains Duplicate | Easy | Hash Set | [LC #217](https://leetcode.com/problems/contains-duplicate/) |
| 3 | Valid Anagram | Easy | Frequency Count | [LC #242](https://leetcode.com/problems/valid-anagram/) |
| 4 | Group Anagrams | Medium | Hash + Sort | [LC #49](https://leetcode.com/problems/group-anagrams/) |
| 5 | Top K Frequent Elements | Medium | Heap/Bucket | [LC #347](https://leetcode.com/problems/top-k-frequent-elements/) |
| 6 | Product of Array Except Self | Medium | Prefix/Suffix | [LC #238](https://leetcode.com/problems/product-of-array-except-self/) |
| 7 | Longest Consecutive Sequence | Medium | Hash Set | [LC #128](https://leetcode.com/problems/longest-consecutive-sequence/) |
| 8 | First Missing Positive | Hard | Cyclic Sort | [LC #41](https://leetcode.com/problems/first-missing-positive/) |
| 9 | Majority Element | Easy | Boyer-Moore | [LC #169](https://leetcode.com/problems/majority-element/) |
| 10 | Encode and Decode Strings | Medium | Length Prefix | [LC #271](https://leetcode.com/problems/encode-and-decode-strings/) |

### Two Pointers
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 11 | Valid Palindrome | Easy | Two Ends | [LC #125](https://leetcode.com/problems/valid-palindrome/) |
| 12 | Two Sum II - Sorted | Medium | Two Ends | [LC #167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) |
| 13 | 3Sum | Medium | Fix + Two Ptr | [LC #15](https://leetcode.com/problems/3sum/) |
| 14 | Container With Most Water | Medium | Greedy Shrink | [LC #11](https://leetcode.com/problems/container-with-most-water/) |
| 15 | Trapping Rain Water | Hard | Two Pointers | [LC #42](https://leetcode.com/problems/trapping-rain-water/) |
| 16 | Remove Duplicates from Sorted Array | Easy | Overwrite | [LC #26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) |
| 17 | Move Zeroes | Easy | Partition | [LC #283](https://leetcode.com/problems/move-zeroes/) |
| 18 | Sort Colors | Medium | Dutch Flag | [LC #75](https://leetcode.com/problems/sort-colors/) |
| 19 | Next Permutation | Medium | Find Pivot | [LC #31](https://leetcode.com/problems/next-permutation/) |
| 20 | 4Sum | Medium | Fix Two + 2Ptr | [LC #18](https://leetcode.com/problems/4sum/) |

### Sliding Window
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 21 | Best Time to Buy and Sell Stock | Easy | Track Min | [LC #121](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) |
| 22 | Longest Substring Without Repeating | Medium | Variable Window | [LC #3](https://leetcode.com/problems/longest-substring-without-repeating-characters/) |
| 23 | Longest Repeating Character Replacement | Medium | Variable Window | [LC #424](https://leetcode.com/problems/longest-repeating-character-replacement/) |
| 24 | Minimum Window Substring | Hard | Variable Window | [LC #76](https://leetcode.com/problems/minimum-window-substring/) |
| 25 | Sliding Window Maximum | Hard | Monotonic Deque | [LC #239](https://leetcode.com/problems/sliding-window-maximum/) |
| 26 | Find All Anagrams in String | Medium | Fixed Window | [LC #438](https://leetcode.com/problems/find-all-anagrams-in-a-string/) |
| 27 | Permutation in String | Medium | Fixed Window | [LC #567](https://leetcode.com/problems/permutation-in-string/) |
| 28 | Maximum Average Subarray I | Easy | Fixed Window | [LC #643](https://leetcode.com/problems/maximum-average-subarray-i/) |
| 29 | Subarrays with K Different Integers | Hard | AtMost Pattern | [LC #992](https://leetcode.com/problems/subarrays-with-k-different-integers/) |
| 30 | Subarray Product Less Than K | Medium | Variable Window | [LC #713](https://leetcode.com/problems/subarray-product-less-than-k/) |

### Prefix Sum
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 31 | Range Sum Query - Immutable | Easy | Basic Prefix | [LC #303](https://leetcode.com/problems/range-sum-query-immutable/) |
| 32 | Subarray Sum Equals K | Medium | Prefix + Hash | [LC #560](https://leetcode.com/problems/subarray-sum-equals-k/) |
| 33 | Subarray Sums Divisible by K | Medium | Modulo | [LC #974](https://leetcode.com/problems/subarray-sums-divisible-by-k/) |
| 34 | Range Sum Query 2D - Immutable | Medium | 2D Prefix | [LC #304](https://leetcode.com/problems/range-sum-query-2d-immutable/) |
| 35 | Find Pivot Index | Easy | Left = Right | [LC #724](https://leetcode.com/problems/find-pivot-index/) |
| 36 | Continuous Subarray Sum | Medium | Prefix + Hash | [LC #523](https://leetcode.com/problems/continuous-subarray-sum/) |
| 37 | Corporate Flight Bookings | Medium | Difference Array | [LC #1109](https://leetcode.com/problems/corporate-flight-bookings/) |
| 38 | Car Pooling | Medium | Difference Array | [LC #1094](https://leetcode.com/problems/car-pooling/) |

### Binary Search
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 39 | Binary Search | Easy | Classic | [LC #704](https://leetcode.com/problems/binary-search/) |
| 40 | Search Insert Position | Easy | Lower Bound | [LC #35](https://leetcode.com/problems/search-insert-position/) |
| 41 | Search a 2D Matrix | Medium | Matrix Search | [LC #74](https://leetcode.com/problems/search-a-2d-matrix/) |
| 42 | Koko Eating Bananas | Medium | Answer Space | [LC #875](https://leetcode.com/problems/koko-eating-bananas/) |
| 43 | Search in Rotated Sorted Array | Medium | Rotated | [LC #33](https://leetcode.com/problems/search-in-rotated-sorted-array/) |
| 44 | Find Minimum in Rotated Sorted Array | Medium | Rotated | [LC #153](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) |
| 45 | Find Peak Element | Medium | Mountain | [LC #162](https://leetcode.com/problems/find-peak-element/) |
| 46 | Capacity to Ship Packages | Medium | Answer Space | [LC #1011](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) |
| 47 | Median of Two Sorted Arrays | Hard | Binary Search | [LC #4](https://leetcode.com/problems/median-of-two-sorted-arrays/) |
| 48 | Split Array Largest Sum | Hard | Minimize Max | [LC #410](https://leetcode.com/problems/split-array-largest-sum/) |
| 49 | First Bad Version | Easy | Classic | [LC #278](https://leetcode.com/problems/first-bad-version/) |
| 50 | Aggressive Cows | Hard | MinMax | [GFG](https://www.geeksforgeeks.org/aggressive-cows/) |

### Stack
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 51 | Valid Parentheses | Easy | Matching | [LC #20](https://leetcode.com/problems/valid-parentheses/) |
| 52 | Min Stack | Medium | Aux Stack | [LC #155](https://leetcode.com/problems/min-stack/) |
| 53 | Evaluate Reverse Polish Notation | Medium | Operand Stack | [LC #150](https://leetcode.com/problems/evaluate-reverse-polish-notation/) |
| 54 | Daily Temperatures | Medium | Monotonic Dec | [LC #739](https://leetcode.com/problems/daily-temperatures/) |
| 55 | Next Greater Element I | Easy | Monotonic Dec | [LC #496](https://leetcode.com/problems/next-greater-element-i/) |
| 56 | Largest Rectangle in Histogram | Hard | Monotonic Inc | [LC #84](https://leetcode.com/problems/largest-rectangle-in-histogram/) |
| 57 | Car Fleet | Medium | Sort + Stack | [LC #853](https://leetcode.com/problems/car-fleet/) |
| 58 | Basic Calculator II | Medium | Operator Prec | [LC #227](https://leetcode.com/problems/basic-calculator-ii/) |
| 59 | Remove K Digits | Medium | Mono + Greedy | [LC #402](https://leetcode.com/problems/remove-k-digits/) |
| 60 | Longest Valid Parentheses | Hard | Stack + Index | [LC #32](https://leetcode.com/problems/longest-valid-parentheses/) |
| 61 | Sum of Subarray Minimums | Medium | Monotonic Inc | [LC #907](https://leetcode.com/problems/sum-of-subarray-minimums/) |
| 62 | Decode String | Medium | Nested Stack | [LC #394](https://leetcode.com/problems/decode-string/) |

### Linked List
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 63 | Reverse Linked List | Easy | Pointer Swap | [LC #206](https://leetcode.com/problems/reverse-linked-list/) |
| 64 | Merge Two Sorted Lists | Easy | Two Pointer | [LC #21](https://leetcode.com/problems/merge-two-sorted-lists/) |
| 65 | Linked List Cycle | Easy | Fast-Slow | [LC #141](https://leetcode.com/problems/linked-list-cycle/) |
| 66 | Linked List Cycle II | Medium | Floyd's | [LC #142](https://leetcode.com/problems/linked-list-cycle-ii/) |
| 67 | Remove Nth Node From End | Medium | Two Ptr Gap | [LC #19](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) |
| 68 | Copy List with Random Pointer | Medium | Hash Clone | [LC #138](https://leetcode.com/problems/copy-list-with-random-pointer/) |
| 69 | Add Two Numbers | Medium | Carry Math | [LC #2](https://leetcode.com/problems/add-two-numbers/) |
| 70 | Merge K Sorted Lists | Hard | Heap Merge | [LC #23](https://leetcode.com/problems/merge-k-sorted-lists/) |
| 71 | Reverse Nodes in K-Group | Hard | K Reversal | [LC #25](https://leetcode.com/problems/reverse-nodes-in-k-group/) |
| 72 | LRU Cache | Medium | DLL + Hash | [LC #146](https://leetcode.com/problems/lru-cache/) |
| 73 | Middle of Linked List | Easy | Fast-Slow | [LC #876](https://leetcode.com/problems/middle-of-the-linked-list/) |
| 74 | Reorder List | Medium | Find Mid + Rev | [LC #143](https://leetcode.com/problems/reorder-list/) |

### Trees
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 75 | Invert Binary Tree | Easy | DFS Swap | [LC #226](https://leetcode.com/problems/invert-binary-tree/) |
| 76 | Maximum Depth of Binary Tree | Easy | DFS Height | [LC #104](https://leetcode.com/problems/maximum-depth-of-binary-tree/) |
| 77 | Diameter of Binary Tree | Easy | DFS Global | [LC #543](https://leetcode.com/problems/diameter-of-binary-tree/) |
| 78 | Balanced Binary Tree | Easy | DFS Height | [LC #110](https://leetcode.com/problems/balanced-binary-tree/) |
| 79 | Same Tree | Easy | DFS Compare | [LC #100](https://leetcode.com/problems/same-tree/) |
| 80 | Subtree of Another Tree | Easy | DFS + Same | [LC #572](https://leetcode.com/problems/subtree-of-another-tree/) |
| 81 | Binary Tree Level Order | Medium | BFS | [LC #102](https://leetcode.com/problems/binary-tree-level-order-traversal/) |
| 82 | Lowest Common Ancestor | Medium | Path Intersect | [LC #236](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) |
| 83 | Binary Tree Right Side View | Medium | BFS Level | [LC #199](https://leetcode.com/problems/binary-tree-right-side-view/) |
| 84 | Serialize and Deserialize BT | Hard | Preorder | [LC #297](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) |
| 85 | Binary Tree Maximum Path Sum | Hard | DFS Global | [LC #124](https://leetcode.com/problems/binary-tree-maximum-path-sum/) |
| 86 | Construct from Pre/Inorder | Medium | Recursive Build | [LC #105](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) |
| 87 | Validate BST | Medium | Range Check | [LC #98](https://leetcode.com/problems/validate-binary-search-tree/) |
| 88 | Kth Smallest in BST | Medium | Inorder | [LC #230](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) |

### Heap / Priority Queue
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 89 | Kth Largest Element in Array | Medium | Quick Select | [LC #215](https://leetcode.com/problems/kth-largest-element-in-an-array/) |
| 90 | Last Stone Weight | Easy | Max Heap | [LC #1046](https://leetcode.com/problems/last-stone-weight/) |
| 91 | K Closest Points to Origin | Medium | Min Heap K | [LC #973](https://leetcode.com/problems/k-closest-points-to-origin/) |
| 92 | Task Scheduler | Medium | Greedy Heap | [LC #621](https://leetcode.com/problems/task-scheduler/) |
| 93 | Find Median from Data Stream | Hard | Two Heaps | [LC #295](https://leetcode.com/problems/find-median-from-data-stream/) |
| 94 | Merge K Sorted Lists | Hard | Min Heap | [LC #23](https://leetcode.com/problems/merge-k-sorted-lists/) |
| 95 | Sliding Window Median | Hard | Two Heaps | [LC #480](https://leetcode.com/problems/sliding-window-median/) |
| 96 | Reorganize String | Medium | Max Heap | [LC #767](https://leetcode.com/problems/reorganize-string/) |
| 97 | Meeting Rooms II | Medium | Min Heap | [LC #253](https://leetcode.com/problems/meeting-rooms-ii/) |

### Graphs
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 98 | Number of Islands | Medium | BFS/DFS | [LC #200](https://leetcode.com/problems/number-of-islands/) |
| 99 | Clone Graph | Medium | BFS + Hash | [LC #133](https://leetcode.com/problems/clone-graph/) |
| 100 | Max Area of Island | Medium | DFS | [LC #695](https://leetcode.com/problems/max-area-of-island/) |
| 101 | Pacific Atlantic Water Flow | Medium | Multi-DFS | [LC #417](https://leetcode.com/problems/pacific-atlantic-water-flow/) |
| 102 | Rotting Oranges | Medium | Multi-BFS | [LC #994](https://leetcode.com/problems/rotting-oranges/) |
| 103 | Course Schedule | Medium | Cycle Detect | [LC #207](https://leetcode.com/problems/course-schedule/) |
| 104 | Course Schedule II | Medium | Topo Sort | [LC #210](https://leetcode.com/problems/course-schedule-ii/) |
| 105 | Graph Valid Tree | Medium | Cycle + DSU | [LC #261](https://leetcode.com/problems/graph-valid-tree/) |
| 106 | Number of Connected Components | Medium | DSU | [LC #323](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) |
| 107 | Redundant Connection | Medium | Union Find | [LC #684](https://leetcode.com/problems/redundant-connection/) |
| 108 | Word Ladder | Hard | BFS | [LC #127](https://leetcode.com/problems/word-ladder/) |
| 109 | Network Delay Time | Medium | Dijkstra | [LC #743](https://leetcode.com/problems/network-delay-time/) |
| 110 | Cheapest Flights K Stops | Medium | Bellman-Ford | [LC #787](https://leetcode.com/problems/cheapest-flights-within-k-stops/) |
| 111 | Accounts Merge | Medium | Union Find | [LC #721](https://leetcode.com/problems/accounts-merge/) |
| 112 | Alien Dictionary | Hard | Topo Sort | [LC #269](https://leetcode.com/problems/alien-dictionary/) |
| 113 | Min Cost to Connect All Points | Medium | MST Prim | [LC #1584](https://leetcode.com/problems/min-cost-to-connect-all-points/) |
| 114 | Critical Connections | Hard | Tarjan | [LC #1192](https://leetcode.com/problems/critical-connections-in-a-network/) |

### Intervals
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 115 | Merge Intervals | Medium | Sort + Merge | [LC #56](https://leetcode.com/problems/merge-intervals/) |
| 116 | Insert Interval | Medium | Find + Merge | [LC #57](https://leetcode.com/problems/insert-interval/) |
| 117 | Non-overlapping Intervals | Medium | Greedy End | [LC #435](https://leetcode.com/problems/non-overlapping-intervals/) |
| 118 | Meeting Rooms | Easy | Sort Check | [LC #252](https://leetcode.com/problems/meeting-rooms/) |
| 119 | Minimum Number of Arrows | Medium | Sort End | [LC #452](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) |

### Greedy
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 120 | Jump Game | Medium | Max Reach | [LC #55](https://leetcode.com/problems/jump-game/) |
| 121 | Jump Game II | Medium | BFS Greedy | [LC #45](https://leetcode.com/problems/jump-game-ii/) |
| 122 | Gas Station | Medium | Net Gain | [LC #134](https://leetcode.com/problems/gas-station/) |
| 123 | Candy | Hard | Two Pass | [LC #135](https://leetcode.com/problems/candy/) |
| 124 | Partition Labels | Medium | Last Occur | [LC #763](https://leetcode.com/problems/partition-labels/) |
| 125 | Valid Parenthesis String | Medium | Two Count | [LC #678](https://leetcode.com/problems/valid-parenthesis-string/) |
| 126 | Hand of Straights | Medium | Hash + Greedy | [LC #846](https://leetcode.com/problems/hand-of-straights/) |

### Dynamic Programming
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 127 | Climbing Stairs | Easy | Linear | [LC #70](https://leetcode.com/problems/climbing-stairs/) |
| 128 | Min Cost Climbing Stairs | Easy | Linear | [LC #746](https://leetcode.com/problems/min-cost-climbing-stairs/) |
| 129 | House Robber | Medium | Linear | [LC #198](https://leetcode.com/problems/house-robber/) |
| 130 | House Robber II | Medium | Circular | [LC #213](https://leetcode.com/problems/house-robber-ii/) |
| 131 | Coin Change | Medium | Unbounded | [LC #322](https://leetcode.com/problems/coin-change/) |
| 132 | Coin Change II | Medium | Unbounded | [LC #518](https://leetcode.com/problems/coin-change-ii/) |
| 133 | Maximum Subarray | Medium | Kadane | [LC #53](https://leetcode.com/problems/maximum-subarray/) |
| 134 | Maximum Product Subarray | Medium | Kadane Var | [LC #152](https://leetcode.com/problems/maximum-product-subarray/) |
| 135 | Longest Increasing Subsequence | Medium | LIS | [LC #300](https://leetcode.com/problems/longest-increasing-subsequence/) |
| 136 | Word Break | Medium | String DP | [LC #139](https://leetcode.com/problems/word-break/) |
| 137 | Partition Equal Subset Sum | Medium | 0/1 Knapsack | [LC #416](https://leetcode.com/problems/partition-equal-subset-sum/) |
| 138 | Target Sum | Medium | 0/1 +/- | [LC #494](https://leetcode.com/problems/target-sum/) |
| 139 | Unique Paths | Medium | Grid | [LC #62](https://leetcode.com/problems/unique-paths/) |
| 140 | Unique Paths II | Medium | Grid Obstacle | [LC #63](https://leetcode.com/problems/unique-paths-ii/) |
| 141 | Longest Common Subsequence | Medium | 2D LCS | [LC #1143](https://leetcode.com/problems/longest-common-subsequence/) |
| 142 | Edit Distance | Medium | 2D String | [LC #72](https://leetcode.com/problems/edit-distance/) |
| 143 | Longest Palindromic Substring | Medium | Expand/DP | [LC #5](https://leetcode.com/problems/longest-palindromic-substring/) |
| 144 | Decode Ways | Medium | Linear | [LC #91](https://leetcode.com/problems/decode-ways/) |
| 145 | Best Time Buy Sell w/ Cooldown | Medium | State Machine | [LC #309](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) |
| 146 | Burst Balloons | Hard | Interval DP | [LC #312](https://leetcode.com/problems/burst-balloons/) |
| 147 | Regular Expression Matching | Hard | 2D Wildcard | [LC #10](https://leetcode.com/problems/regular-expression-matching/) |
| 148 | Distinct Subsequences | Hard | Count DP | [LC #115](https://leetcode.com/problems/distinct-subsequences/) |
| 149 | Maximal Square | Medium | Grid DP | [LC #221](https://leetcode.com/problems/maximal-square/) |

### Backtracking
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 150 | Subsets | Medium | Include/Exclude | [LC #78](https://leetcode.com/problems/subsets/) |
| 151 | Subsets II | Medium | Skip Dups | [LC #90](https://leetcode.com/problems/subsets-ii/) |
| 152 | Permutations | Medium | Swap | [LC #46](https://leetcode.com/problems/permutations/) |
| 153 | Permutations II | Medium | Used Array | [LC #47](https://leetcode.com/problems/permutations-ii/) |
| 154 | Combination Sum | Medium | Unlimited | [LC #39](https://leetcode.com/problems/combination-sum/) |
| 155 | Combination Sum II | Medium | Once Each | [LC #40](https://leetcode.com/problems/combination-sum-ii/) |
| 156 | Word Search | Medium | Grid DFS | [LC #79](https://leetcode.com/problems/word-search/) |
| 157 | Palindrome Partitioning | Medium | Valid Split | [LC #131](https://leetcode.com/problems/palindrome-partitioning/) |
| 158 | Letter Combinations of Phone | Medium | Digit Map | [LC #17](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) |
| 159 | N-Queens | Hard | Row by Row | [LC #51](https://leetcode.com/problems/n-queens/) |
| 160 | Sudoku Solver | Hard | Cell by Cell | [LC #37](https://leetcode.com/problems/sudoku-solver/) |
| 161 | Generate Parentheses | Medium | Open/Close | [LC #22](https://leetcode.com/problems/generate-parentheses/) |

### Bit Manipulation
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 162 | Single Number | Easy | XOR | [LC #136](https://leetcode.com/problems/single-number/) |
| 163 | Number of 1 Bits | Easy | Brian Kern | [LC #191](https://leetcode.com/problems/number-of-1-bits/) |
| 164 | Counting Bits | Easy | DP Bits | [LC #338](https://leetcode.com/problems/counting-bits/) |
| 165 | Reverse Bits | Easy | Bit by Bit | [LC #190](https://leetcode.com/problems/reverse-bits/) |
| 166 | Missing Number | Easy | XOR | [LC #268](https://leetcode.com/problems/missing-number/) |
| 167 | Sum of Two Integers | Medium | Bit Add | [LC #371](https://leetcode.com/problems/sum-of-two-integers/) |
| 168 | Single Number III | Medium | XOR Split | [LC #260](https://leetcode.com/problems/single-number-iii/) |

### Tries
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 169 | Implement Trie | Medium | Basic Trie | [LC #208](https://leetcode.com/problems/implement-trie-prefix-tree/) |
| 170 | Design Add Search Words | Medium | DFS Trie | [LC #211](https://leetcode.com/problems/design-add-and-search-words-data-structure/) |
| 171 | Word Search II | Hard | Trie + Grid | [LC #212](https://leetcode.com/problems/word-search-ii/) |
| 172 | Maximum XOR of Two Numbers | Hard | Bit Trie | [LC #421](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) |

### Matrix
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 173 | Spiral Matrix | Medium | Boundary | [LC #54](https://leetcode.com/problems/spiral-matrix/) |
| 174 | Rotate Image | Medium | Transpose+Rev | [LC #48](https://leetcode.com/problems/rotate-image/) |
| 175 | Set Matrix Zeroes | Medium | Marker Row/Col | [LC #73](https://leetcode.com/problems/set-matrix-zeroes/) |
| 176 | Valid Sudoku | Medium | Hash per Unit | [LC #36](https://leetcode.com/problems/valid-sudoku/) |
| 177 | Word Search | Medium | DFS Grid | [LC #79](https://leetcode.com/problems/word-search/) |

### Advanced DP
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 178 | House Robber III | Medium | DP on Trees | [LC #337](https://leetcode.com/problems/house-robber-iii/) |
| 179 | Partition to K Equal Sum | Medium | Bitmask DP | [LC #698](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) |
| 180 | Shortest Path Visit All | Hard | Bitmask BFS | [LC #847](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) |
| 181 | Numbers with Repeated Digits | Hard | Digit DP | [LC #1012](https://leetcode.com/problems/numbers-with-repeated-digits/) |
| 182 | Stone Game | Medium | Game Theory | [LC #877](https://leetcode.com/problems/stone-game/) |
| 183 | Predict the Winner | Medium | Game Theory | [LC #486](https://leetcode.com/problems/predict-the-winner/) |
| 184 | Can I Win | Medium | Bitmask Game | [LC #464](https://leetcode.com/problems/can-i-win/) |

### Segment Tree / Fenwick
| # | Problem | Difficulty | Pattern | Link |
|---|---------|------------|---------|------|
| 185 | Range Sum Query - Mutable | Medium | Seg Tree/BIT | [LC #307](https://leetcode.com/problems/range-sum-query-mutable/) |
| 186 | Count of Smaller After Self | Hard | BIT | [LC #315](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) |
| 187 | Reverse Pairs | Hard | Merge/BIT | [LC #493](https://leetcode.com/problems/reverse-pairs/) |

---

## 📊 Statistics Summary

| Difficulty | Count |
|------------|-------|
| Easy | ~25 |
| Medium | ~120 |
| Hard | ~45 |
| **Total** | **~190 problems** |

**Pattern Coverage:**
- ✅ 21 major DSA patterns
- ✅ 30+ sub-patterns
- ✅ Templates for all core algorithms
- ✅ LeetCode links for quick access

---

> 🏆 **Master these 190 problems and you'll have seen every major pattern needed for SDE interviews and LeetCode contests!**

*Happy Coding! 🚀*

