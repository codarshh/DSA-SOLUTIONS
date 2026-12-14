// class Solution {
//     public int totalFruit(int[] fruits) {
//         int n = fruits.length;
//         int maxFruits = 0;
//         for (int start = 0; start < n; start++) {
//             int type1 = -1;
//             int type2 = -1;
//             int count = 0;
//             for (int end = start; end < n; end++) {
//                 int currentType = fruits[end];
//                 if (currentType != type1 && currentType != type2) {
//                     if (type1 != -1 && type2 != -1) {
//                         break;
//                     }
//                     if (type1 == -1) {
//                         type1 = currentType;
//                     } else {
//                         type2 = currentType;
//                     }
//                 }
//                 count++;
//             }
//             if (count > maxFruits) {
//                 maxFruits = count;
//             }
//         }
//         return maxFruits;
//     }
// }




class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxFruits = 0;
        int type1 = -1;
        int type2 = -1;
        int start = 0;
        int count = 0;
        for (int end = 0; end < n; end++) {
            int currentType = fruits[end];
            if (currentType != type1 && currentType != type2) {
                if (type1 == -1) {
                    type1 = currentType;
                } 
                else if (type2 == -1) {
                    type2 = currentType;
                } 
                else {
                    int lastType = fruits[end - 1];
                    start = end - 1;
                    while (start > 0 && fruits[start - 1] == lastType) {
                        start--;
                    }
                    type1 = lastType;
                    type2 = currentType;
                }
            }
            count = end - start + 1;
            if (count > maxFruits) {
                maxFruits = count;
            }
        }
        return maxFruits;
    }
}
