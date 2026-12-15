# 메모리게임 · 한 번만 쓰는 힌트 · CoGo 60분 실기

이 폴더는 **답안 작성용 독립 Android 프로젝트**입니다. CoGo에서 아래 공통 저장소 주소를 `Clone Git Project`의 Remote URL에 넣으세요.

`https://github.com/khaku25/cogo-android-practice.git`

Clone 후 **`run-exams/memory-game` 폴더를 별도의 프로젝트로 열어야 합니다.** 저장소 최상위는 기존 숫자판 앱이며 이 시험의 빌드 대상이 아닙니다.

- [시험문제 HTML](exam/index.html): 내려받아 브라우저로 열면 60분 타이머와 색상 구분된 제공 코드를 볼 수 있습니다.
- [완성된 XML](app/src/main/res/layout/activity_main.xml): 제공된 화면입니다.
- [빈 Java 답안 파일](app/src/main/java/com/example/cogomemory/MainActivity.java): CoGo에서 여기에 직접 코딩하세요.

`onCreate` 본문에는 `super.onCreate(savedInstanceState);`와 `setContentView(R.layout.activity_main);` 두 줄만 있습니다. 답안이나 완성 구현은 포함하지 않았습니다. 기본 파일은 Java 문법상 유효하지만, 문제를 풀기 전에는 XML 버튼/터치 기능이 완성되지 않았습니다.

Gradle 설정은 Code on the Go용 AGP 9.3.1 / Gradle 9.6.1 조합을 따릅니다. 이 프로젝트는 수업의 Java·XML 연습용입니다.
