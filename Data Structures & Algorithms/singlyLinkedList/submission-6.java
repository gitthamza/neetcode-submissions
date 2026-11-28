class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val, ListNode next){
        this.val=val;
        this.next=next;
    }
}
class LinkedList {
    private ListNode head;

    public LinkedList() {
        head=null;
    }

    public int get(int index) {
        ListNode node = head;
        int i=0;
        while(i < index && node != null){
            node = node.next;
            i++;
        }
        if(node == null){
            return -1;
        }
        return node.val;
    }

    public void insertHead(int val) {
        
        ListNode node = new ListNode(val,null);
        if (head == null){head = node; return;}
        node.next=head;
        head=node;
    }

    public void insertTail(int val) {
        if(head == null){
            head = new ListNode(val,null);
            return;
        }
        ListNode node = head;
        while(node.next != null){
            node = node.next;
        }
        node.next = new ListNode(val,null);
    }

    public boolean remove(int index) {
        if (head == null){return false;}
        if (index == 0){head = head.next; return true;}
        int i = 1;
        ListNode node = head;
        while(i < index && node.next != null){
            node = node.next;
            i++;
        }
        if(node.next != null){
            node.next = node.next.next;
            return true;
        }
        return false;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> arr = new ArrayList<Integer>();
        ListNode node =head;
        while(node != null){
            arr.add(node.val);
            node = node.next;
        }
        return arr;
    }
}
