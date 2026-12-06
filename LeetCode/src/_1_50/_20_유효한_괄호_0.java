package _1_50;

import java.util.ArrayDeque;
import java.util.Deque;

public class _20_유효한_괄호_0 {

    /*
     * LeetCode 20. Valid Parentheses
     *
     * 문제:
     * 소괄호(), 대괄호[], 중괄호{}로 구성된 문자열이
     * 올바른 괄호 구조인지 판별한다.
     *
     * 조건:
     * 1. 열린 괄호는 같은 종류의 괄호로 닫아야 한다.
     * 2. 열린 괄호는 올바른 순서대로 닫아야 한다.
     * 3. 모든 닫는 괄호에는 대응하는 여는 괄호가 있어야 한다.
     *
     * 풀이:
     * Stack 자료구조 활용 (Deque + ArrayDeque)
     * LIFO(Last In First Out): 후입선출
     *
     * 시간 복잡도: O(N)
     * 공간 복잡도: O(N)
     *
     * LeetCode 제출 결과:
     * 미제출
     */

    static class Solution {

        public boolean isValid(String s) {

            // 1. 여는 괄호를 저장할 스택 생성
            // Deque 인터페이스를 ArrayDeque 클래스로 구현
            Deque<Character> stack = new ArrayDeque<>();

            // 2. 문자열을 문자 배열로 변환하여 순차적으로 탐색
            for (char ch : s.toCharArray()) {

                // 3. 여는 괄호인 경우 스택에 저장
                if (ch == '(' || ch == '[' || ch == '{') {

                    stack.push(ch);

                } else {

                    // 4. 닫는 괄호인데 스택이 비어 있는 경우
                    // 대응하는 여는 괄호가 없으므로 false 반환
                    if (stack.isEmpty()) {
                        return false;
                    }

                    // 5. 가장 마지막에 저장한 여는 괄호를
                    // 스택에서 제거하고 반환받는다.
                    char top = stack.pop();

                    // 6. 소괄호의 짝이 일치하는지 확인
                    if (ch == ')' && top != '(') {
                        return false;
                    }

                    // 7. 대괄호의 짝이 일치하는지 확인
                    if (ch == ']' && top != '[') {
                        return false;
                    }

                    // 8. 중괄호의 짝이 일치하는지 확인
                    if (ch == '}' && top != '{') {
                        return false;
                    }
                }
            }

            // 9. 모든 문자 탐색이 끝난 후 스택 상태 확인
            // 스택이 비어 있으면 모든 괄호의 짝이 일치
            // 스택에 여는 괄호가 남아 있으면 false 반환
            return stack.isEmpty();
        }
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        // ========================================
        // 예제 1. 기본 소괄호
        // ========================================

        String s1 = "()";

        boolean result1 = sol.isValid(s1);

        System.out.println("예제 1: " + result1); // true

        // ========================================
        // 예제 2. 서로 다른 종류의 괄호
        // ========================================

        String s2 = "()[]{}";

        boolean result2 = sol.isValid(s2);

        System.out.println("예제 2: " + result2); // true

        // ========================================
        // 예제 3. 괄호의 종류가 일치하지 않는 경우
        // ========================================

        String s3 = "(]";

        boolean result3 = sol.isValid(s3);

        System.out.println("예제 3: " + result3); // false

        // ========================================
        // 예제 4. 괄호 내부에 다른 괄호가 있는 경우
        // ========================================

        String s4 = "([])";

        boolean result4 = sol.isValid(s4);

        System.out.println("예제 4: " + result4); // true

        // ========================================
        // 예제 5. 괄호를 닫는 순서가 잘못된 경우
        // ========================================

        String s5 = "([)]";

        boolean result5 = sol.isValid(s5);

        System.out.println("예제 5: " + result5); // false

        // ========================================
        // 추가 예제 1. 여는 괄호만 존재하는 경우
        // ========================================

        String s6 = "(";

        boolean result6 = sol.isValid(s6);

        System.out.println("추가 예제 1: " + result6); // false

        // ========================================
        // 추가 예제 2. 닫는 괄호만 존재하는 경우
        // ========================================

        String s7 = ")";

        boolean result7 = sol.isValid(s7);

