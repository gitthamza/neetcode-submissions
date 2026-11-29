 class ListNode{
    
    constructor(val){
        this.val=val;
        this.next=null;
    }
}
class LinkedList {
     
    constructor(head, tail) {
        this.head = new ListNode(-1);
        this.tail = this.head;
    }

    /**
     * @param {number} index
     * @return {number}
     */
    get(index) {
        let node = this.head;
        let i=0;
        while(i <= index && node != null){
            node = node.next;
            i++;
        }
        if(node != null){
            return node.val;
        }
        return -1;
    }

    /**
     * @param {number} val
     * @return {void}
     */
    insertHead(val) {
        let node = new ListNode(val);
        node.next = this.head.next;
        this.head.next = node;
        if (node.next === null){
            this.tail = node;
        }
    }

    /**
     * @param {number} val
     * @return {void}
     */
    insertTail(val) {
        let node = new ListNode(val);
        this.tail.next = node;
        this.tail = node;
    }

    /**
     * @param {number} index
     * @return {boolean}
     */
    remove(index) {
        let node = this.head;
        let i = 0;
        while(i < index && node != null){
            node = node.next;
            i++;
        }
        if(node != null && node.next != null){
            if(node.next === this.tail){
                this.tail = node;
            }
            node.next = node.next.next;
            return true;
        }
        return false;
    }

    /**
     * @return {number[]}
     */
    getValues() {
        let node = this.head.next;
        let arr = [];
        while(node != null){
            arr.push(node.val);
            node = node.next;
        }
        return arr;
    }
}
