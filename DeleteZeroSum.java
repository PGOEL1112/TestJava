import java.util.HashMap;
import java.util.Map;

public class DeleteZeroSum {
    class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
    }

    public ListNode removeZeroSum(ListNode head){
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        Map<Integer, ListNode> map = new HashMap<>();

        int sum = 0;
        ListNode curr = dummy;

        while(curr!=null){
            sum+=curr.val;
            if(map.containsKey(sum)){
                ListNode prev = map.get(sum);
                ListNode temp = prev.next;
                int tempSum = sum;

                while(temp!=curr){
                    tempSum+=temp.val;
                    map.remove(tempSum);
                    temp = temp.next;
                }
                prev.next = curr.next;
            }
            else{
                map.put(sum, curr);
             }
            curr = curr.next;
        }
        return dummy.next;
    } 

    public static void main(String[] args) {
        DeleteZeroSum obj = new DeleteZeroSum();
        ListNode head = obj.new ListNode(1);
        head.next = obj.new ListNode(4);
        head.next.next = obj.new ListNode(-3);
        head.next.next.next = obj.new ListNode(3);
        head.next.next.next.next = obj.new ListNode(1);

        ListNode ans = obj.removeZeroSum(head);
        while(ans!=null){
            System.out.print(ans.val+" ");
            ans = ans.next;
        }
    }

}
