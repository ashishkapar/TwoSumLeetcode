class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {

        for ((index1,value1) in nums.withIndex()){
            for ((index2,value2) in nums.withIndex()){
                if (index1==index2){
                    continue
                }
                else if(value1+value2 == target){
                    return intArrayOf(index1,index2)
                }
            }
        }
        return intArrayOf(0,0)
    }
}

fun main(){
    val solution  = Solution()
    val response = solution.twoSum(intArrayOf(1,2,3),4)
    println(response.contentToString())
}


