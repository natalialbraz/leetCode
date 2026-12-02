package plans.phase1easy.p3945_digit_frequency

class Solution {
    fun digitFrequencyScore(n: Int): Int {
        val frequency = HashMap<Char, Int>()
        for (char in n.toString()) {
            frequency[char] = frequency.getOrDefault(char, 0) + 1
        }
        var sum = 0

        for ((digit, count) in frequency) {
            sum += digit.digitToInt() * count
        }
        return sum
    }
}