# 모바일 앱프로그래밍 · CoGo 연습용 자료

CoGo에서 `https://github.com/khaku25/cogo-android-practice.git`을 Clone하거나, 이미 가져왔다면 `main`을 Pull합니다. `app/`은 기존 숫자판 연습 앱입니다. `study/`는 예제 보관 폴더이므로 빌드에 합치지 않습니다. 선택한 예제의 Java·XML만 한 쌍으로 연습 프로젝트에 옮깁니다.

**9주차를 실행하려면 [`run/week-09` 브랜치](https://github.com/khaku25/cogo-android-practice/tree/run/week-09)로 전환하세요.** `main`의 Build는 1 to 12만 실행합니다.

## 처음 열었을 때

1. **[기능별 복붙 코드 틀](code-blocks.html)**: GitHub의 다운로드 버튼 또는 [Raw 파일](https://raw.githubusercontent.com/khaku25/cogo-android-practice/main/study/code-blocks.html)로 저장한 뒤 브라우저에서 엽니다. GitHub 파일 미리보기에서는 복사 버튼이 실행되지 않습니다. 저장 후에는 오프라인에서도 열 수 있습니다.
2. **[주차별 빈칸 → 답안 워크북](WORKBOOK.md)**: 9~15주차별 블록 흐름, 실수 포인트, 1→50 변형을 연습합니다. 16주차는 원본 미확인입니다.
3. **원본 Java·XML**: 아래 주차 링크에서 하나씩 엽니다. 코드 틀의 ②는 전역변수, ③은 `onCreate` 안, ④·⑤는 `onCreate` 밖, ⑥은 XML입니다.

| 주차 | 확인 자료 |
|---|---|
| 09 | ARGB 색상 |
| 10 | 클릭 이벤트, Canvas/Paint |
| 11 | Bitmap·Text·Path, 그림판 |
| 12 | 프레임 애니메이션, 이동·회전 |
| 13 | 화면에 원·별 추가, Handler/Thread |
| 14 | 사용자 메모리게임 Java·XML, ArrayList 복수 공 보강 |
| 15 | 이전 코드 문서의 Intent·ScrollView·ListView 보충 예제. 별도로 확인한 15주차 강의의 메모리게임(배열 위치·표시 숫자·랜덤 열 구분)은 이 행의 원본과 별개 |
| 16 | 원본 미확인 |

Java·XML 원본 42개와 테마 코드 조각 1개. 각 폴더에서 필요한 파일을 사용. Drawables, 추가 Activity 등록, 라이브러리가 필요한 예제가 들어 있으므로 자료 전체를 개별 실행 검증한 것으로 보지 않는다. 한 예제의 MainActivity에 맞는 XML을 같이 가져간다.

## CoGo 스니펫
Favorite Snippets 설치 후 프로젝트의 `.cg/snippets.json`을 읽습니다. `study/cogo/snippets.json`은 다른 연습 프로젝트로 옮길 때 쓰는 사본입니다. 기존 사용자 스니펫은 덮어쓰지 않습니다. Java의 메서드 안에서는 javatable·javasave·javacent·javaone, 클래스 안(onCreate 밖)에서는 javaclick, XML에서는 xmlboard를 쓴다. 접두어를 입력하고 자동완성 후보에서 선택한다. 숫자 붙은 빈칸은 탭으로 이동한다.

## 기능별로 바로 찾기

- 색상·클릭: [ARGB](week-09/01-argb/), [OnClick](week-10/01-click/)
- 그리기: [Canvas](week-10/02-canvas/), [Bitmap·Path](week-11/01-bitmap-text-path/), [그림판](week-11/02-drawing/)
- 애니메이션: [프레임](week-12/01-frame-animation/), [이동·회전](week-12/02-move-rotate/)
- Handler·동적 View: [원·별](week-13/01-ball-stars/), [공 튕기기](week-13/02-handler-bounce/)
- 메모리게임·배열: [메모리게임](week-14/01-memory-game-user/), [여러 공 보강](week-14/02-arraylist-multi-ball/)
- 화면 전환·목록: [Intent](week-15/01-intent/), [ScrollView](week-15/02-scroll-inflater/), [ListView](week-15/03-listview/)
