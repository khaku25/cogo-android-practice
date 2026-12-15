# CoGo Android Practice

Android Java·XML로 동적 숫자판을 연습하는 독립 예제입니다. 이 저장소의 `app/`은 독립 숫자판 연습 앱입니다. `study/`에는 9주차 이후 확인된 수업 Java·XML 예제가 주차별로 따로 들어 있습니다.

## CoGo에서 열기
1. **Clone Git Project**에 `https://github.com/khaku25/cogo-android-practice.git` 입력.
2. 다운로드한 프로젝트를 열고 **Build**. 첫 빌드에는 Gradle 및 Android SDK 구성요소 다운로드가 필요할 수 있습니다.
3. 앱을 실행해 3행×4열 숫자판에서 1부터 12까지 누릅니다. 틀린 칸은 그대로, 맞힌 칸은 공간을 유지하며 사라집니다.

## 9주차 이후 예제

[주차·기능별 코드 찾아보기](study/README.md). `study/`는 참고용이므로 전체를 앱 소스에 한꺼번에 붙이지 않습니다. 16주차 원본은 확인되지 않았습니다.

## 파일 위치
- `app/src/main/res/layout/activity_main.xml`: 화면 제목·상태·TableLayout·새 판 버튼.
- `app/src/main/java/com/example/cogopractice/MainActivity.java`: 행/칸 생성, 클릭 리스너, 화면 갱신.
- `app/src/main/java/com/example/cogopractice/NumberOrder.java`: 숫자 배열 생성 및 순서 판정. Android API와 독립적입니다.
- `.cg/snippets.json`: Favorite Snippets 플러그인이 프로젝트를 열 때 읽는 설정입니다. `javacent`·`javarow`는 Java 메서드 안에서, `xmltable`은 XML에서 사용합니다.
- `snippets.json`: 위 설정을 다른 프로젝트에 옮길 때 쓰는 복사용입니다. 다른 프로젝트에서는 기존 `.cg/snippets.json`에 필요한 항목만 합칩니다.

Gradle 8.7 / AGP 8.5.2 / JDK 17 이상(Gradle 8.7 지원 범위) / compileSdk 34. 태블릿에서 첫 실행 후, 출근 전에 비행기 모드에서 빌드가 되는지 따로 확인하세요.
