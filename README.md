# algorithm-study
This is an auto push repository for Baekjoon Online Judge created with [BaekjoonHub](https://github.com/BaekjoonHub/BaekjoonHub).


---

# 코딩테스트 학습 기록

Java로 카카오 채용 코딩테스트와 SSAFY SW 역량 평가를 준비한다. 카카오테크 부트캠프 선발 전형은 별도로 구분한다. 운영 규칙은 [AGENTS.md](AGENTS.md)를 따른다.

## 진행 현황

| 번호 | 제목 | 출처·구분 | 유형 | 난이도 | 결과 | 풀이 시간 | 시간·공간 복잡도 |
| --- | --- | --- | --- | --- | --- | --- | --- |
| P001 | [숫자 비교하기](<개인문제풀이/P001. 숫자 비교하기/README.md>) | [프로그래머스 120807](https://school.programmers.co.kr/learn/courses/30/lessons/120807) · 일반 공개 연습 | 조건문 | 입문 | 로컬 검증 통과 · 92점 | 1분 | O(1) · O(1) |
| P002 | [같은 숫자는 싫어](<개인문제풀이/P002. 같은 숫자는 싫어/README.md>) | [프로그래머스 12906](https://school.programmers.co.kr/learn/courses/30/lessons/12906) · 일반 공개 연습 | 배열·반복문 | 기초 | 로컬 검증 통과 · 91점 | 10분 | O(n) · O(n) |
| P003 | [K번째수](problems/P003.md) | [프로그래머스 42748](https://school.programmers.co.kr/learn/courses/30/lessons/42748) · 일반 공개 연습 | 배열·정렬·인덱스 | 기초+ | 코드 검증 통과·학습 보류 76점 | 8분 | O(m n log(n+1)) · O(n+m) |
| P004 | [실패율](<개인문제풀이/P004. 실패율/README.md>) | [카카오 2019 공채](https://school.programmers.co.kr/learn/courses/30/lessons/42889) · 공개 기출 | 집계·정렬 | 실전 입문 | 로컬 검증 통과 · 82점 | 20분 | O(M log(N+1)+N log(N+1)) · O(N) |
| P005 | [캐시](<개인문제풀이/P005. 캐시/README.md>) | [카카오 공채](https://school.programmers.co.kr/learn/courses/30/lessons/17680) · 공개 기출 | 문자열·시뮬레이션 | 실전 기초 | 로컬 검증 통과 · 86점 | 20분 | O(MC) · O(C), C>0・문자열 길이 고정 |
| P006 | [소수 찾기](<개인문제풀이/P006. 소수 찾기/README.md>) | [프로그래머스 42839](https://school.programmers.co.kr/learn/courses/30/lessons/42839) · 일반 공개 연습 | 완전탐색·소수 판별 | 중급 입문 | 복습 통과92점 · 재복습 대상 | 복습20분 | O(L!·(L+√V)) / O(P+L²) |
| P007 | [네트워크](<개인문제풀이/P007. 네트워크/README.md>) | [프로그래머스 43162](https://school.programmers.co.kr/learn/courses/30/lessons/43162) · 일반 공개 연습 | 그래프·BFS | BFS 입문 | 복습1 보류(55점·해설 확인) | 복습1 14분 | 제출 O(N²) · O(N²) |
| P008 | [연결된 방 찾기](<개인문제풀이/P008. 연결된 방 찾기/README.md>) | [공개 연습 참고](https://school.programmers.co.kr/learn/courses/30/lessons/43162) · 창작(기출 아님) | BFS 기본 탐색 | BFS 첫 연습 | 로컬 검증 통과 · 89점 | 20분 | O(V+E) · O(V) |
| P009 | [방 방문 순서](<개인문제풀이/P009. 방 방문 순서/README.md>) | 창작(기출 아님) | BFS·방문 순서 | BFS 첫 연습 | 로컬 검증 통과 · 97점 | 약 10분 | O(V+E) · O(V) |
| P010 | [목표 방까지 최소 이동](<개인문제풀이/P010. 목표 방까지 최소 이동/README.md>) | 창작(기출 아님) | BFS·최단거리 | BFS 기초+ | 로컬 검증 통과 · 93점 | 최초20분・추가수정 미보고 | O(V+E) · O(V) |
| P011 | [모든 방까지의 거리](<개인문제풀이/P011. 모든 방까지의 거리/README.md>) | 창작(기출 아님) | BFS·거리 배열 | BFS 기초 | 로컬 검증 통과 · 98점 | 20분 | O(V+E) · O(V) |
| P012 | [게임 맵 최단거리](<개인문제풀이/P012. 게임 맵 최단거리/README.md>) | [프로그래머스 1844](https://school.programmers.co.kr/learn/courses/30/lessons/1844) · 일반 공개 연습 | 격자 BFS·최단거리 | BFS 기초 응용 | 로컬 검증 통과 · 96점 | 35분 | O(MN) · O(MN) |
| P013 | [DFS로 연결된 방 세기](<개인문제풀이/P013. DFS로 연결된 방 세기/README.md>) | 창작(기출 아님) | 재귀 DFS·방문 표시 | DFS 첫 연습 | 도움 후 수정·통과97점 | 최초15분・추가미보고 | O(V+E) · O(V) |
| P014 | [DFS 방 방문 순서](<개인문제풀이/P014. DFS 방 방문 순서/README.md>) | 창작(기출 아님) | 재귀 DFS·방문 순서 | DFS 기초 | 로컬 검증 통과 · 96점 | 10분 | O(V+E) · O(V) |
| P015 | [연결된 방 그룹 세기](<개인문제풀이/P015. 연결된 방 그룹 세기/README.md>) | [공개 연습 변형](https://school.programmers.co.kr/learn/courses/30/lessons/43162) · 기출 아님 | 재귀 DFS·연결 요소 | DFS 기초+ | 로컬 검증 통과 · 98점 | 10분 | O(V+E) · O(V) |
| P016 | [섬의 개수](<개인문제풀이/P016. 섬의 개수/README.md>) | [공개 연습 참고](https://school.programmers.co.kr/learn/courses/30/lessons/154540) · 창작(기출 아님) | 격자 DFS·연결 요소 | DFS 기초 응용 | 로컬 검증 통과 · 93점 | 30분 | O(NM) · O(NM) |
| P017 | [가장 큰 섬의 넓이](<개인문제풀이/P017. 가장 큰 섬의 넓이/README.md>) | [공개 연습 참고](https://school.programmers.co.kr/learn/courses/30/lessons/154540) · 창작(기출 아님) | 격자 DFS·영역 크기 | DFS 기초 응용+ | 해설 후 수정·통과96점 | 최초40분・추가미보고 | O(NM) · O(NM) |
| P018 | [중복 없이 번호 나열하기](<개인문제풀이/P018. 중복 없이 번호 나열하기/README.md>) | [공개 연습 참고](https://school.programmers.co.kr/learn/courses/30/lessons/42839) · 창작(기출 아님) | 백트래킹·순열 | 백트래킹 입문 | 로컬 검증 통과 · 93점 | 15분 | O(mK) · O(n+m+mK), K=P(n,m) |
| P019 | [오름차순으로 번호 고르기](<개인문제풀이/P019. 오름차순으로 번호 고르기/README.md>) | [공개 연습 참고](https://school.programmers.co.kr/learn/courses/30/lessons/12977) · 창작(기출 아님) | 백트래킹·조합 | 백트래킹 기초 | 수정 후 통과94점 | 30분 | 시간상한 O(nC(n,m-1)+mK) · 공간O(n+m+mK), K=C(n,m) |
| P020 | [합이 목표인 조합](<개인문제풀이/P020. 합이 목표인 조합/README.md>) | [공개 연습 참고](https://school.programmers.co.kr/learn/courses/30/lessons/12977) · 창작(기출 아님) | 백트래킹·조건부 조합 | 백트래킹 기초+ | 로컬 검증 통과 · 97점 | 15분 | O(mK) · O(m+mR), K=C(n,m), R=정답수 |
| P021 | [타겟 넘버](<개인문제풀이/P021. 타겟 넘버/README.md>) | [프로그래머스 43165](https://school.programmers.co.kr/learn/courses/30/lessons/43165) · 일반 공개 연습 | 재귀 DFS·부호 선택 | 기초 응용 | 수정 후 통과94점 | 30분 | O(2^N) · O(N) |
| P022 | [피로도](<개인문제풀이/P022. 피로도/README.md>) | [프로그래머스 87946](https://school.programmers.co.kr/learn/courses/30/lessons/87946) · 일반 공개 연습 | 백트래킹·순서 탐색 | 기초 응용 | 복습1 통과96점 · 재복습 완료97점 | 최초40분 · 복습1 28분 · 재복습18분 | O(N·N!) · O(N) |
| P023 | [영어 끝말잇기](<개인문제풀이/P023. 영어 끝말잇기/README.md>) | [프로그래머스 12981](https://school.programmers.co.kr/learn/courses/30/lessons/12981) · 일반 공개 연습 | 시뮬레이션·문자열·중복 검사 | 시뮬레이션 입문 | HashSet 개선·통과95점 | 15분 | 평균O(WL) · O(W) |
| P024 | [공원 산책](<개인문제풀이/P024. 공원 산책/README.md>) | [프로그래머스 172928](https://school.programmers.co.kr/learn/courses/30/lessons/172928) · 일반 공개 연습 | 시뮬레이션·격자 이동 | 기초 응용 | 통과96점 | 미보고 | O(HW+QD) · O(1) |
| P025 | [크레인 인형뽑기 게임](<개인문제풀이/P025. 크레인 인형뽑기 게임/README.md>) | [프로그래머스 64061](https://school.programmers.co.kr/learn/courses/30/lessons/64061) · 2019 카카오 겨울 인턴십 공개 기출 | 시뮬레이션·격자 상태 변경 | 기초 응용 | 통과98점 | 20분 | O(CN) · O(C) |
| P026 | [숫자의 표현](<개인문제풀이/P026. 숫자의 표현/README.md>) | [프로그래머스 12924](https://school.programmers.co.kr/learn/courses/30/lessons/12924) · 일반 공개 연습 | 투 포인터·연속 구간 합 | 입문 | 통과98점 | 수정10분 | O(n) · O(1) |
| P027 | [연속된 부분 수열의 합](<개인문제풀이/P027. 연속된 부분 수열의 합/README.md>) | [프로그래머스 178870](https://school.programmers.co.kr/learn/courses/30/lessons/178870) · 일반 공개 연습 | 투 포인터·최단 구간 | 기초 응용 | 통과97점 | 25분 | O(N) · O(1) |
| P028 | [구명보트](<개인문제풀이/P028. 구명보트/README.md>) | [프로그래머스 42885](https://school.programmers.co.kr/learn/courses/30/lessons/42885) · 일반 공개 연습 | 정렬·투 포인터·그리디 | 기초 응용 | 통과95점 · 복습 완료95점 | 최초40분 초과 · 복습10분 | O(N log N) · O(N) |
| P029 | [두 수의 합을 0에 가깝게](<개인문제풀이/P029. 두 수의 합을 0에 가깝게/README.md>) | [BOJ2470 참고](https://www.acmicpc.net/problem/2470) · 공개 연습 기반 함수형 변형 | 정렬·투 포인터·최솟값 | 기초 응용 | 통과96점 | 15분 | O(N log N) · O(N)(정렬 포함 최악) |
| P030 | [정렬된 배열에서 값 찾기](<개인문제풀이/P030. 정렬된 배열에서 값 찾기/README.md>) | [개념 참고](https://cp-algorithms.com/num_methods/binary_search.html) · 독립 창작 | 이진 탐색 | 입문 | 수정 통과95점 | 최초30분·추가미보고 | O(log N) · O(log N)(재귀) |
| P031 | [target 이상인 첫 위치](<개인문제풀이/P031. target 이상인 첫 위치/README.md>) | [개념 참고](https://cp-algorithms.com/num_methods/binary_search.html#lower-bound-and-upper-bound) · 독립 창작 | 이진 탐색·경계 탐색 | 기초 응용 | 힌트 후 통과97점 | 30분 | O(log N) · O(log N)(재귀) |
| P032 | [달팽이 숫자](<개인문제풀이/P032. 달팽이 숫자/README.md>) | [SWEA1954](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PobmqAPoDFAUq) · 공개 연습 | 격자·시뮬레이션 | D2 | 통과95점 | 미보고 | O(N²) · O(N²)(배열 포함) |
| P033 | [부분 수열의 합](<개인문제풀이/P033. 부분 수열의 합/README.md>) | [SWEA2817](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV7IzvG6EksDFAXB) · 공개 연습 | 완전탐색·재귀·백트래킹 | D3 | 통과93점 | 25분 | O(2^N) · O(N) |
| P034 | [N-Queen](<개인문제풀이/P034. N-Queen/README.md>) | [SWEA2806](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV7GKs06AU0DFAXB) · 공개 연습 | 백트래킹·충돌 판정 | D3 | 복습 통과95점 | 복습35분 | O(N·N!) / O(N²) |
| P035 | [안전한 룩 배치](<개인문제풀이/P035. 안전한 룩 배치/README.md>) | [SWEA2806 참고](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV7GKs06AU0DFAXB) · 공개 연습 기반 창작 | 백트래킹·열 중복 방지 | N-Queen 전 단계(공식등급없음) | 수정 통과94점 | 미보고 | O(N²·N!) 상한 · O(N²)(판 포함) |
| P036 | [체육복](<개인문제풀이/P036. 체육복/README.md>) | [프로그래머스42862](https://school.programmers.co.kr/learn/courses/30/lessons/42862) · 공개 연습·입출력 변형 | 그리디·인접 자원 배분 | 기초(학습용) | 복습1 통과 95점·보류 해제 | 복습1 20분 | O(n+L+R) · O(n) |
| P037 | [창용 마을 무리의 개수](<개인문제풀이/P037. 창용 마을 무리의 개수/README.md>) | [SWEA7465](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWngfZVa9XwDFAQU) · 공개 연습 | 그래프·연결 관계 | D4 | 수정 통과91점 | 40분 | O(N+M) · O(N+M) |
| P038 | [격자판의 숫자 이어 붙이기](<개인문제풀이/P038. 격자판의 숫자 이어 붙이기/README.md>) | [SWEA2819](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV7I5fgqEogDFAXB) · 공개 연습 | 격자 탐색·재귀·중복 제거 | D4 | 수정 통과98점 | 50분 | O(16·4^6) 상한 · O(U+6) |
| P039 | [어디에 단어가 들어갈 수 있을까](<개인문제풀이/P039. 어디에 단어가 들어갈 수 있을까/README.md>) | [SWEA1979](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PuPq6AaQDFAUq) · 공개 연습 | 2차원 배열·연속 구간 | D2 | 통과97점 | 30분 | O(N²) · O(N²)(판 포함) |
| P040 | [파리 퇴치](<개인문제풀이/P040. 파리 퇴치/README.md>) | [SWEA2001](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PzOCKAigDFAUq) · 공개 연습 | 2차원 배열·부분 영역 합 | D2 | 통과98점 | 미보고 | O(N²+(N-M+1)²M²) · O(N²) |
| P041 | [상호의 배틀필드](<개인문제풀이/P041. 상호의 배틀필드/README.md>) | [SWEA1873](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5LyE7KD2ADFAXc) · 공개 연습 | 격자 시뮬레이션·명령 처리 | D3 | 수정 통과95점 | 최초40분·추가미보고 | O(HW+N·max(H,W)) · O(HW+N) |
| P042 | [원재의 메모리 복구하기](<개인문제풀이/P042. 원재의 메모리 복구하기/README.md>) | [SWEA1289](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV19AcoKI9sCFAZN) · 공개 연습 | 문자열·그리디 | D3 | 통과94점 | 20분 | O(N²) · O(N) |
| P043 | [계단을 오르는 방법](<개인문제풀이/P043. 계단을 오르는 방법/README.md>) | [개념 참고](https://cp-algorithms.com/dynamic_programming/intro-to-dp.html) · 독립 창작 | DP·경우의 수 | 첫 입문 | 통과96점 | 10분 | O(N) · O(N) |
| P044 | [최소 동전 개수](<개인문제풀이/P044. 최소 동전 개수/README.md>) | [개념 참고](https://cp-algorithms.com/dynamic_programming/intro-to-dp.html) · 독립 창작 | DP·최솟값 | 기초 | 복습1 계산식 개선안 검증·해설 확인(초안 77점) | 복습1 15분 | 제출 O(1) · O(1), 출력 버퍼 별도 |
| P045 | [최소 비용으로 도착하기](<개인문제풀이/P045. 최소 비용으로 도착하기/README.md>) | [개념 참고](https://cp-algorithms.com/dynamic_programming/intro-to-dp.html) · 독립 창작 | 2차원 DP·최소 비용 | 기초 | 통과93점 | 20분 | O(NM) · O(NM) |
| P046 | [이웃하지 않게 보상 고르기](<개인문제풀이/P046. 이웃하지 않게 보상 고르기/README.md>) | [개념 참고](https://cp-algorithms.com/dynamic_programming/intro-to-dp.html) · 독립 창작 | 1차원 DP·최댓값 | 기초 | O(N) 개선·통과85점 | 미보고 | O(N) · O(N) |
| P047 | [휴가 계획](<개인문제풀이/P047. 휴가 계획/README.md>) | [AtCoder DP C](https://atcoder.jp/contests/dp/tasks/dp_c?lang=en) · 공개 교육용 대회·입출력 변형 | DP·마지막 선택 상태 | 기초 응용 | 복습1 통과 94점·보류 해제 | 복습1 11분 | O(N) · O(N) |
| P048 | [마을 연결하기](<개인문제풀이/P048. 마을 연결하기/README.md>) | [개념 참고](https://cp-algorithms.com/graph/mst_kruskal_with_dsu.html) · 독립 창작 | MST·Prim | 입문 | 통과 93점 | 15분 | O(E log E) · O(V+E) |
| P049 | [통신망 설치](<개인문제풀이/P049. 통신망 설치/README.md>) | [개념 참고](https://cp-algorithms.com/graph/mst_prim.html) · 독립 창작 | MST·Prim·연결 판정 | 기초 | 통과 94점 | 15분 | O(V+E log(E+1)) · O(V+E) |
| P050 | [예산 안에서 학교 연결하기](<개인문제풀이/P050. 예산 안에서 학교 연결하기/README.md>) | [개념 참고](https://cp-algorithms.com/graph/mst_prim.html) · 독립 창작 | MST·예산 판정 | 기초 | 통과 95점 | 20분 | O(V+E log(E+1)) · O(V+E) |
| P051 | [긴급 보급 상자](<개인문제풀이/P051. 긴급 보급 상자/README.md>) | 독립 창작 · 문제 문서의 난이도 참고 링크 | 백트래킹·부분집합 | 학습용 D3 상당 | 최초 통과 91점·복습1 해설 후 재도전 보류 | 미보고 | O(2^N) · O(N) |
| P052 | [목표 금액 만들기](<개인문제풀이/P052. 목표 금액 만들기/README.md>) | 독립 창작 · 문제 문서의 난이도 참고 링크 | 백트래킹·경우의 수 | 학습용 D3 상당 | 통과 96점 | 15분 | O(2^N) · O(N) |
| P053 | [가장 짧은 배송 구간](<개인문제풀이/P053. 가장 짧은 배송 구간/README.md>) | 독립 창작 · 문제 문서의 난이도 참고 링크 | 투포인터·가변 구간 | 학습용 D3 상당 | 수정 통과 93점 | 1시간 | O(N) · O(N) |
| P054 | [가장 많은 자원이 있는 구역](<개인문제풀이/P054. 가장 많은 자원이 있는 구역/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | DFS·구역 합산 | 학습용 D3 상당 | 수정 통과 95점 | 약13분(주석 기준) | O(HW) · O(HW) |
| P055 | [하루 행사 배정](<개인문제풀이/P055. 하루 행사 배정/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 그리디·구간 선택 | 학습용 D3 상당 | 최초 92점·복습1 통과 94점 | 최초 20분·복습1 12분 | O(N log N) · O(N) |
| P056 | [점검 로봇의 이동 비용](<개인문제풀이/P056. 점검 로봇의 이동 비용/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | DP·최소 비용 | 학습용 D3 상당 | 수정 통과 97점 | 16분 | O(N) · O(N) |
| P057 | [주문에 맞는 상자](<개인문제풀이/P057. 주문에 맞는 상자/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 이진 탐색·경계 탐색 | 학습용 D3 상당 | 수정 통과 94점 | 약30분(주석 기준) | O(N log N+Q log N) · O(N+Q) |
| P058 | [도로 유지비 줄이기](<개인문제풀이/P058. 도로 유지비 줄이기/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | MST·Prim·절약액 | 학습용 D3 상당 | 통과 92점 | 약30분(주석 기준) | O(V+E log(E+1)) · O(V+E) |
| P059 | [공용 프린터 작업 순서](<개인문제풀이/P059. 공용 프린터 작업 순서/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 그리디·정렬·누적 합 | 학습용 D2~D3 상당 | 통과 95점 | 약11분(주석 기준) | O(N log N) · O(N) |
| P060 | [출발지에서 각 마을까지](<개인문제풀이/P060. 출발지에서 각 마을까지/README.md>) | [개념 참고](https://cp-algorithms.com/graph/dijkstra_sparse.html) · 독립 창작 | 다익스트라 | 입문 | 통과 98점 | 25분 | O(N+M log(N+1)) · O(N+M) |
| P061 | [시간 안에 배달하기](<개인문제풀이/P061. 시간 안에 배달하기/README.md>) | [개념 참고](https://cp-algorithms.com/graph/dijkstra.html) · 독립 창작 | 다익스트라 | 기본 응용 | 수정 통과 97점 | 약15분(초기 주석 기준) | O(N+M log(N+1)) · O(N+M) |
| P062 | [연구 기지 통신망](<개인문제풀이/P062. 연구 기지 통신망/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | MST·Prim·기존 연결 활용 | 기초 응용 | 최초 94점·복습1 통과 95점 | 최초 50분·복습1 20분 | O(N+(L+M) log(L+M+1)) · O(N+L+M) |
| P063 | [비상 연락 완료 시각](<개인문제풀이/P063. 비상 연락 완료 시각/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 다익스트라·최대 도착 시각 | 기초 응용 | 최초 94점·복습1 수정 통과 95점 | 최초 10분·복습1 최초 40분·추가 미보고 | O(N+M log(M+1)) · O(N+M) |
| P064 | [보급소를 거쳐 배송하기](<개인문제풀이/P064. 보급소를 거쳐 배송하기/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 다익스트라·필수 경유 | 기초 응용 | 수정 통과 96점 | 30분(초기 풀이·수정시간 미보고) | O(N+M log(N+1)) · O(N+M) |
| P065 | [연구망 품질 높이기](<개인문제풀이/P065. 연구망 품질 높이기/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 최대 신장 트리·Prim | 학습용 D3 상당 | 통과 97점 | 12분 | O(N+M log(M+1)) · O(N+M) |
| P066 | [탐사 차량의 통행료](<개인문제풀이/P066. 탐사 차량의 통행료/README.md>) | 독립 창작 · 문제 문서의 참고 링크 | 격자 다익스트라 | 학습용 D3~D4 상당 | 수정 통과 94점 | 31분(좌표 재수정 추가시간 미보고) | O(HW log(HW+1)) · O(HW) |
| P067 | [파스칼의 삼각형](<개인문제풀이/P067. 파스칼의 삼각형/README.md>) | [SWEA2005](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5P0-h6Ak4DFAUq) · 공개 연습 | 배열·이전 행 활용 | D2 | 복습1 통과 91점·보류 해제 | 복습1 13분 | O(N²) · O(N²) |
| P068 | [가랏! RC카!](<개인문제풀이/P068. 가랏! RC카!/README.md>) | [SWEA1940](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PjMgaALgDFAUq) · 공개 연습 | 시뮬레이션·상태 유지 | D2 | 수정 통과 98점 | 10분(초기 풀이·수정시간 미보고) | O(N) · 보조 O(1) |
| P069 | [모든 마을 사이의 이동 시간](<개인문제풀이/P069. 모든 마을 사이의 이동 시간/README.md>) | [개념 참고](https://cp-algorithms.com/graph/all-pair-shortest-path-floyd-warshall.html) · 독립 창작 | 플로이드–워셜 | 입문 | 통과 98점 | 17분 | O(N³) · O(N²) |
| P070 | [회의 장소 정하기](<개인문제풀이/P070. 회의 장소 정하기/README.md>) | [개념 참고](https://cp-algorithms.com/graph/all-pair-shortest-path-floyd-warshall.html) · 독립 창작 | 플로이드–워셜 | 기본 응용 | 통과 98점 | 15분 | O(N³+M) · O(N²) |
| P071 | [간식 꾸러미](<개인문제풀이/P071. 간식 꾸러미/README.md>) | [개념 참고](https://usaco.guide/silver/two-pointers) · 독립 창작 | 투 포인터 | D2 수준 추정 | 최초 97점·복습1 통과 97점 | 최초 30분·복습1 17분 | O(N) · O(N), 보조 O(1) |
| P072 | [목표 무게의 두 상자](<개인문제풀이/P072. 목표 무게의 두 상자/README.md>) | [개념 참고](https://cses.fi/problemset/task/1640) · 독립 창작 | 투 포인터 | D2 수준 추정 | 도움 후 수정 통과 97점 | 최초 10분·추가 미보고 | O(N) · O(N), 보조 O(1) |
| P073 | [두 개씩 선물 포장](<개인문제풀이/P073. 두 개씩 선물 포장/README.md>) | [개념 참고](https://cses.fi/problemset/task/1090) · 독립 창작 | 투 포인터·그리디 | D2 수준 추정 | 통과 95점 | 5분 | O(N log N) · O(N), 탐색 보조 O(1) |
| P074 | [목표 합의 연속 구간](<개인문제풀이/P074. 목표 합의 연속 구간/README.md>) | [CSES Subarray Sums I](https://cses.fi/problemset/task/1660) · 공개 연습(입출력 변형) | 투 포인터 | D2 수준 추정 | 통과 97점 | 7분 | O(N) · O(N), 보조 O(1) |
| P075 | [중복 없는 재생 구간](<개인문제풀이/P075. 중복 없는 재생 구간/README.md>) | [CSES Playlist](https://cses.fi/problemset/task/1141) · 공개 연습(입출력 변형) | 투 포인터 응용 | D3 수준 추정 | 도움 후 수정 통과 96점 | 최초 20분·추가 미보고 | 평균 O(N) · O(N) |
| P076 | [종류 제한 진열대](<개인문제풀이/P076. 종류 제한 진열대/README.md>) | [개념 참고](https://cses.fi/problemset/task/2428) · 독립 창작 | 투 포인터 응용 | D3 수준 추정 | 복습1 통과 97점·보류 해제 | 복습1 25분 | 평균 O(N) · O(N), Map O(K) |
| P077 | [희망 크기에 맞는 집 배정](<개인문제풀이/P077. 희망 크기에 맞는 집 배정/README.md>) | [CSES Apartments](https://cses.fi/problemset/task/1084) · 공개 연습(입출력 변형) | 투 포인터 응용 | D3 수준 추정 | 복습 통과95점 · 사용자 요청 복습 보류 | 최초20분 · 수정 미확인 | O(N log N+M log M) / O(N+M) |
| P078 | [정확히 고르는 간식](<개인문제풀이/P078. 정확히 고르는 간식/README.md>) | [개념 참고](https://cses.fi/problemset/task/1623) · 독립 창작 | 백트래킹·조합 | D2~D3 수준 추정 | 최초 92점·복습1 통과 96점 | 최초 15분·복습1 15분 | O(2^N) 상한 · O(N) |
| P079 | [막힌 길을 피해 배송하기](<개인문제풀이/P079. 막힌 길을 피해 배송하기/README.md>) | [공개 연습 원문](https://cses.fi/problemset/task/1638) · 공개 연습(입출력 변형) | DP·경로 수 | D2~D3 수준 추정 | 최초 통과92점 · 재복습 완료98점 | 최초31분 · 복습1 21분 · 재복습20분 | O(N²) · O(N²) |
| P080 | [배송 실적이 가장 좋은 구간](<개인문제풀이/P080. 배송 실적이 가장 좋은 구간/README.md>) | [개념 참고](https://cses.fi/problemset/task/1644) · 독립 창작 | 배열·구간 합 | D2 수준 추정 | 통과 97점 | 16분 | O(N) · O(N), 탐색 보조 O(1) |
| P081 | [전광판 대칭 맞추기](<개인문제풀이/P081. 전광판 대칭 맞추기/README.md>) | [LeetCode 3240](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/) · 공개 연습 조건 변형 | 2차원 배열·대칭 | D2 수준 추정 | 힌트 후 통과 96점·복습 재출제 예정 | 미보고 | O(HW) · O(HW), 계산 보조 O(1) |
| P082 | [공동 순위표](<개인문제풀이/P082. 공동 순위표/README.md>) | [AtCoder ABC399 B](https://atcoder.jp/contests/abc399/tasks/abc399_b?lang=en) · 공개 대회 조건 변형 | 배열·집계 | D2 수준 추정 | 통과 96점 | 20분 | O(N log N) · O(N) |
| P083 | [연속 문자 압축](<개인문제풀이/P083. 연속 문자 압축/README.md>) | [LeetCode 443](https://leetcode.com/problems/string-compression/) · 공개 연습 조건 변형 | 문자열 처리 | D2 수준 추정 | 통과 97점 | 10분 | O(S) · O(1) 보조, 입출력 별도 |
| P084 | [가장 붐비는 행사장](<개인문제풀이/P084. 가장 붐비는 행사장/README.md>) | [CSES 1619](https://cses.fi/problemset/task/1619) · 공개 연습 조건 변형 | 정렬·시간 구간 | D3 수준 추정 | 해설 확인·복습 보류 | — | — |
| P085 | [창고 구역별 재고 합계](<개인문제풀이/P085. 창고 구역별 재고 합계/README.md>) | [CSES 1652](https://cses.fi/problemset/task/1652) · 공개 연습 조건 변형 | 격자·구간 합 | D3 수준 추정 | 수정 후 통과 95점·복습 보류 | 최초 17분 · 수정 시간 미기재 | O(HW + Q) · O(HW), 출력 버퍼 별도 |
| P086 | [빈 줄을 접은 전시판](<개인문제풀이/P086. 빈 줄을 접은 전시판/README.md>) | [AtCoder ABC213 C](https://atcoder.jp/contests/abc213/tasks/abc213_c) · 공개 연습 형식 변형 | 좌표 압축 | D3 수준 추정 | 재제출 오답·수정 대기 | 최초 20분 · 수정 시간 미기재 | O(N log N) 기대 · O(N), 출력 버퍼 별도 |
| P087 | [두 개의 숫자열](<개인문제풀이/P087. 두 개의 숫자열/README.md>) | [SWEA 1959](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PpoFaAS4DFAUq) · 공개 연습 | 배열·완전탐색 | D2 | 수정 후 통과 97점·복습 대상 | 최초 18분 · 수정 시간 미기재 | O(NM) · O(N+M), 출력 버퍼 별도 |
| P088 | [초심자의 회문 검사](<개인문제풀이/P088. 초심자의 회문 검사/README.md>) | [SWEA 1989](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PyTLqAf4DFAUq) · 공개 연습 | 문자열 | D2 | 통과 96점 | 4분 | O(L) · O(L), 출력 버퍼 별도 |
| P089 | [패턴 마디의 길이](<개인문제풀이/P089. 패턴 마디의 길이/README.md>) | [SWEA 2007](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5P1kNKAl8DFAUq) · 공개 연습 | 문자열·반복 패턴 | D2 | 수정 후 통과 94점·복습 대상 | 최초 13분 · 수정 시간 미확인 | O(KL) · O(L), 출력 버퍼 별도 |
| P090 | [간단한 소인수분해](<개인문제풀이/P090. 간단한 소인수분해/README.md>) | [SWEA 1945](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5Pl0Q6ANQDFAUq) · 공개 연습 | 정수·소인수분해 | D2 | 통과 96점 | 11분 | O(log N) · O(1), 출력 버퍼 별도 |
| P091 | [수도 요금 경쟁](<개인문제풀이/P091. 수도 요금 경쟁/README.md>) | [SWEA 1284](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV189xUaI8UCFAZN) · 공개 연습 | 조건문·산술 | D2 Attack | 통과 98점 | 8분 | O(1) · O(1), 케이스당 및 출력 버퍼 별도 |
| P092 | [농작물 수확하기](<개인문제풀이/P092. 농작물 수확하기/README.md>) | [SWEA 2805](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV7GLXqKAWYDFAXB) · 공개 연습 | 격자·구간 계산 | D3 | 통과 96점 | 31분 | O(N²) · O(N²), 출력 버퍼 별도 |
| P093 | [View](<개인문제풀이/P093. View/README.md>) | [SWEA 1206](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV134DPqAA8CFAYh) · 공개 연습 | 배열·이웃 비교 | D3 | 수정 후 통과 93점·복습 대상 | 최초 29분 · 수정 시간 미기재 | O(N) · O(N) |
| P094 | [암호생성기](<개인문제풀이/P094. 암호생성기/README.md>) | [SWEA 1225](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14uWl6AF0CFAYD) · 공개 연습 | 비공개 | D3 | SWEA 공식 Pass · 로컬 21개 중 1개 실패 | 15분 | — |
| P095 | [Flatten](<개인문제풀이/P095. Flatten/README.md>) | [SWEA 1208](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV139KOaABgCFAYh) · 공개 연습 | 배열·시뮬레이션 | D3 | 통과 95점 | 17분 | O(DN) · O(N), 출력 버퍼 별도 |
| P096 | [진기의 최고급 붕어빵](<개인문제풀이/P096. 진기의 최고급 붕어빵/README.md>) | [SWEA 1860](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5LsaaqDzYDFAXc) · 공개 연습 | 정렬·시뮬레이션 | D3 | 수정 후 통과 94점·복습 대상 | 최초 25분 · 수정 시간 미확인 | O(N log N + A) · O(N), 출력 버퍼 별도 |
| P097 | [스도쿠 검증](<개인문제풀이/P097. 스도쿠 검증/README.md>) | [SWEA 1974](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5Psz16AYEDFAUq) · 공개 연습 | 배열·집합 | D2 | 수정 후 통과 95점·복습 대상 | 최초 19분 · 수정 시간 미기재 | O(1) · O(1), 케이스당 및 출력 버퍼 별도 |
| P098 | [숫자 배열 회전](<개인문제풀이/P098. 숫자 배열 회전/README.md>) | [SWEA 1961](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5Pq-OKAVYDFAUq) · 공개 연습 | 2차원 배열·회전 | D2 | 통과 94점 | 27분 | O(N²) · O(N²), 출력 버퍼 별도 |
| P099 | [시각 덧셈](<개인문제풀이/P099. 시각 덧셈/README.md>) | [SWEA 1976](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PttaaAZIDFAUq) · 공개 연습 | 산술·나머지 | D2 | 통과 96점 | 11분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P100 | [날짜 계산기](<개인문제풀이/P100. 날짜 계산기/README.md>) | [SWEA 1948](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PnnU6AOsDFAUq) · 공개 연습 | 배열·날짜 계산 | D2 | 통과 97점 | 11분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P101 | [햄버거 다이어트](<개인문제풀이/P101. 햄버거 다이어트/README.md>) | [SWEA 5215](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWT-lPB6dHUDFAVT) · 공개 연습 | 백트래킹 | D3 | 통과 97점 | 17분 | O(2^N) · O(N), 출력 버퍼 별도 |
| P102 | [Sum](<개인문제풀이/P102. Sum/README.md>) | [SWEA 1209](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV13_BWKACUCFAYh) · 공개 연습 | 비공개 | D3 | 로컬 110개 중 5개 실패 · 수정 대기 | 미확인 | — |
| P103 | [회문1](<개인문제풀이/P103. 회문1/README.md>) | [SWEA 1215](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14QpAaAAwCFAYi) · 공개 연습 | 문자열·격자 | D3 | 수정 후 통과 94점·복습 대상 | 최초 35분 · 수정 시간 미기재 | 케이스당 O(1) · O(1) |
| P104 | [Magnetic](<개인문제풀이/P104. Magnetic/README.md>) | [SWEA 1220](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV15FZuqAL4CFAYD) · 공개 연습 | 비공개 | D3 | 미제출 보류 | — | — |
| P105 | [중간 평균값 구하기](<개인문제풀이/P105. 중간 평균값 구하기/README.md>) | [SWEA 1984](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5Pw_-KAdcDFAUq) · 공개 연습 | 비공개 | D2 | 사용자 기준 완료 · SWEA 공식 채점 미확인 | 10분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P106 | [지그재그 숫자](<개인문제풀이/P106. 지그재그 숫자/README.md>) | [SWEA 1986](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PxmBqAe8DFAUq) · 공개 연습 | 반복문·누적 | D2 | 통과 95점 | 5분 | 케이스당 O(N) · O(1), 출력 버퍼 별도 |
| P107 | [조교의 성적 매기기](<개인문제풀이/P107. 조교의 성적 매기기/README.md>) | [SWEA 1983](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PwGK6AcIDFAUq) · 공개 연습 | 정렬·순위 | D2 | 통과 96점 | 33분 | O(N log N) · O(N), 출력 버퍼 별도 |
| P108 | [최빈수 구하기](<개인문제풀이/P108. 최빈수 구하기/README.md>) | [SWEA 1204](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV13zo1KAAACFAYh) · 공개 연습 | 배열·빈도 집계 | D2 | 통과 96점 | 7분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P109 | [간단한 압축 풀기](<개인문제풀이/P109. 간단한 압축 풀기/README.md>) | [SWEA 1946](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PmkDKAOMDFAUq) · 공개 연습 | 문자열·출력 형식 | D2 | 통과 96점 | 15분 | 케이스당 O(L) · 보조 O(1), 출력 버퍼 별도 |
| P110 | [String](<개인문제풀이/P110. String/README.md>) | [SWEA 1213](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14P0c6AAUCFAYi) · 공개 연습 | 문자열 탐색 | D3 | 수정 후 통과 89점·복습 대상 | 최초 10분 · 수정 시간 미확인 | 최악 O(L²) · O(L), 케이스당 |
| P111 | [비밀번호](<개인문제풀이/P111. 비밀번호/README.md>) | [SWEA 1234](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14_DEKAJcCFAYD) · 공개 연습 | 문자열·스택 | D3 | 통과 88점·해설 후 복습 대상 | 20분 | 제출 O(N²) · O(N), 개선 O(N) · O(N) |
| P112 | [퍼펙트 셔플](<개인문제풀이/P112. 퍼펙트 셔플/README.md>) | [SWEA 3499](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWGsRbk6AQIDFAVW) · 공개 연습 | 배열·교차 순회 | D3 | 로컬 통과 94점 | 13분 | 케이스당 O(N) · O(N), 이름 길이 상한 및 출력 버퍼 별도 |
| P113 | [길찾기](<개인문제풀이/P113. 길찾기/README.md>) | [SWEA 1219](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14geLqABQCFAYD) · 공개 연습 | BFS | D4 | 수정 후 통과 91점·복습 대상 | 최초 20분 · 수정 시간 미확인 | O(V+E) · O(V+E) |
| P114 | [미로1](<개인문제풀이/P114. 미로1/README.md>) | [SWEA 1226](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14vXUqAGMCFAYD) · 공개 연습 | 격자 BFS | D4 | 로컬 통과 94점 | 15분 | 일반화 O(H×W) · O(H×W) |
| P115 | [장훈이의 높은 선반](<개인문제풀이/P115. 장훈이의 높은 선반/README.md>) | [SWEA 1486](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV2b7Yf6ABcBBASw) · 공개 연습 | 백트래킹 | D4 | 로컬 통과 96점 | 22분 | O(2^N) · O(N), 출력 버퍼 별도 |
| P116 | [쇠막대기 자르기](<개인문제풀이/P116. 쇠막대기 자르기/README.md>) | [SWEA 5432](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWVl47b6DGMDFAXm) · 공개 연습 | 스택 | D4 | 수정 후 통과 90점·복습 대상 | 최초 20분 · 수정 시간 미확인 | O(L) · O(L), 출력 버퍼 별도 |
| P117 | [백만 장자 프로젝트](<개인문제풀이/P117. 백만 장자 프로젝트/README.md>) | [SWEA 1859](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5LrsUaDxcDFAXc) · 공개 연습 | 그리디 | D2 | 수정 후 통과 94점·복습 대상 | 수정 완료까지 33분 | O(N) · O(N), 탐색 보조 O(1) |
| P118 | [숫자를 정렬하자](<개인문제풀이/P118. 숫자를 정렬하자/README.md>) | [SWEA 1966](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PrmyKAWEDFAUq) · 공개 연습 | 배열·정렬 | D2 | 로컬 통과 97점 | 2분 | O(N log N) · O(N), 출력 버퍼 별도 |
| P119 | [간단한 369게임](<개인문제풀이/P119. 간단한 369게임/README.md>) | [SWEA 1926](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PTeo6AHUDFAUq) · 공개 연습 | 문자열·자릿수 검사 | D2 | 로컬 통과 96점 | 10분 | 자릿수 상한 적용 O(N) · O(N), 일반화 O(N log N) · O(N log N) |
| P120 | [쉬운 거스름돈](<개인문제풀이/P120. 쉬운 거스름돈/README.md>) | [SWEA 1970](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PsIl6AXIDFAUq) · 공개 연습 | 그리디 | D2 | 로컬 통과 96점 | 5분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P121 | [새로운 불면증 치료법](<개인문제풀이/P121. 새로운 불면증 치료법/README.md>) | [SWEA 1288](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV18_yw6I9MCFAZN) · 공개 연습 | 자릿수·집합 | D2 | 로컬 통과 94점 | 18분 | O(K log(NK)) · O(1), 출력 버퍼 별도 |
| P122 | [문자열의 거울상](<개인문제풀이/P122. 문자열의 거울상/README.md>) | [SWEA 10804](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AXTC0x16D8EDFASe) · 공개 연습 | 문자열 | D3 | 로컬 통과 96점 | 2분 | O(L) · O(L), 입력·결과 포함 |
| P123 | [직사각형 길이 찾기](<개인문제풀이/P123. 직사각형 길이 찾기/README.md>) | [SWEA 3456](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWFPmsqqALwDFAV0) · 공개 연습 | 빈도·조건 비교 | D3 | 로컬 통과 96점 | 5분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P124 | [최대 성적표 만들기](<개인문제풀이/P124. 최대 성적표 만들기/README.md>) | [SWEA 4466](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWOUfCJ6qVMDFAWg) · 공개 연습 | 정렬·그리디 | D3 | 로컬 통과 97점 | 5분 | O(N log N) · O(N), 출력 버퍼 별도 |
| P125 | [괄호 짝짓기](<개인문제풀이/P125. 괄호 짝짓기/README.md>) | [SWEA 1218](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14eWb6AAkCFAYD) · 공개 연습 | 스택 | D4 | 로컬 통과 97점 | 18분 | O(L) · O(L), 케이스당 |
| P126 | [사칙연산 유효성 검사](<개인문제풀이/P126. 사칙연산 유효성 검사/README.md>) | [SWEA 1233](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV141176AIwCFAYD) · 공개 연습 | 트리·입력 파싱 | D4 | 수정 후 통과 94점·복습 대상 | 최초 23분 · 수정 시간 미확인 | O(N) · O(N) |
| P127 | [Base64 Decoder](<개인문제풀이/P127. Base64 Decoder/README.md>) | [SWEA 1928](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV5PR4DKAG0DFAUq) · 공개 연습 | 문자열·비트 연산 | D2 | 최초 통과 95점·복습 보류 | 23분 | O(L) · O(L) |
| P128 | [파리퇴치3](<개인문제풀이/P128. 파리퇴치3/README.md>) | [SWEA 12712](https://swexpertacademy.com/main/code/userProblem/userProblemList.do?orderBy=INQUERY_COUNT&pageIndex=1&pageSize=30&problemTitle=&select-1=) · 공개 사용자 문제 | 격자·방향 탐색 | D2 | 최초 통과 96점 | 30분 | O(N²M) · O(N²), 탐색 보조 O(1) |
| P129 | [풍선팡](<개인문제풀이/P129. 풍선팡/README.md>) | [SWEA 9490](https://swexpertacademy.com/main/code/userProblem/userProblemList.do?orderBy=INQUERY_COUNT&pageIndex=1&pageSize=30&problemTitle=&select-1=) · 공개 사용자 문제 | 격자·방향 탐색 | D2 | 최초 통과 97점 | 15분 | O(NM), 일반화 O(NMA) · O(NM), 탐색 보조 O(1) |
| P130 | [최장 경로](<개인문제풀이/P130. 최장 경로/README.md>) | [SWEA 2814](https://swexpertacademy.com/main/code/problem/problemList.do?orderBy=INQUERY_COUNT&pageIndex=6&pageSize=20) · 공개 연습 | 비공개 | D3 | 해설 확인·복습 대기 | — | — |
| P131 | [암호문1](<개인문제풀이/P131. 암호문1/README.md>) | [SWEA 1228](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV15MkhqAL4CFAYD) · 공개 연습 | 연결 리스트·삽입 | D3 | 최초 통과 94점 | 10분 | O(N+M+S(N+S)) · O(N+S) |
| P132 | [거듭 제곱](<개인문제풀이/P132. 거듭 제곱/README.md>) | [SWEA 1217](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV14dUIaAAUCFAYD) · 공개 연습 | 재귀 조건 공개 | D3 | 정답 처리(사용자 요청)·복습 대상 | 미확정 | O(M) · O(M), 재귀 스택 |
| P133 | [제곱 팰린드롬 수](<개인문제풀이/P133. 제곱 팰린드롬 수/README.md>) | [SWEA 10570](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AXO72aaqPrcDFAXS) · 공개 연습 | 완전탐색·회문 | D3 | 최초 통과 94점 | 13분 | O(B−A+1) · O(1), 자릿수 제한 적용 및 출력 버퍼 제외 |
| P134 | [외로운 문자](<개인문제풀이/P134. 외로운 문자/README.md>) | [SWEA 10912](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AXVJuEvqLAADFASe&categoryId=AXVJuEvqLAADFASe&categoryType=CODE) · 공개 연습 | 문자열·빈도 | D3 | 최초 통과 92점 | 19분 | 제출 O(L²) · O(L), 개선 O(L) · O(1), 출력 버퍼 제외 |
| P135 | [중위순회](<개인문제풀이/P135. 중위순회/README.md>) | [SWEA 1231](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV140YnqAIECFAYD) · 공개 연습 | 이진 트리 순회 | D4 | 최초 통과 92점 | 25분 | O(N log N) · O(N), 출력 버퍼 제외 |
| P137 | [장애물 경주 난이도](<개인문제풀이/P137. 장애물 경주 난이도/README.md>) | [SWEA 6730](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWefy5x65PoDFAUh) · 공개 연습 | 배열 순회 | D3 | 로컬 통과 | 7분 | O(N) · O(N) |
| P138 | [조별과제](<개인문제풀이/P138. 조별과제/README.md>) | [SWEA 13218](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AXzjvCCq-PwDFASs&categoryId=AXzjvCCq-PwDFASs&categoryType=CODE) · 공개 연습 | 정수 나눗셈 | D3 | 로컬 통과 99점 | 3분 | 케이스당 O(1) · O(1), 출력 버퍼 별도 |
| P139 | [소득 불균형](<개인문제풀이/P139. 소득 불균형/README.md>) | [SWEA 10505](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AXNP4CvauaMDFAXS&categoryId=AXNP4CvauaMDFAXS&categoryType=CODE) · 공개 연습 | 배열 순회·집계 | D3 | 로컬 통과 98점 | 5분 | O(N) · O(N), 출력 버퍼 별도 |
| P140 | [Contact](<개인문제풀이/P140. Contact/README.md>) | [SWEA 1238](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AV15B1cKAKwCFAYD&categoryId=AV15B1cKAKwCFAYD&categoryType=CODE) · 공개 연습 | BFS | D4 | 로컬 통과 95점 | 20분 | O(N+M) · O(N+M) |
| P142 | [러시아 국기 같은 깃발](<개인문제풀이/P142. 러시아 국기 같은 깃발/README.md>) | [SWEA 4613](https://swexpertacademy.com/main/code/problem/problemDetail.do?contestProbId=AWQl9TIK8qoDFAXj&categoryId=AWQl9TIK8qoDFAXj&categoryType=CODE) · 공개 연습 | DP · 행별 최소 비용 | D4 | 복습 통과97점 · 재복습 대상 | 최초35분 · 복습25분 | O(NM) · O(M) |
| P143 | [창고 점검 로봇](<개인문제풀이/P143. 창고 점검 로봇/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 격자 시뮬레이션 | D2~D3 추정 | 수정 후 로컬 통과 97점 · 복습 대상 | 최초 22분 | O(HW+L) · O(HW+L) |
| P144 | [배송량 조회](<개인문제풀이/P144. 배송량 조회/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 누적합 | D3 추정 | 로컬 통과 95점 | 14분 | O(N+Q) · O(N+Q) |
| P145 | [물품 보관함 배정](<개인문제풀이/P145. 물품 보관함 배정/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 시뮬레이션·정렬 | D2~D3 추정 | 수정 후 로컬 통과 92점 · 복습 대상 | 최초 41분 | O(N log N+Q log Q+NQ) · O(N+Q) |
| P146 | [집중 생산 구간](<개인문제풀이/P146. 집중 생산 구간/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 투 포인터 | D3 추정 | 수정 후 로컬 통과 94점 · 복습 대상 | 최초 15분 · 수정 포함 25분 | O(N) · O(N) |
| P147 | [상자 정리 장치](<개인문제풀이/P147. 상자 정리 장치/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 격자 시뮬레이션 | D3 추정 | 복습 완료 · 수정 후 로컬 통과 95점 · 모의 일시 중지 | 최초 35분 · 수정 시간 미확인 | O((Q+H)HW) · O(HW) |
| P148 | [열람실 단체 예약](<개인문제풀이/P148. 열람실 단체 예약/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 시뮬레이션 | D2~D3 추정 | 복습 완료 · 로컬 통과 96점 | 복습 26분 | O(NQ) · O(N) |
| P150 | [셔틀 탑승 기록](<개인문제풀이/P150. 셔틀 탑승 기록/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 시뮬레이션 | D3 추정 | 복습 완료 · 로컬 통과 95점 | 복습 30분 | O(N+M) · O(N+M) |
| P151 | [목표 전력 차이](<개인문제풀이/P151. 목표 전력 차이/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 누적합·해시 | D3 상단 추정 | 통과98점 · 재복습 완료97점 | 최초16분 · 재복습15분 | 평균 O(N) · O(N) |
| P152 | [집중 학습 기간](<개인문제풀이/P152. 집중 학습 기간/README.md>) | 독립 창작 · 2026-11-19 | 투 포인터 | D2~D3 추정 | 로컬 통과 96점 | 미확인 | O(N) · O(N) |
| P153 | [연속 3일 학습 기록](<개인문제풀이/P153. 연속 3일 학습 기록/README.md>) | 독립 창작 · 2026-11-19 | 투 포인터 | D2 추정 | 로컬 통과 96점 | 5분 | O(N) · O(N) |
| P155 | [창고 운반 로봇](<개인문제풀이/P155. 창고 운반 로봇/README.md>) | [SSAFY 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 격자 시뮬레이션 | D2~D3 추정 | 로컬 통과 96점 | 31분 | O(HW+QD) · O(HW+Q) |
| P156 | [전 품목 점검 기간](<개인문제풀이/P156. 전 품목 점검 기간/README.md>) | [SSAFY 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 투 포인터·빈도 집계 | D3 추정 | 로컬 통과 95점 | 미확인 | 평균 O(N) · O(N+K) |
| P158 | [안정 온도 구간](<개인문제풀이/P158. 안정 온도 구간/README.md>) | [SSAFY 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 투 포인터·빈도 집계 | D3 추정 | 복습 완료 · 로컬 통과 98점 | 8분 | O(N) · O(N) |
| P159 | [건물 전력망 연결](<개인문제풀이/P159. 건물 전력망 연결/README.md>) | 독립 창작 · 2026-11-20 | MST | 입문 | 로컬 통과 96점 | 7분 | O(N+M log(M+1)) · O(N+M) |
| P160 | [물류센터 배송 시간](<개인문제풀이/P160. 물류센터 배송 시간/README.md>) | 독립 창작 · 2026-11-20 | 다익스트라 | 입문 | 수정 후 로컬 통과 95점 · 복습 대상 | 최초 13분 · 수정 시간 미확인 | O(N+M log(M+1)) · O(N+M) |
| P161 | [도시 간 최소 이동 시간](<개인문제풀이/P161. 도시 간 최소 이동 시간/README.md>) | 독립 창작 · 2026-11-20 | 플로이드–워셜 | 입문 | 수정 후 로컬 통과 95점 · 복습 대상 | 주석 35분 · 실제 미확인 | O(M+N³) · O(N²) |
| P163 | [균형 잡힌 팀](<개인문제풀이/P163. 균형 잡힌 팀/README.md>) | [SSAFY 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 정렬·고정 구간 | D3 추정 | 로컬 통과 96점 | 10분 | O(N log N) · O(N) |
| P166 | [먼지 청소 장치](<개인문제풀이/P166. 먼지 청소 장치/README.md>) | 독립 창작 · 2026-11-21 · SSAFY 대비 | 시뮬레이션 | D3 추정 | 통과 · 98점 | 24분 | O(DHW) / O(HW) |
| P167 | [땅따먹기](<개인문제풀이/P167. 땅따먹기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12913) · 2026-11-22 확인 | DP · 행별 최댓값 | D3 추정 | 통과 · 96점 | 15분 | O(N) / O(N) |
| P154 | [예산 범위의 연속 구매](<개인문제풀이/P154. 예산 범위의 연속 구매/README.md>) | 독립 창작 · 2026-11-19 | 투 포인터 | D3 상단~D4 초입 추정 | 통과98점 · 복습 완료 · 재복습 대상 | 최초10분 · 수정 미확인 | O(N) / O(N) |
| P149 | [합포장 주문 쌍](<개인문제풀이/P149. 합포장 주문 쌍/README.md>) | [SSAFY 17기 공식 안내](https://www.ssafy.com/ksp/servlet/swp.board.controller.SwpBoardServlet?p_menu_cd=&p_pageno=&p_process=select-board-view&p_seq=194&p_tabseq=226504) 참고 · 독립 창작 | 쌍 세기 | D3 추정 | 통과94점 · 복습 완료 · 재복습 대상 | 최초7분 · 복습15분+수정 미확인 | O(N log N) · O(N) |
| P168 | [큰 수 만들기](<개인문제풀이/P168. 큰 수 만들기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42883) · 2026-12-14 재확인 | 그리디 · 스택 | D3~D4 비공식 추정 | 재복습 통과96점 · 재복습 대상(이전97점 유지) | 최초20분 · 복습12분 · 재복습15분 | O(L) / O(L) |
| P169 | [배달](<개인문제풀이/P169. 배달/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12978) · 2026-11-24 확인 | 다익스트라 | D3~D4 추정 | 수정 통과95점 · 재복습 대상 | 최초20분 · 수정 미확인 | O(N+M log(M+1)) / O(N+M) |
| P170 | [섬 연결하기](<개인문제풀이/P170. 섬 연결하기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42861) · 2026-11-24 확인 | MST · 프림 | D3~D4 추정 | 통과96점 | 10분 | O(N+M log(M+1)) / O(N+M) |
| P171 | [다리를 지나는 트럭](<개인문제풀이/P171. 다리를 지나는 트럭/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42583) · 2026-11-27 확인 | 큐 · 시뮬레이션 | D3 추정 | 통과96점 | 30분 | O(LN) / O(min(N,L)) |
| P172 | [기능개발](<개인문제풀이/P172. 기능개발/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42586) · 2026-11-27 확인 | 완료일 계산 · 순차 집계 | D2~D3 추정 | 통과95점 | 15분 | O(N) / O(N) |
| P174 | [더 맵게](<개인문제풀이/P174. 더 맵게/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42626) · 2026-12-14 재확인 | 우선순위 큐 | D3 비공식 추정 | 수정 후 통과97점 · 재복습 대상 | 복습13분+수정 미기록 | O(N log N) / O(N) |
| P176 | [제일 작은 수 제거하기](<개인문제풀이/P176. 제일 작은 수 제거하기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12935) · 2026-11-30 확인 | 배열 · 최솟값 탐색 | 기초 · 손풀기 | 통과100점 | 8분 | O(N) / O(N), 보조 O(1) |
| P177 | [나누어 떨어지는 숫자 배열](<개인문제풀이/P177. 나누어 떨어지는 숫자 배열/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12910) · 2026-11-30 확인 | 배열 · 필터링 · 정렬 | 기초 · 손풀기 | 통과97점 | 5분 | O(N+M log(M+1)) / O(M) |
| P178 | [두 개 뽑아서 더하기](<개인문제풀이/P178. 두 개 뽑아서 더하기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/68644) · 2026-11-30 확인 | 쌍 탐색 · 집합 · 정렬 | 기초 응용 | 통과97점 | 5분 | O(N²+U log(U+1)) / O(U), U≤201 |
| P179 | [모의고사](<개인문제풀이/P179. 모의고사/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42840) · 2026-11-30 확인 | 반복 패턴 · 집계 | 기초 응용 | 통과99점 | 10분 | O(N) / O(1) 추가 |
| P180 | [문자열 내 마음대로 정렬하기](<개인문제풀이/P180. 문자열 내 마음대로 정렬하기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12915) · 2026-11-30 확인 | 정렬 · 복합 비교 기준 | 기초 응용 | 통과97점 | 15분 | O(N log N·L) / O(N) |
| P181 | [숫자 문자열과 영단어](<개인문제풀이/P181. 숫자 문자열과 영단어/README.md>) | [프로그래머스 공개 문제](https://school.programmers.co.kr/learn/courses/30/lessons/81301) · 2026-11-30 확인 | 문자열 · 순차 해석 | 기초 응용 | 통과92점 | 10분 | O(L²) / O(L) |
| P182 | [괄호 회전하기](<개인문제풀이/P182. 괄호 회전하기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/76502) · 2026-12-01 확인 | 스택 · 회전 탐색 | 기초 응용~중급 입문 | 통과98점 | 15분 | O(L²) / O(L) |
| P184 | [연속 부분 수열 합의 개수](<개인문제풀이/P184. 연속 부분 수열 합의 개수/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/131701) · 2026-12-01 확인 | 원형 구간 탐색 · 집합 | 기초 응용~중급 입문 | 통과87점 · 효율 개선 권장 | 10분 | O(N³) / O(U) |
| P185 | [약수의 합](<개인문제풀이/P185. 약수의 합/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12928) · 2026-12-02 확인 | 약수 쌍 · 반복문 | 기초 · 손풀기 | 통과97점 | 5분 | O(√N) / O(1) |
| P186 | [소수 만들기](<개인문제풀이/P186. 소수 만들기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12977) · 2026-12-02 확인 | 조합 · 소수 판별 | 기초 응용 | 통과96점 | 10분 | O(N³√S) / O(1) 추가 |
| P187 | [카펫](<개인문제풀이/P187. 카펫/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/42842) · 2026-12-02 확인 | 수치 관계 · 후보 탐색 | 기초 응용 | 통과96점 | 10분 | O(B) / O(1) |
| P188 | [하샤드 수](<개인문제풀이/P188. 하샤드 수/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12947) · 2026-12-03 확인 | 자릿수 연산 | 기초 · 손풀기 | 통과99점 | 5분 | O(D) / O(1) |
| P189 | [예산](<개인문제풀이/P189. 예산/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12982) · 2026-12-03 확인 | 정렬 · 그리디 | 기초 응용 | 통과96점 | 5분 | O(N log N) / O(N) |
| P191 | [가운데 글자 가져오기](<개인문제풀이/P191. 가운데 글자 가져오기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12903) · 2026-12-04 확인 | 문자열 · 인덱스 | 기초 · 손풀기 | 통과99점 | 2분 | O(1) / O(1) |
| P192 | [시저 암호](<개인문제풀이/P192. 시저 암호/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12926) · 2026-12-04 확인 | 문자열 · 구현 | 기초 응용 | 통과 · 97점 | 10분 | O(L) / O(L) |
| P193 | [크기가 작은 부분문자열](<개인문제풀이/P193. 크기가 작은 부분문자열/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/147355) · 2026-12-04 확인 | 문자열 · 완전탐색 | 기초 응용 | 통과 · 99점 | 5분 | O(NM) / O(M), M≤18이면 O(N) / O(1) |
| P194 | [문자열 내 p와 y의 개수](<개인문제풀이/P194. 문자열 내 p와 y의 개수/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12916) · 2026-12-05 확인 | 문자열 · 집계 | 기초 · 손풀기 | 통과 · 100점 | 5분 | O(L) / O(1) |
| P195 | [문자열 다루기 기본](<개인문제풀이/P195. 문자열 다루기 기본/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12918) · 2026-12-05 확인 | 문자열 · 조건 검사 | 기초+ | 통과 · 100점 | 5분 | O(L) 상한·최악 O(1) / O(1) |
| P196 | [최소직사각형](<개인문제풀이/P196. 최소직사각형/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/86491) · 2026-12-05 확인 | 그리디 · 최댓값 집계 | 기초 응용 | 통과 · 96점 | 10분 | O(N) / O(1) 추가 |
| P197 | [핸드폰 번호 가리기](<개인문제풀이/P197. 핸드폰 번호 가리기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/12948) · 2026-12-08 확인 | 문자열 · 치환 | 기초 · 손풀기 | 통과 · 97점 | 1분 미만 추정 | O(L) / O(L) |
| P198 | [가장 가까운 같은 글자](<개인문제풀이/P198. 가장 가까운 같은 글자/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/142086) · 2026-12-08 확인 | 문자열 · 위치 집계 | 기초 응용 | 통과 · 99점 | 5분 | O(N) / O(N), 보조 O(1) |
| P199 | [과일 장수](<개인문제풀이/P199. 과일 장수/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/135808) · 2026-12-08 확인 | 그리디 · 정렬 | 기초 응용+ | 통과 · 97점 | 10분 | O(N log N) / O(N) 최악 |
| P200 | [명예의 전당 (1)](<개인문제풀이/P200. 명예의 전당 (1)/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/138477) · 2026-12-08 확인 | 우선순위 큐 · 상위 k개 유지 | 기초 응용+ | 통과 · 97점 | 10분 | O(N log(min(k,N)+1)) / O(N), 보조 O(min(k,N)) |
| P201 | [부족한 금액 계산하기](<개인문제풀이/P201. 부족한 금액 계산하기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/82612) · 2026-12-14 확인 | 반복문 · 누적합 | 기초 · 손풀기 | 통과 · 99점 | 2분 | O(count) / O(1) |
| P190 | [귤 고르기](<개인문제풀이/P190. 귤 고르기/README.md>) | [프로그래머스 공개 연습](https://school.programmers.co.kr/learn/courses/30/lessons/138476) · 2026-12-14 재확인 | 해시 · 그리디 · 정렬 | 기초 응용~중급 입문 | 복습 통과97점 · 재복습 대상 | 최초15분 · 복습5분 | 평균 O(N+U log(U+1)) / O(U) |

현재 77문제 통과했다. P046은 Java21에서10,140계산입력및실제main4케이스 검증을 통과했다. P045는 Java21에서792케이스 표준입출력 검증을 통과했다. P043은 Java21에서180케이스 표준입출력 검증을 통과했다. P042는 Java21에서2,246케이스 표준입출력 검증을 통과했다. P041은 Java21에서502케이스 표준입출력 검증을 통과했다. P040은 Java21에서1,072케이스 표준입출력 검증을 통과했다. P039는 Java21에서8,036입력과별도표준입출력4케이스 검증을 통과했다. P038은 Java21에서112테스트케이스 표준입출력 검증을 통과했다. P037은 Java21에서34,869그래프와별도표준입출력5케이스 검증을 통과했다. P035는 Java21에서1,531판과표준입출력3케이스 검증을 통과했다. P033은 Java21에서20,141입력과별도표준입출력3케이스 검증을 통과했다. P032는 Java21에서120개 테스트케이스 표준입출력 검증을 통과했다. P031은 Java21에서80,911개 입력 검증을 통과했다. P030은 Java21에서208,359개 입력 검증을 통과했다. P029는 Java21에서7,089개 입력 검증을 통과했다. P028은 Java21에서9,151개 입력 검증을 통과했다. P027은 Java21에서16,375개 입력 검증을 통과했다. P026은 Java21 전 입력10,000개 검증을 통과했다. P025는 Java21에서154,878개 입력 검증을 통과했다. P024는 Java21에서 40,173개 입력 검증을 통과했다. P023은Java21의26,494입력반복호출검증을통과했다. P021은최대입력포함4,563사례의반복호출검증을통과했다. P020은전체입력범위의반복호출검증을통과했다. P019는전입력범위반복호출검증을통과했다. P018은 전입력범위와반복호출검증을통과했다. P017은 해설 후 수정해 75,956개 지도 반복호출 검증을 통과했다. P016은 Java21에서 75,957개 지도의 반복호출 검증을 통과했다. P015는 Java21에서 34,870개 입력의 반복호출 검증을 통과했다. P014는 Java21 반복호출 검증을 통과했다. P013은 도움 후 수정안을 검증해 통과했으며 동일·새 인스턴스 재호출을 포함했다. P012는 Java21에서 2,860개 지도를 실제 검증해 통과했다. P011은 Java21에서 10,784개 시작점 사례를 실행해 통과했다. P010은 Java21에서 69,832개 시작·목표 조합을 실행해 통과했다. P009는 Java21에서 6,406개 테스트를 실행해 통과했다. P008은 Java 21에서 총 2,102개 테스트를 실행해 통과했다. P005는 Java 21에서 2,012개 테스트를 실제 실행해 통과했다. P004는 Java 21에서 2,008개 테스트를 실제 실행해 통과했다. P002는 Java 21에서 1,009개 테스트(길이 100만 2개, 고정 시드 무작위 1,000개 포함)를 실제 실행해 통과했다. P001은 Java 21에서 9개 테스트를 실제 실행해 통과했으며 외부 채점기는 실행하지 않았다. 기존 `src/main/java/Solution.java`는 출처·평가 미확인 사용자 작업으로 보존한다. 통과한 풀이와 문제 설명은 `개인문제풀이/P번호. 제목/`에 저장한다. 테스트는 실행 결과만 학습 로그에 기록하고 `Check.java`는 커밋하지 않는다. 기존 BaekjoonHub 기록은 보존한다.

- [학습 로그](LEARNING_LOG.md)
- 출처 확인일: 2026-10-15. P001의 특정 시험 출제 연도는 확인되지 않았다.
- Git: 로컬 master는 초기 커밋 없는 별도 작업 상태다. 원격 main의 기존 BaekjoonHub 이력을 보존하기 위해 `/tmp/algorithm-study-publish-20261015` 체크아웃에서 학습 기록을 반영한다. 원격: https://github.com/king-junho/algorithm-study.git . 푸시 결과는 채팅에서 보고한다.

## 제출과 평가

코드와 함께 풀이 설명, 시간·공간 복잡도, 실제 풀이 시간을 제출한다. 사용자 최신 요청에 따라 직접 테스트·예상값·실행 여부 제출은 요구하지 않는다. 채점 배점은 정확성 40 / 효율성 20 / 코드 품질 15 / 테스트·경계 조건 15 / 설명·면접 대응 10이다. 학습 통과 기준은 정확성 만점 및 총점 80점 이상이며 외부 채점기 결과와 구분한다.

5문제 통과마다 반복 실수와 개선 여부를 확인한다. P001에서 조건 해석과 상수 복잡도는 확인했다. 경계값 테스트와 실행 여부 보고를 다음 제출에서 보완한다. P002도 통과하여 다음에는 정렬과 인덱스 해석을 확인한다. 테스트 예상 결과·실행 여부와 복잡도 근거를 두 제출에서 반복 누락했다.

## 폴더와 대비 분류

- `백준/등급/문제/`: 기존 BaekjoonHub 기록 유지
- `프로그래머스/레벨/문제/`: 기존 BaekjoonHub 자동 업로드 기록 유지
- `개인문제풀이/P번호. 제목/`: 이 학습에서 다룬 문제 설명과 통과 Java 풀이. 출처·난이도·유형은 README에 기록하며 검증용 Java 파일은 제외
- P001~P003은 공통 기초 연습이며 P004는 카카오 채용 공개 기출이다. 카카오 채용 / 카카오테크 부트캠프 / SSAFY SW 역량 평가 / 삼성 SW 역량 테스트는 서로 별개로 출처 확인 후 태그를 붙인다.
- 플랫폼 레벨과 학습용 난이도는 별도 기준이다.

- P004 복잡도 표기: M=stages.length, N=스테이지 수. P003은 학습 보완 보류 상태다.

- P005 표기: M=도시 요청 수, C=캐시 크기. C=0이면 시간·공간 O(1). 다음 문제는 피드백을 마친 뒤 사용자 명시 요청 시에만 출제한다.

- 5문제 점검 완료: BFS 방문 표시 대상과 복잡도 설명 개선. 다음 목표는 BFS 처리 순서, 테스트 다양성·실행 여부 보고. P008은 사용자 직접 실행 여부 미보고.

- 2026-10-19부터 테스트·경계조건15점은 에이전트가 실행한 검증에서 확인한 제출 코드의 경계 처리 기준이다. 사용자 테스트 제출 누락은 감점하지 않으며 과거 점수에는 소급하지 않는다.

- 10문제 점검: BFS 기초·격자 안정화. DFS는 재귀 흐름, 상태 초기화, 간선수와 재귀스택 설명을 다음 학습에서 보완.

- 15문제점검: 선택복원독립구현성공. 재귀호출수·깊이·결과저장공간구분은계속보완. P018공간표기는결과포함,결과제외O(n+m).

- P018 재연습: path.clone()으로배열공유수정후매개변수버전으로갱신·전입력검증통과. 초기93점이력유지.

- P020은누적합매개변수버전으로개선·전입력재검증통과. 시간O(mK)는안전상한이며정밀식O(C(n+1,m)+mR). 기존97점유지.

- P023 복잡도 표기: W=단어수,L=최대단어길이. 참가자수n과구분,공간은입력제외.

- P023은HashSet버전으로개선·재검증통과. 현재평균시간O(WL),L상수시평균O(W). 기존List버전복잡도는과거이력.

- 20문제 점검: BFS·격자 경계와 선택·복원은 개선됐다. 초기 탐색 비용·재귀 깊이·결과 공간 구분과 반환형 재귀를 보완한다. P024: H행, W열, Q명령, D최대 이동 거리.

- 25문제 점검: 투 포인터 상태 갱신·종료·경계 처리가 개선됐다. 다음 보완은 포인터 이동 근거,정렬 보조 공간,주석 일치다. P029 공간은 Java21 정렬 포함 최악O(N),탐색만O(1).

- 30문제 점검: 재귀 반환·배치 복원은 개선. 입출력 검증과 재귀 호출 수·깊이·호출당 비용 구분을 보완한다. P034 보류 유지.

- 35문제 점검: 격자 상태 변경·연속 구간 구현은 개선. 출력 형식·테스트 초기화·입력 저장 공간 분석을 계속 점검한다.

### SSAFY SW전공 적성진단 대비

- P143 창고 점검 로봇 · 17기 대비 모의 1번 · 독립 창작

- P144 배송량 조회 · 17기 대비 모의 2번 · 독립 창작

- P145 물품 보관함 배정 · 17기 대비 2회차 모의 1번 · 독립 창작

- P146 집중 생산 구간 · 17기 대비 2회차 모의 2번 · 독립 창작

- P147 상자 정리 장치 · 17기 대비 3회차 모의 1번 · 독립 창작

- P148 열람실 단체 예약 · 17기 대비 4회차 모의 1번 · 독립 창작
