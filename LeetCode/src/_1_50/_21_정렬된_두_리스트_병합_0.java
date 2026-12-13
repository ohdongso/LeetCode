
package _1_50;

public class _21_정렬된_두_리스트_병합_0 {

    /*
     * 21. 정렬된 두 리스트 병합
     *
     * [문제 설명]
     * 오름차순으로 정렬된 두 연결 리스트 list1, list2가 주어진다.
     * 두 연결 리스트의 기존 노드를 연결하여
     * 하나의 오름차순 연결 리스트로 병합한다.
     *
     * 병합된 연결 리스트의 첫 번째 노드(head)를 반환한다.
     *
     * [예시 1]
     * 입력: list1 = [1,2,4], list2 = [1,3,4]
     * 출력: [1,1,2,3,4,4]
     *
     * [예시 2]
     * 입력: list1 = [], list2 = []
     * 출력: []
     *
     * [예시 3]
     * 입력: list1 = [], list2 = [0]
     * 출력: [0]
     *
     * [제약 조건]
     * - 두 리스트 각각의 노드 수: 0 ~ 50
     * - 노드의 값: -100 ~ 100
     * - 두 리스트는 모두 오름차순으로 정렬되어 있다.
     */

    // 단일 연결 리스트의 노드 정의
    static class ListNode {

        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        // 예시 1
        ListNode list1 = createList(new int[]{1, 2, 4});
        ListNode list2 = createList(new int[]{1, 3, 4});

        ListNode result1 = solution.mergeTwoLists(list1, list2);

        System.out.print("예시 1 결과: ");
        printList(result1);

        // 예시 2
        ListNode result2 = solution.mergeTwoLists(null, null);

        System.out.print("예시 2 결과: ");
        printList(result2);

        // 예시 3
        ListNode list3 = createList(new int[]{0});

        ListNode result3 = solution.mergeTwoLists(null, list3);

        System.out.print("예시 3 결과: ");
        printList(result3);
    }

    // 배열을 단일 연결 리스트로 변환
    public static ListNode createList(int[] arr) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int val : arr) {
            current.next = new ListNode(val);
            current = current.next;
        }

        return dummy.next;
    }

    // 연결 리스트 출력
    public static void printList(ListNode head) {

        System.out.print("[");

        while (head != null) {

            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(",");
            }

            head = head.next;
        }

        System.out.println("]");
    }

    static class Solution {

        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

            // 1. 병합된 리스트의 시작점을 관리할 더미 노드 생성
            ListNode dummy = new ListNode(0);

            // 2. 현재 병합된 리스트의 마지막 노드를 가리키는 참조
            ListNode current = dummy;

            // 3. 두 리스트에 모두 노드가 존재하는 동안 반복
            while (list1 != null && list2 != null) {

                // list1의 값이 작거나 같은 경우
                if (list1.val <= list2.val) {

                    current.next = list1;
                    list1 = list1.next;

                } else {

                    // list2의 값이 작은 경우
                    current.next = list2;
                    list2 = list2.next;
                }

                // 병합된 리스트의 마지막 노드로 이동
                current = current.next;
            }

            // 4. 남아 있는 연결 리스트 연결
            if (list1 != null) {
                current.next = list1;
            } else {
                current.next = list2;
            }

            // 5. 더미 노드를 제외한 실제 첫 번째 노드 반환
            return dummy.next;
        }
    }
}