        System.out.println("추가 예제 2: " + result7); // false

        // ========================================
        // 추가 예제 3. 여러 종류의 중첩 괄호
        // ========================================

        String s8 = "{[()]}";

        boolean result8 = sol.isValid(s8);

        System.out.println("추가 예제 3: " + result8); // true

        // ========================================
        // 추가 예제 4. 여는 괄호가 남아 있는 경우
        // ========================================

        String s9 = "(()";

        boolean result9 = sol.isValid(s9);

        System.out.println("추가 예제 4: " + result9); // false

        // ========================================
        // 추가 학습 1. 문자열을 문자 배열로 변환
        // ========================================

        String str = "([])";

        char[] charArray = str.toCharArray();

        System.out.print("문자 배열 탐색: ");

        for (char ch : charArray) {

            System.out.print(ch + " ");
        }

        System.out.println();

        // ========================================
        // 추가 학습 2. Stack 자료구조 생성
        // ========================================

        Deque<Character> stack = new ArrayDeque<>();

        System.out.println("스택 초기 상태: " + stack); // []

        // ========================================
        // 추가 학습 3. push() - 데이터 추가
        // ========================================

        // 스택의 가장 위에 데이터를 추가한다.

        stack.push('(');

        System.out.println("push 후: " + stack); // [(]

        stack.push('[');

        System.out.println("push 후: " + stack); // [[, (]

        stack.push('{');

        System.out.println("push 후: " + stack); // [{, [, (]

        // ========================================
        // 추가 학습 4. peek() - 최상단 데이터 조회
        // ========================================

        // 가장 마지막에 추가한 데이터를 조회한다.
        // 데이터를 제거하지 않는다.

        char peekValue = stack.peek();

        System.out.println("peek 반환값: " + peekValue); // {
        System.out.println("peek 후: " + stack); // [{, [, (]

        // ========================================
        // 추가 학습 5. pop() - 데이터 제거 및 반환
        // ========================================

        // 가장 마지막에 추가한 데이터를 제거하고 반환한다.

        char popValue1 = stack.pop();

        System.out.println("pop 반환값: " + popValue1); // {
        System.out.println("pop 후: " + stack); // [[, (]

        char popValue2 = stack.pop();

        System.out.println("pop 반환값: " + popValue2); // [
        System.out.println("pop 후: " + stack); // [(]

        char popValue3 = stack.pop();

        System.out.println("pop 반환값: " + popValue3); // (
        System.out.println("pop 후: " + stack); // []

        // ========================================
        // 추가 학습 6. isEmpty() - 스택 상태 확인
        // ========================================

        boolean empty = stack.isEmpty();

        System.out.println("스택이 비어 있는가: " + empty); // true

        // ========================================
        // 학습 핵심 정리
        // ========================================

        // 1. Deque<Character> stack = new ArrayDeque<>();
        //    -> Character 타입의 데이터를 저장할 자료구조 생성
        //    -> Deque 인터페이스와 ArrayDeque 구현 클래스 활용

        // 2. s.toCharArray();
        //    -> 문자열(String)을 문자 배열(char[])로 변환

        // 3. stack.push(ch);
        //    -> 스택의 가장 위에 데이터를 추가한다.

        // 4. stack.peek();
        //    -> 스택의 가장 위에 있는 데이터를 조회한다.
        //    -> 데이터를 제거하지 않는다.
        //    -> 스택이 비어 있으면 null을 반환한다.

        // 5. stack.pop();
        //    -> 스택의 가장 위에 있는 데이터를 제거하고 반환한다.
        //    -> 스택이 비어 있으면 예외가 발생한다.

        // 6. stack.isEmpty();
        //    -> 스택이 비어 있는지 확인한다.
        //    -> 비어 있으면 true, 데이터가 존재하면 false

        // 7. LIFO(Last In First Out)
        //    -> 후입선출
        //    -> 가장 마지막에 추가한 데이터가 가장 먼저 제거된다.

        // 8. return stack.isEmpty();
        //    -> 모든 괄호의 짝이 일치하는지 최종 확인한다.
        //    -> 여는 괄호가 남아 있으면 false를 반환한다.
    }
}