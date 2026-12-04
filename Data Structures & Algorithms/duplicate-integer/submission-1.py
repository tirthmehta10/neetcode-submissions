class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        numSet = set()   # create empty set
        
        for num in nums:   # iterate over values
            if num in numSet:
                return True
            numSet.add(num)
        
        return False