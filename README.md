# CoGo Android Practice

Android Java·XML로 동적 숫자판을 연습하는 독립 예제입니다. 이 저장소의 `app/`은 독립 숫자판 연습 앱입니다. `study/`에는 9주차 이후 확인된 수업 Java·XML 예제가 주차별로 따로 들어 있습니다.

## 목적에 맞는 폴더 열기

- **[주차별 실행 프로젝트](run-weekly/README.md)**: `run-weekly/week-09`처럼 원하는 주차 폴더를 CoGo에서 따로 열면 그 주차만 Build합니다.
- **저장소 최상단**: 1 to 12 기본 앱입니다. `study/`는 수업 코드 및 복붙 자료이며 그 파일을 열기만 하면 실행 대상은 바뀌지 않습니다.

## 기본 숫자판을 CoGo에서 열기
1. **Clone Git Project**에 `https://github.com/khaku25/cogo-android-practice.git` 입력.
2. 다운로드한 프로젝트를 열고 **Build**. 첫 빌드에는 Gradle 및 Android SDK 구성요소 다운로드가 필요할 수 있습니다.
3. 앱을 실행해 3행×4열 숫자판에서 1부터 12까지 누릅니다. 틀린 칸은 그대로, 맞힌 칸은 공간을 유지하며 사라집니다.

## 9주차 이후 예제

**[기능별 복붙 코드 틀](study/code-blocks.html)** · **[주차별 빈칸·답안](study/WORKBOOK.md)** · [주차별 Java·XML 원본](study/README.md).

HTML은 다운로드 후 브라우저에서 열면 복사 버튼을 쓸 수 있습니다. 이미 Clone했다면 새로 받을 필요 없이 Git → Pull 후 `study/`를 여세요.

 `study/`는 참고용이므로 전체를 앱 소스에 한꺼번에 붙이지 않습니다. 16주차 원본은 확인되지 않았습니다.

## 파일 위치
- `app/src/main/res/layout/activity_main.xml`: 화면 제목·상태·TableLayout·새 판 버튼.
- `app/src/main/java/com/example/cogopractice/MainActivity.java`: 행/칸 생성, 클릭 리스너, 화면 갱신.
- `app/src/main/java/com/example/cogopractice/NumberOrder.java`: 숫자 배열 생성 및 순서 판정. Android API와 독립적입니다.
- `.cg/snippets.json`: Favorite Snippets 플러그인이 프로젝트를 열 때 읽는 설정입니다. `javacent`·`javarow`는 Java 메서드 안에서, `xmltable`은 XML에서 사용합니다.
- `snippets.json`: 위 설정을 다른 프로젝트에 옮길 때 쓰는 복사용입니다. 다른 프로젝트에서는 기존 `.cg/snippets.json`에 필요한 항목만 합칩니다.

Gradle 9.6.1 / AGP 9.3.1 / JDK 21 권장 / compileSdk 36 (targetSdk 34). CoGo의 Gradle 9.6.1 기본 도구 조합에 맞춥니다. 태블릿에서 첫 실행 후, 출근 전에 비행기 모드에서 빌드가 되는지 따로 확인하세요.

### 이전 빌드의 classpath 오류
CoGo의 로컬 Maven 저장소에 `error_prone_annotations-2.18.0.jar`가 없다는 오류가 나면, Git Pull 후 프로젝트를 다시 열고 동기화하세요. 이전 AGP 8.5.2 대신 CoGo 기본 AGP 9.3.1을 사용합니다. 그래도 다운로드가 필요한 경우에는 CoGo의 Preferences → Build & Run → Additional Gradle flags에서 `--offline`을 잠시 빼고 온라인 첫 빌드를 한 뒤, 오프라인에서 다시 확인하세요.

## 60분 실기 모의시험: 독립 CoGo 프로젝트 3개

공통 저장소를 Clone한 뒤 **아래 시험 폴더 하나를 별도 프로젝트로 열어** 빌드합니다. 저장소 최상위의 앱은 숫자판 연습입니다.

- [공 튕기기](run-exams/ball-bounce/README.md) · [시험지 HTML](run-exams/ball-bounce/exam/index.html)
- [메모리게임](run-exams/memory-game/README.md) · [시험지 HTML](run-exams/memory-game/exam/index.html)
- [그림판](run-exams/drawing-board/README.md) · [시험지 HTML](run-exams/drawing-board/exam/index.html)

각 시험 폴더에는 자체 `settings.gradle`, `build.gradle`, `app/`이 있으며 완성 XML과 Java 빈 골격이 있습니다. 세 파일 모두 정답은 포함하지 않습니다.
