import java.util.Arrays;

public class GrumpyBookStore {
    public static int maxSatisfied(int[] customers, int[] grumpy, int minutes){
        // Method 1 : 
        // int n = customers.length;
        // int satisfied = 0;
        // for(int i=0; i<n; i++){
        //     if(grumpy[i]==0){
        //         satisfied+=customers[i];
        //     }
        // }

        // int extraSatisfied = 0;
        // for(int i=0; i<minutes; i++){
        //     if(grumpy[i]==1){
        //         extraSatisfied+=customers[i];
        //     }
        // }

        // int maxExtraSatisfied = extraSatisfied;

        // for(int i=minutes; i<n; i++){
        //     if(grumpy[i]==1){
        //         extraSatisfied+=customers[i];
        //     }
        //     if(grumpy[i-minutes]==1){
        //         extraSatisfied-=customers[i-minutes];
        //     }
        //     maxExtraSatisfied = Math.max(maxExtraSatisfied, extraSatisfied);
        // }
        // return satisfied+maxExtraSatisfied;

        // Method 2 : Just way of changing visualization

        int n = customers.length;
        int i = 0, j = minutes-1, a = i, b = j;
        int unsatisfied = 0, maxUnsatisfied = 0, satisfied = 0;

        for(int k=0; k<=j; k++){
            if(grumpy[k]==1) unsatisfied+=customers[k];
        }

        while(j<n){
            if(maxUnsatisfied<unsatisfied){
                maxUnsatisfied = unsatisfied;
                a = i;
                b = j;
            }
            i++;
            j++;
            if(j<n && grumpy[j]==1) unsatisfied+=customers[j];
            if(grumpy[i-1]==1) unsatisfied-=customers[i-1];
        }

        for(int k=a; k<=b; k++){
            grumpy[k] = 0;
        }

        for(int k=0; k<n; k++){
            if(grumpy[k]==0) satisfied+=customers[k];
        }

        return satisfied;
    }
    
    public static void main(String[] args) {
        int[] customers = {1,0,1,2,1,1,7,5};
        int[] grumpy = {0,1,0,1,0,1,0,1};
        int minutes = 3;
        System.out.println(maxSatisfied(customers, grumpy, minutes));
    }
}
