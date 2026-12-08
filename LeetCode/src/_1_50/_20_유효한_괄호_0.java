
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
     * 알고리즘 처리 순서:
     * 1. 문자열의 길이가 홀수이면 즉시 false 반환
     * 2. 여는 괄호를 저장할 Stack 생성
     * 3. 문자열을 문자 배열로 변환하여 순차적으로 탐색
     * 4. 여는 괄호는 Stack에 저장
     * 5. 닫는 괄호인 경우 Stack이 비어 있는지 확인
     * 6. Stack의 최상단 데이터를 제거하고 괄호의 짝 비교
     * 7. 괄호의 짝이 일치하지 않으면 false 반환
     * 8. 모든 문자 탐색 후 Stack이 비어 있는지 확인
     *
     * 시간 복잡도: O(N)
     * - N은 입력 문자열의 길이
     * - toCharArray(): O(N)
     * - 문자열 순차 탐색: O(N)
     * - push(): 분할 상환 O(1)
     * - pop(), isEmpty(): O(1)
     * - 전체 시간 복잡도: O(N) + O(N) = O(N)
     *
     * 공간 복잡도: O(N)
     * - 문자 배열: O(N)
     * - Stack: 최대 N개의 여는 괄호 저장 가능
     * - ch, top 등 개별 변수: O(1)
     * - 전체 보조 공간 복잡도: O(N)
     *
     * 최적화:
     * - 문자열의 길이가 홀수이면 Early Return 처리
     * - 불필요한 Stack 생성 및 반복문 실행 방지
     * - 홀수 길이 입력의 시간 및 보조 공간 복잡도: O(1)
     * - 최악의 시간 및 보조 공간 복잡도는 O(N)으로 동일
     *
     * LeetCode 제출 결과:
     * Accepted (승인됨)
     *
     * 제출일시: 2026년 12월 8일 16시 38분
     * 테스트 케이스: 103/103 통과
     * Runtime: 3 ms (Beats 94.84%)
     * Memory: 42.80 MB (Beats 48.36%)
     */

    static class Solution {

        public boolean isValid(String s) {

            // 1. 문자열의 길이가 홀수인지 확인
            // 올바른 괄호는 반드시 짝을 이루어야 한다.
            // 홀수이면 Stack 생성 및 반복문 실행 없이
            // 즉시 false를 반환한다. (Early Return)
            if (s.length() % 2 != 0) {
                return false;
            }

            // 2. 여는 괄호를 저장할 스택 생성
            // Deque: 인터페이스
            // ArrayDeque: 구현 클래스
            // Character: char 기본 자료형의 래퍼 클래스
            // 제네릭에는 기본 자료형을 직접 사용할 수 없다.
            Deque<Character> stack = new ArrayDeque<>();

            // 3. 문자열을 문자 배열로 변환하여 순차적으로 탐색
            // toCharArray(): String -> char[]
            // 향상된 for문을 사용하여 문자를 하나씩 추출한다.
            for (char ch : s.toCharArray()) {

                // 4. 여는 괄호인 경우 스택에 저장
                // OR(||): 조건 중 하나라도 true이면 true
                // 단락 평가: true인 조건을 만나면 이후 조건은 평가하지 않는다.
                if (ch == '(' || ch == '[' || ch == '{') {

                    // 오토박싱(Autoboxing)
                    // 기본 자료형 char가 Character 객체로 자동 변환된다.
                    stack.push(ch);

                } else {

                    // 5. 닫는 괄호인데 스택이 비어 있는 경우
                    // 대응하는 여는 괄호가 없으므로 false 반환
                    // 빈 스택에서 pop() 호출 시 발생하는 예외도 방지한다.
                    if (stack.isEmpty()) {
                        return false;
                    }

                    // 6. 가장 마지막에 저장한 여는 괄호를
                    // 스택에서 제거하고 반환받는다.
                    //
                    // 오토언박싱(Auto Unboxing)
                    // Character 객체가 기본 자료형 char로 자동 변환된다.
                    char top = stack.pop();

                    // 7. 소괄호의 짝이 일치하는지 확인
                    // AND(&&): 두 조건이 모두 true인 경우 true
                    // 현재 문자가 닫는 소괄호이고
                    // 추출한 문자가 여는 소괄호가 아니면 false 반환
                    if (ch == ')' && top != '(') {
                        return false;
                    }

                    // 8. 대괄호의 짝이 일치하는지 확인
                    if (ch == ']' && top != '[') {
                        return false;
                    }

                    // 9. 중괄호의 짝이 일치하는지 확인
                    if (ch == '}' && top != '{') {
                        return false;
                    }
                }
            }

            // 10. 모든 문자 탐색이 끝난 후 스택 상태 확인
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
        // 추가 예제 4. 문자열의 길이가 홀수인 경우
        // ========================================

        // Early Return에 의해 즉시 false 반환

        String s9 = "(()";

        boolean result9 = sol.isValid(s9);

        System.out.println("추가 예제 4: " + result9); // false

        // ========================================
        // 추가 예제 5. 독립적인 괄호의 짝
        // ========================================

        String s10 = "()()";

        boolean result10 = sol.isValid(s10);

        System.out.println("추가 예제 5: " + result10); // true

        // ========================================
        // 추가 예제 6. 여는 괄호가 남아 있는 경우
        // ========================================

        // 문자열의 길이는 짝수이지만
        // 모든 문자 탐색 후 스택에 여는 괄호가 남아 있다.

        String s11 = "(()(";

        boolean result11 = sol.isValid(s11);

        System.out.println("추가 예제 6: " + result11); // false

        // ========================================
        // 추가 예제 7. 대응하는 여는 괄호가 없는 경우
        // ========================================

        // 문자열의 길이는 짝수이지만
        // 첫 번째 닫는 괄호를 탐색할 때 스택이 비어 있다.

        String s12 = ")(";

        boolean result12 = sol.isValid(s12);

        System.out.println("추가 예제 7: " + result12); // false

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

        // Deque: 인터페이스
        // ArrayDeque: 구현 클래스
        // Character: 래퍼 클래스

        Deque<Character> stack = new ArrayDeque<>();

        System.out.println("스택 초기 상태: " + stack); // []

        // ========================================
        // 추가 학습 3. push() - 데이터 추가
        // ========================================

        // 스택의 가장 위에 데이터를 추가한다.
        // char -> Character (오토박싱)

        stack.push('(');

        System.out.println("push 후: " + stack); // [(]

        stack.push('[');

        System.out.println("push 후: " + stack); // [[, (]

        stack.push('{');

        System.out.println("push 후: " + stack); // [{, [, (]

        // ========================================
        // 추가 학습 4. size() - 데이터 개수 확인
        // ========================================

        int sizeBefore = stack.size();

        System.out.println("현재 스택 크기: " + sizeBefore); // 3

        // ========================================
        // 추가 학습 5. peek() - 최상단 데이터 조회
        // ========================================

        // 가장 마지막에 추가한 데이터를 조회한다.
        // 데이터를 제거하지 않는다.
        // Character -> char (오토언박싱)

        char peekValue = stack.peek();

        System.out.println("peek 반환값: " + peekValue); // {
        System.out.println("peek 후: " + stack); // [{, [, (]
        System.out.println("peek 후 크기: " + stack.size()); // 3

        // ========================================
        // 추가 학습 6. pop() - 데이터 제거 및 반환
        // ========================================

        // 가장 마지막에 추가한 데이터를 제거하고 반환한다.
        // Character -> char (오토언박싱)

        char popValue1 = stack.pop();

        System.out.println("pop 반환값: " + popValue1); // {
        System.out.println("pop 후: " + stack); // [[, (]
        System.out.println("pop 후 크기: " + stack.size()); // 2

        char popValue2 = stack.pop();

        System.out.println("pop 반환값: " + popValue2); // [
        System.out.println("pop 후: " + stack); // [(]

        char popValue3 = stack.pop();

        System.out.println("pop 반환값: " + popValue3); // (
        System.out.println("pop 후: " + stack); // []

        // ========================================
        // 추가 학습 7. isEmpty() - 스택 상태 확인
        // ========================================

        boolean empty = stack.isEmpty();

        System.out.println("스택이 비어 있는가: " + empty); // true

        // ========================================
        // 추가 학습 8. 오토박싱 및 오토언박싱
        // ========================================

        char primitiveChar = '(';

        // 오토박싱: char -> Character
        Character wrapperChar = primitiveChar;

        // 오토언박싱: Character -> char
        char unboxingChar = wrapperChar;

        System.out.println("기본 자료형: " + primitiveChar);
        System.out.println("오토박싱 결과: " + wrapperChar);
        System.out.println("오토언박싱 결과: " + unboxingChar);

        // 명시적으로 작성하면 다음과 같다.
        // Character wrapperChar = Character.valueOf(primitiveChar);
        // char unboxingChar = wrapperChar.charValue();

        // ========================================
        // 추가 학습 9. 빈 스택에서 peek() 호출
        // ========================================

        // 빈 스택에서 peek()을 호출하면 null을 반환한다.
        // null을 char로 오토언박싱하면
        // NullPointerException이 발생하므로 Character로 받는다.

        Character emptyPeek = stack.peek();

        System.out.println("빈 스택 peek 반환값: " + emptyPeek); // null

        // 빈 스택에서 pop()을 호출하면
        // NoSuchElementException이 발생한다.

        // ========================================
        // 학습 핵심 정리
        // ========================================

        // 1. Deque<Character> stack = new ArrayDeque<>();
        //    -> Character 타입의 데이터를 저장할 자료구조 생성
        //    -> Deque 인터페이스와 ArrayDeque 구현 클래스 활용
        //    -> Deque: Double Ended Queue (양방향 큐)

        // 2. 기본 자료형과 래퍼 클래스
        //    -> char: 기본 자료형 (Primitive Type)
        //    -> Character: 래퍼 클래스 (Wrapper Class)
        //    -> 제네릭에는 기본 자료형을 직접 사용할 수 없다.
        //    -> char와 Character는 상속 관계가 아니다.

        // 3. 오토박싱(Autoboxing)
        //    -> 기본 자료형을 래퍼 클래스 객체로 자동 변환
        //    -> char -> Character
        //    -> stack.push(ch)에서 발생

        // 4. 오토언박싱(Auto Unboxing)
        //    -> 래퍼 클래스 객체를 기본 자료형으로 자동 변환
        //    -> Character -> char
        //    -> char top = stack.pop()에서 발생
        //    -> 업캐스팅 및 다운캐스팅과는 다른 개념

        // 5. s.toCharArray();
        //    -> 문자열(String)을 문자 배열(char[])로 변환
        //    -> 새로운 문자 배열을 생성하므로 O(N) 공간 사용

        // 6. 향상된 for문(Enhanced for loop)
        //    -> 배열 또는 Iterable의 요소를 순차적으로 탐색
        //    -> for (char ch : s.toCharArray())

        // 7. stack.push(ch);
        //    -> 스택의 가장 위에 데이터를 추가한다.
        //    -> 분할 상환 시간 복잡도: O(1)

        // 8. stack.peek();
        //    -> 스택의 가장 위에 있는 데이터를 조회한다.
        //    -> 데이터를 제거하지 않는다.
        //    -> 스택이 비어 있으면 null을 반환한다.
        //    -> 시간 복잡도: O(1)

        // 9. stack.pop();
        //    -> 스택의 가장 위에 있는 데이터를 제거하고 반환한다.
        //    -> 스택이 비어 있으면 NoSuchElementException 발생
        //    -> 시간 복잡도: O(1)

        // 10. stack.size();
        //     -> 스택에 저장된 데이터의 개수를 반환한다.
        //     -> 시간 복잡도: O(1)

        // 11. stack.isEmpty();
        //     -> 스택이 비어 있는지 확인한다.
        //     -> 비어 있으면 true, 데이터가 존재하면 false
        //     -> 시간 복잡도: O(1)

        // 12. LIFO(Last In First Out)
        //     -> 후입선출
        //     -> 가장 마지막에 추가한 데이터가 가장 먼저 제거된다.

        // 13. 논리 연산자
        //     -> OR(||): 하나의 조건이라도 true이면 true
        //     -> AND(&&): 모든 조건이 true이면 true

        // 14. 단락 평가(Short-circuit Evaluation)
        //     -> OR: true인 조건을 만나면 이후 조건 평가 생략
        //     -> AND: false인 조건을 만나면 이후 조건 평가 생략

        // 15. Early Return(조기 반환)
        //     -> 불필요한 로직 실행 전에 메서드를 종료한다.
        //     -> 문자열의 길이가 홀수이면 즉시 false 반환
        //     -> 불필요한 Stack 생성 및 반복문 실행 방지

        // 16. 시간 복잡도(Time Complexity)
        //     -> 입력 크기에 따른 연산 횟수의 증가율
        //     -> O(1): 상수 시간
        //     -> O(log N): 로그 시간
        //     -> O(N): 선형 시간
        //     -> O(N log N): 선형 로그 시간
        //     -> O(N^2): 이차 시간
        //     -> O(2^N): 지수 시간
        //
        //     -> 독립적인 반복문: 실행 횟수를 더한다.
        //     -> 중첩 반복문: 각 반복문의 실행 횟수를 고려한다.
        //     -> 각각 N번 실행되는 이중 반복문: O(N^2)
        //     -> 상수 계수 및 낮은 차수의 항은 생략한다.
        //     -> O(N + N) = O(2N) = O(N)
        //     -> O(N + N^2) = O(N^2)
        //     -> 현재 알고리즘의 최악 시간 복잡도: O(N)

        // 17. 공간 복잡도(Space Complexity)
        //     -> 입력 크기에 따른 메모리 사용량의 증가율
        //     -> Stack: O(N)
        //     -> 문자 배열: O(N)
        //     -> 개별 변수: O(1)
        //     -> 현재 알고리즘의 최악 보조 공간 복잡도: O(N)

        // 18. return stack.isEmpty();
        //     -> 모든 괄호의 짝이 일치하는지 최종 확인한다.
        //     -> 스택이 비어 있으면 true를 반환한다.
        //     -> 여는 괄호가 남아 있으면 false를 반환한다.
    }
}
