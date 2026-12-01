package plans.phase1easy.p0201_happy_number

class Solution {

    fun isHappy(n: Int): Boolean {
        val seen = HashSet<Int>()
        var current = n
        while (current != 1) {
            if (!seen.add(current)) return false
            var x = current
            var sum = 0
            while (x > 0) {
                val digit = x % 10
                sum += digit * digit
                x /= 10
            }
            current = sum
        }
        return true
    }
}