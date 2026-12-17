package programmers.Q1;

class Solution {
    public int[] solution(int[] arr) {
        int[] answer = {};
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i]; j++){
                answer[j] = arr[i];
            }
        }
        return answer;
    }
}
