import java.util.*;
public class KillProcess {
    public static List<Integer> killsProcess(List<Integer>PID, List<Integer> PPID, int kill){
        Map<Integer, List<Integer>> tree = new HashMap<>();
        for(int i=0; i<PID.size(); i++){
            tree.putIfAbsent(PPID.get(i),new ArrayList<>());
            tree.get(PPID.get(i)).add(PID.get(i));
        }

        List<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        q.offer(kill);
        while(!q.isEmpty()){
            int curr = q.poll();
            ans.add(curr);

            if(tree.containsKey(curr)){
                for(int child : tree.get(curr)){
                    q.offer(child);
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] Pid = {1,3,10,5};
        List<Integer> PID = new ArrayList<>();
        for(int i=0; i<Pid.length; i++){
            PID.add(Pid[i]);
        }



        int[] ppid = {3,0,5,3};
        List<Integer> PPID = new ArrayList<>();
        for(int i=0; i<ppid.length; i++){
            PPID.add(ppid[i]);
        }

        int kill = 5;
        List<Integer> ans = killsProcess(PID,PPID,kill);
        System.out.println(ans);

    }
}
