public class MiniMumPenalityShop {

    public static int bestClosingTime(String customers){
        int n = customers.length();
        int maxScore = 0;
        int ans = 0;
        int penality = 0;

        for(int i=0; i<n; i++){
            if(customers.charAt(i)=='Y'){
                penality++;
            }
            else{
                penality--;
            }

            if(penality>maxScore){
                maxScore = penality;
                ans = i+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String customers ="YYNY";
        int result = bestClosingTime(customers);
        System.out.println(result);
    }
}
