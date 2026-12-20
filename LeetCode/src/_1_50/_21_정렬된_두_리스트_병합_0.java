
package _1_50;

public class _21_정렬된_두_리스트_병합_0 {

    /*
     * 21. 정렬된 두 리스트 병합 (Merge Two Sorted Lists)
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
     *
     * [핵심 자료구조 및 알고리즘]
     * - 단일 연결 리스트(Singly Linked List)
     * - 투 포인터(Two Pointers)
     * - 더미 노드(Dummy Node)
     * - 정렬된 리스트 병합(Merge)
     * - 객체 참조 및 기존 노드 재사용
     *
     * [문제 해결 방법]
     * 1. 병합된 리스트의 시작점을 관리할 더미 노드를 생성한다.
     * 2. current 참조변수로 현재 병합 위치를 관리한다.
     * 3. 두 리스트의 현재 노드 값을 비교한다.
     * 4. 값이 작거나 같은 노드를 병합 리스트에 연결한다.
     * 5. 선택된 리스트와 current를 다음 노드로 이동시킨다.
     * 6. 두 리스트 중 하나가 null이 되면 반복문을 종료한다.
     * 7. 남아 있는 리스트의 첫 번째 노드 참조를 연결한다.
     * 8. dummy.next를 통해 실제 첫 번째 노드를 반환한다.
     *
     * [시간 복잡도]
     * O(N + M)
     *
     * - N: list1의 노드 개수
     * - M: list2의 노드 개수
     * - 두 리스트의 노드를 순차적으로 비교한다.
     * - 두 리스트가 비어 있지 않은 경우 최대 비교 횟수는 N + M - 1이다.
     * - 남아 있는 리스트의 연결은 O(1)에 수행된다.
     *
     * [공간 복잡도]
     * O(1)
     *
     * - 입력 연결 리스트를 제외한 추가 공간 기준이다.
     * - 기존 노드 객체가 이미 메모리에 존재하므로
     *   새로운 데이터 노드를 생성하지 않고 참조만 변경한다.
     * - 추가로 생성하는 노드는 dummy 하나뿐이다.
     * - 입력 노드의 개수가 증가해도 추가 메모리는 일정하다.
     *
     * ※ 시간 및 공간 복잡도는 mergeTwoLists() 메서드 기준이다.
     */

    // 단일 연결 리스트의 노드 정의
    static class ListNode {

        int val;        // 현재 노드의 값
        ListNode next;  // 다음 노드를 가리키는 참조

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

        // 예시 1: 두 연결 리스트가 모두 존재하는 경우
        ListNode list1 = createList(new int[]{1, 2, 4});
        ListNode list2 = createList(new int[]{1, 3, 4});

        ListNode result1 = solution.mergeTwoLists(list1, list2);

        System.out.print("예시 1 결과: ");
        printList(result1);

        // 예시 2: 두 연결 리스트가 모두 비어 있는 경우
        ListNode result2 = solution.mergeTwoLists(null, null);

        System.out.print("예시 2 결과: ");
        printList(result2);

        // 예시 3: 하나의 연결 리스트만 존재하는 경우
        ListNode list3 = createList(new int[]{0});

        ListNode result3 = solution.mergeTwoLists(null, list3);

        System.out.print("예시 3 결과: ");
        printList(result3);
    }

    // 테스트용 배열을 단일 연결 리스트로 변환
    public static ListNode createList(int[] arr) {

        // 연결 리스트의 시작점을 관리할 더미 노드 생성
        ListNode dummy = new ListNode(0);

        // 현재 연결 위치를 관리할 참조변수
        ListNode current = dummy;

        // 배열의 각 값을 새로운 노드로 생성하여 연결
        for (int val : arr) {

            current.next = new ListNode(val);

            // 다음 노드를 연결하기 위해 현재 위치 이동
            current = current.next;
        }

        // 더미 노드를 제외한 실제 첫 번째 노드 반환
        return dummy.next;
    }

    // 연결 리스트 출력
    public static void printList(ListNode head) {

        System.out.print("[");

        // 현재 노드가 존재하는 동안 반복
        while (head != null) {

            // 현재 노드의 값 출력
            System.out.print(head.val);

            // 다음 노드가 존재하는 경우 쉼표 출력
            if (head.next != null) {
                System.out.print(",");
            }

            // 다음 노드로 이동
            head = head.next;
        }

        System.out.println("]");
    }

    static class Solution {

        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

            /*
             * 1. 병합된 리스트의 시작점을 관리할 더미 노드 생성
             *
             * dummy는 실제 결과 데이터에 포함되지 않는 가상의 노드이다.
             * 첫 번째 노드와 이후 노드의 연결을 동일한 방식으로 처리하고,
             * 병합된 리스트의 시작점을 유지하기 위해 사용한다.
             *
             * dummy의 val은 실제 병합 결과에 영향을 주지 않는다.
             */
            ListNode dummy = new ListNode(0);

            /*
             * 2. 현재 병합 위치를 관리할 참조변수 생성
             *
             * 최초에는 dummy와 current가 동일한 객체를 가리킨다.
             *
             * dummy   : 병합된 리스트의 시작점 관리(고정)
             * current : 현재 병합된 마지막 노드 관리(이동)
             */
            ListNode current = dummy;

            /*
             * 3. 두 리스트에 모두 노드가 존재하는 동안 반복
             *
             * 두 리스트는 이미 오름차순으로 정렬되어 있으므로
             * 현재 가리키고 있는 두 노드의 값만 비교하면 된다.
             *
             * 두 리스트 중 하나라도 null이 되면 반복문을 종료한다.
             */
            while (list1 != null && list2 != null) {

                // list1의 현재 노드 값이 작거나 같은 경우
                if (list1.val <= list2.val) {

                    /*
                     * 새로운 노드를 생성하는 것이 아니라
                     * list1이 가리키는 기존 노드의 참조를 연결한다.
                     */
                    current.next = list1;

                    // list1이 다음 비교 대상 노드를 가리키도록 이동
                    list1 = list1.next;

                } else {

                    // list2의 현재 노드 값이 작은 경우
                    current.next = list2;

                    // list2가 다음 비교 대상 노드를 가리키도록 이동
                    list2 = list2.next;
                }

                /*
                 * 현재 병합된 마지막 노드로 이동한다.
                 *
                 * current를 이동시키지 않으면 동일한 노드의 next가
                 * 계속 덮어써져 정상적인 병합 리스트를 구성할 수 없다.
                 */
                current = current.next;
            }

            /*
             * 4. 남아 있는 연결 리스트 연결
             *
             * 반복문이 종료되었다는 것은 두 리스트 중
             * 적어도 하나의 리스트가 null이라는 의미이다.
             *
             * 남아 있는 리스트는 이미 오름차순으로 정렬되어 있고,
             * 마지막으로 선택한 노드보다 작지 않다.
             *
             * 또한 각 노드는 next를 통해 이미 연결되어 있으므로
             * 별도의 반복문 없이 첫 번째 노드의 참조만 연결하면
             * 나머지 모든 노드가 함께 연결된다.
             */
            if (list1 != null) {
                current.next = list1;
            } else {
                current.next = list2;
            }

            /*
             * 5. 병합된 연결 리스트의 첫 번째 노드 반환
             *
             * dummy는 실제 데이터에 포함되지 않는 가상의 노드이므로
             * dummy.next를 반환한다.
             *
             * 두 리스트가 모두 비어 있다면 null을 반환한다.
             */
            return dummy.next;
        }
    }
}
