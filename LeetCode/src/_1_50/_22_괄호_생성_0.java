package _1_50;

import java.util.ArrayList;
import java.util.List;

public class _22_괄호_생성_0 {

    /*
     * 22. 괄호 생성 (Generate Parentheses)
     *
     * [문제 설명]
     * 정수 n이 주어졌을 때, n개의 괄호 쌍으로 만들 수 있는
     * 모든 올바른 괄호 조합을 리스트로 반환한다.
     *
     * [예시 1]
     * 입력: n = 3
     * 출력: ["((()))", "(()())", "(())()", "()(())", "()()()"]
     *
     * [예시 2]
     * 입력: n = 1
     * 출력: ["()"]
     *
     * [제약 조건]
     * 1 <= n <= 8
     *
     * [핵심 자료구조 및 알고리즘]
     * - ArrayList: 완성된 괄호 문자열 저장
     * - StringBuilder: 현재 탐색 중인 문자열 관리
     * - 재귀(Recursion): 자기 자신을 호출하는 구현 방식
     * - DFS: 하나의 경로를 깊이 우선으로 탐색
     * - 백트래킹: 선택(Choose), 탐색(Explore), 상태 복원(Undo)
     * - 가지치기: 올바르지 않은 탐색 경로를 사전에 제외
     *
     * [핵심 개념]
     * - Java는 값에 의한 전달(Pass by Value)을 사용한다.
     * - open, close, n은 각 재귀 호출마다 독립적인 값을 가진다.
     * - result, current는 참조값을 복사하여 동일한 객체를 공유한다.
     * - current는 재귀 호출 종료 후 직접 상태를 복원해야 한다.
     * - toString()으로 저장된 String은 current의 변경에 영향을 받지 않는다.
     * - return은 현재 메서드만 종료하며 이전 호출 위치로 복귀한다.
     *
     * [복잡도]
     * - 시간 복잡도: O(n * Cn)
     * - 보조 공간 복잡도: O(n)
     * - 결과 포함 공간 복잡도: O(n * Cn)
     * - Cn: n번째 카탈란 수(Catalan Number)
     *
     * ============================================================
     * [학습 진행 현황 - 2026.12.27]
     * ============================================================
     *
     * [완료]
     * 1. 문제 설명 및 요구사항 분석
     * 2. main() 메서드 분석
     * 3. Solution 클래스 구조 분석
     * 4. generateParenthesis() 메서드 분석
     * 5. backtrack() 매개변수 분석
     * 6. 첫 번째 if문: 종료 조건 및 결과 저장 분석
     * 7. 두 번째 if문: 여는 괄호 추가 조건 및 상태 복원 분석
     * 8. 세 번째 if문: 닫는 괄호 추가 조건 및 상태 복원 분석
     * 9. Java 기본형, 참조형 및 값에 의한 전달 개념 분석
     *
     * [다음 학습 진행 사항]
     * 1. n = 3을 기준으로 실제 재귀 호출 흐름 추적
     *    - 최초 backtrack(result, current, 0, 0, n) 호출부터 시작
     *    - 각 if문의 조건 검사 및 실행 순서 확인
     *    - 각 호출의 open, close, n, current, result 상태 확인
     *    - JVM 호출 스택 및 스택 프레임 변화 확인
     *
     * 2. 첫 번째 괄호 조합 "((()))" 생성 과정 추적
     *    - 재귀 호출이 발생할 때마다 실행 위치 확인
     *    - 종료 조건 만족 및 result 저장 과정 확인
     *
     * 3. 재귀 호출 종료 및 백트래킹 과정 추적
     *    - return 실행 후 이전 메서드의 복귀 위치 확인
     *    - deleteCharAt() 실행 전후 current 상태 비교
     *    - 이전 스택 프레임의 open, close 값 확인
     *    - 첫 번째 조합에서 두 번째 조합 "(()())"으로
     *      넘어가는 실제 실행 흐름 집중 분석
     *
     * 4. 나머지 괄호 조합 생성 및 전체 탐색 종료 확인
     * 5. 시간 및 공간 복잡도 상세 분석
     * 6. 최종 실행 테스트
     * 7. Git Commit 및 Push
     * 8. LeetCode 제출 및 Accepted 확인
     *
     * [다음 학습 시작 요청]
     * Sam gg! 22번 괄호 생성 문제 이어서 진행하자.
     * 개별 메서드와 세 개의 if문 분석까지 완료했어.
     * n = 3을 기준으로 최초 backtrack() 호출부터
     * 실제 재귀 호출과 복귀 과정을 한 단계씩 추적하자.
     * 특히 첫 번째 괄호 조합에서 두 번째 괄호 조합으로
     * 넘어가는 과정을 문답식으로 분석하자.
     *
     * 실제 재귀 호출 흐름을 충분히 이해한 후 제출할 것!
     * ============================================================
     */

    public static void main(String[] args) {

        Solution solution = new Solution();

        // 예시 1: 괄호 3쌍
        int n1 = 3;
        List<String> result1 = solution.generateParenthesis(n1);
        System.out.println("예시 1 결과: " + result1);

        // 예시 2: 괄호 1쌍
        int n2 = 1;
        List<String> result2 = solution.generateParenthesis(n2);
        System.out.println("예시 2 결과: " + result2);

        // 추가 테스트: 괄호 2쌍
        int n3 = 2;
        List<String> result3 = solution.generateParenthesis(n3);
        System.out.println("추가 테스트 결과: " + result3);

    }

    static class Solution {

        // 초기 탐색 환경 구성 및 최종 결과 반환
        public List<String> generateParenthesis(int n) {

            List<String> result = new ArrayList<>();
            StringBuilder current = new StringBuilder();

            backtrack(result, current, 0, 0, n);

            return result;

        }

        /*
         * result  : 완성된 괄호 조합 저장 리스트
         * current : 현재 탐색 중인 괄호 문자열
         * open    : 사용한 여는 괄호 개수
         * close   : 사용한 닫는 괄호 개수
         * n       : 전체 괄호 쌍의 개수
         */
        private void backtrack(List<String> result,
                               StringBuilder current,
                               int open,
                               int close,
                               int n) {

            // 첫 번째 if문: 종료 조건(Base Case)
            if (current.length() == 2 * n) {
                result.add(current.toString());
                return;
            }

            // 두 번째 if문: 여는 괄호 추가
            if (open < n) {
                current.append('(');                           // 선택
                backtrack(result, current, open + 1, close, n); // 탐색
                current.deleteCharAt(current.length() - 1);     // 상태 복원
            }

            // 세 번째 if문: 닫는 괄호 추가
            if (close < open) {
                current.append(')');                           // 선택
                backtrack(result, current, open, close + 1, n); // 탐색
                current.deleteCharAt(current.length() - 1);     // 상태 복원
            }

        }

    }

}