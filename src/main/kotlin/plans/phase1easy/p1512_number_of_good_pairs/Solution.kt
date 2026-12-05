package plans.phase1easy.p1512_number_of_good_pairs

fun main() {
    fun numIdenticalPairs(nums: IntArray): Int {
        var j = 0
        var count = 0
        while (j <= nums.size) {
            for (i in 0..<nums.size) {
                if (i <= j ) continue
                if (nums[i] == nums[j]) {
                    count++
                }
                println("i is: $i")
                println("j is: $j")
            }
            j++
        }
        return count
    }

    fun numIdenticalPairsOptimal(nums: IntArray): Int {
        val seen = HashMap<Int, Int>()
        var count = 0
        for (n in nums) {
            val before = seen.getOrDefault(n, 0)
            count += before
            seen[n] = before + 1
        }
        return count
    }

    numIdenticalPairs(intArrayOf(1,2,3,1,1,3))
}