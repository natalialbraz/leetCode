package plans.phase1easy.p3668_restore_finishing_order

class Solution {

    fun recoverOrder(order: IntArray, friends: IntArray): IntArray {
        val set = friends.toSet()
        val result = mutableListOf<Int>()
        for (id in order){
            if(set.contains(id)) result.add(id)
        }
        return result.toIntArray()
    }

    fun recoverOrder2(order: IntArray, friends: IntArray): IntArray {
        val set = friends.toSet()
        return order.filter { it in set }.toIntArray()
    }
}