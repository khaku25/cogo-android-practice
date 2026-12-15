# 공 튕기기 · 60분 실기 답안 작성용

이 브랜치 `exam-ball-bounce-60min`은 CoGo에서 직접 코드를 작성할 Android 프로젝트입니다.

## 시작

1. 저장소 `https://github.com/khaku25/cogo-android-practice.git`를 Clone합니다.
2. **`exam-ball-bounce-60min` 브랜치를 선택**하고 저장소 최상위 폴더를 프로젝트로 엽니다. 기본 브랜치 `main`의 앱은 다른 문제입니다.
3. [시험지](study/exams/ball-bounce-60min/index.html)를 읽습니다. HTML은 다운로드한 뒤 브라우저에서 열면 60분 타이머를 사용할 수 있습니다.
4. 아래 Java 파일을 CoGo에서 직접 고치고 Build합니다. 답안은 이 브랜치에 Commit/Push합니다.

## 제공된 파일

- `app/src/main/res/layout/activity_main.xml` — 완성된 화면 XML.
- `app/src/main/res/drawable/ball.xml` — 완성된 공 그림 XML.
- `app/src/main/java/com/example/cogopractice/MainActivity.java` — **답안을 작성할 파일**. 현재는 `super.onCreate(savedInstanceState);`와 `setContentView(R.layout.activity_main);`까지 있습니다.

Java에서 필요한 import, 필드, 이동 루프, `btclick(View v)`를 직접 작성하세요. 정답 코드는 들어 있지 않습니다. XML의 버튼은 `android:onClick="btclick"`으로 연결되어 있으므로, 답안을 작성하기 전 버튼을 누르면 아직 동작하지 않습니다.

이 브랜치의 `app/`이 실행 대상입니다. `study/`는 문제지 자료이며 앱 실행 파일이 아닙니다.
