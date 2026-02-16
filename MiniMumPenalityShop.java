public class MiniMumPenalityShop {

    public static int bestClosingTime(String customers){
        // int n = customers.length();
        // int maxScore = 0;
        // int ans = 0;
        // int penality = 0;

        // for(int i=0; i<n; i++){
        //     if(customers.charAt(i)=='Y'){
        //         penality++;
        //     }
        //     else{
        //         penality--;
        //     }

        //     if(penality>maxScore){
        //         maxScore = penality;
        //         ans = i+1;
        //     }
        // }
        // return ans;
        int n = customers.length();
        int minPenality = Integer.MAX_VALUE;
        int ans = 0;
        for(int i=0; i<=n; i++){
            int penality = 0;
            for(int j=0; j<n; j++){
                boolean shopClose;
                if(j<i) shopClose = false;
                else shopClose = true;


                if(customers.charAt(j)=='Y' && shopClose){
                    penality++;
                }
                else if(customers.charAt(j)=='N' && !shopClose){
                    penality++;
                }
            }
            if(penality<minPenality){
                minPenality = penality;
                ans = i;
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
