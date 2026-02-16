public class GrumpyBookStore {
    public static int maxSatisfied(int[] customers, int[] grumpy, int minutes){
        int n = customers.length;
        int satisfied = 0;
        for(int i=0; i<n; i++){
            if(grumpy[i]==0){
                satisfied+=customers[i];
            }
        }

        int extraSatisfied = 0;
        for(int i=0; i<minutes; i++){
            if(grumpy[i]==1){
                extraSatisfied+=customers[i];
            }
        }

        int maxExtraSatisfied = extraSatisfied;

        for(int i=minutes; i<n; i++){
            if(grumpy[i]==1){
                extraSatisfied+=customers[i];
            }
            if(grumpy[i-minutes]==1){
                extraSatisfied-=customers[i-minutes];
            }
            maxExtraSatisfied = Math.max(maxExtraSatisfied, extraSatisfied);
        }
        return satisfied+maxExtraSatisfied;
    }
    public static void main(String[] args) {
        int[] customers = {1,0,1,2,1,1,7,5};
        int[] grumpy = {0,1,0,1,0,1,0,1};
        int minutes = 3;
        System.out.println(maxSatisfied(customers, grumpy, minutes));
    }
}
