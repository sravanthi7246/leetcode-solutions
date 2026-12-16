class Solution {
    public boolean isAnagram(String s, String t) {
         if(s.length() != t.length())
            return false;
        int[] count = new int[26];
        for(int i=0; i<s.length(); i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;

        }
        for(int c:count){
           if(c!=0)
           return false;
        }
        return true;
    }
}

<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0001-two-sum) |
| [0011-container-with-most-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0011-container-with-most-water) |
| [0014-longest-common-prefix](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0015-3sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0033-search-in-rotated-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0042-trapping-rain-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0042-trapping-rain-water) |
| [0074-search-a-2d-matrix](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0074-search-a-2d-matrix) |
| [0075-sort-colors](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0088-merge-sorted-array) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0150-evaluate-reverse-polish-notation](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0150-evaluate-reverse-polish-notation) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0217-contains-duplicate](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0217-contains-duplicate) |
| [0238-product-of-array-except-self](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0238-product-of-array-except-self) |
| [0739-daily-temperatures](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0739-daily-temperatures) |
| [0792-binary-search](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0792-binary-search) |
| [0907-koko-eating-bananas](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0907-koko-eating-bananas) |
## Two Pointers
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0015-3sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0042-trapping-rain-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0042-trapping-rain-water) |
| [0075-sort-colors](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0088-merge-sorted-array) |
| [0141-linked-list-cycle](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0141-linked-list-cycle) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0908-middle-of-the-linked-list](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0908-middle-of-the-linked-list) |
## Binary Search
|  |
| ------- |
| [0033-search-in-rotated-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0074-search-a-2d-matrix](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0074-search-a-2d-matrix) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0792-binary-search](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0792-binary-search) |
| [0907-koko-eating-bananas](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0907-koko-eating-bananas) |
## Greedy
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0011-container-with-most-water) |
## Dynamic Programming
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0042-trapping-rain-water) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0121-best-time-to-buy-and-sell-stock) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0020-valid-parentheses) |
| [0042-trapping-rain-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0042-trapping-rain-water) |
| [0150-evaluate-reverse-polish-notation](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0150-evaluate-reverse-polish-notation) |
| [0155-min-stack](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0155-min-stack) |
| [0739-daily-temperatures](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0739-daily-temperatures) |
## Monotonic Stack
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0042-trapping-rain-water) |
| [0739-daily-temperatures](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0739-daily-temperatures) |
## Math
|  |
| ------- |
| [0150-evaluate-reverse-polish-notation](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0150-evaluate-reverse-polish-notation) |
| [0412-fizz-buzz](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0412-fizz-buzz) |
## String
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0014-longest-common-prefix) |
| [0020-valid-parentheses](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0020-valid-parentheses) |
| [0242-valid-anagram](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0242-valid-anagram) |
| [0412-fizz-buzz](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0412-fizz-buzz) |
## Simulation
|  |
| ------- |
| [0412-fizz-buzz](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0412-fizz-buzz) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0014-longest-common-prefix) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0015-3sum) |
| [0075-sort-colors](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0088-merge-sorted-array) |
| [0217-contains-duplicate](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0242-valid-anagram) |
## Quicksort
|  |
| ------- |
| [0075-sort-colors](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0075-sort-colors) |
## Bubble Sort
|  |
| ------- |
| [0075-sort-colors](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0075-sort-colors) |
## Matrix
|  |
| ------- |
| [0074-search-a-2d-matrix](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0074-search-a-2d-matrix) |
## Linked List
|  |
| ------- |
| [0141-linked-list-cycle](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0141-linked-list-cycle) |
| [0206-reverse-linked-list](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0206-reverse-linked-list) |
| [0908-middle-of-the-linked-list](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0908-middle-of-the-linked-list) |
## Recursion
|  |
| ------- |
| [0206-reverse-linked-list](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0206-reverse-linked-list) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0001-two-sum) |
| [0141-linked-list-cycle](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0141-linked-list-cycle) |
| [0217-contains-duplicate](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0242-valid-anagram) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0141-linked-list-cycle](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0141-linked-list-cycle) |
## Prefix Sum
|  |
| ------- |
| [0238-product-of-array-except-self](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0238-product-of-array-except-self) |
## Tree
|  |
| ------- |
| [0098-validate-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0100-same-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0110-balanced-binary-tree) |
| [0199-binary-tree-right-side-view](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0199-binary-tree-right-side-view) |
| [0226-invert-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0543-diameter-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0543-diameter-of-binary-tree) |
| [0572-subtree-of-another-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0572-subtree-of-another-tree) |
## Depth-First Search
|  |
| ------- |
| [0098-validate-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0100-same-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0110-balanced-binary-tree) |
| [0199-binary-tree-right-side-view](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0199-binary-tree-right-side-view) |
| [0226-invert-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0543-diameter-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0543-diameter-of-binary-tree) |
| [0572-subtree-of-another-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0572-subtree-of-another-tree) |
## Breadth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0100-same-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0199-binary-tree-right-side-view](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0199-binary-tree-right-side-view) |
| [0226-invert-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0226-invert-binary-tree) |
## Binary Tree
|  |
| ------- |
| [0098-validate-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0100-same-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0110-balanced-binary-tree) |
| [0199-binary-tree-right-side-view](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0199-binary-tree-right-side-view) |
| [0226-invert-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0543-diameter-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0543-diameter-of-binary-tree) |
| [0572-subtree-of-another-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0572-subtree-of-another-tree) |
## DP on Trees
|  |
| ------- |
| [0543-diameter-of-binary-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0543-diameter-of-binary-tree) |
## String Matching
|  |
| ------- |
| [0572-subtree-of-another-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0572-subtree-of-another-tree) |
## Hash Function
|  |
| ------- |
| [0572-subtree-of-another-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0572-subtree-of-another-tree) |
## Binary Search Tree
|  |
| ------- |
| [0098-validate-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0098-validate-binary-search-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
## Binary Lifting
|  |
| ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
## Lowest Common Ancestor
|  |
| ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
## Bracket Sequences
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0020-valid-parentheses) |
## Design
|  |
| ------- |
| [0155-min-stack](https://github.com/sravanthikottakota21-web/leetcode-solutions/tree/master/0155-min-stack) |
<!---LeetCode Topics End-->