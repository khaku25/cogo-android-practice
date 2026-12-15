# 앱프로그래밍: 빈칸 → 답안 → 원본 코드

9~15주차 학습 보조 자료입니다. 출제 예고나 원본 강의의 정답이 아닙니다. 16주차는 [확인 상태](week-16/README.md)를 참고하세요. 아래 코드는 통째로 하나의 파일에 넣는 대신 [기능별 HTML](code-blocks.html)의 위치 번호에 맞춰 필요한 블록만 옮깁니다.

- ① import: package 아래, 클래스 밖
- ② 전역변수: MainActivity 안, onCreate 밖
- ③ 화면 준비: onCreate 안, setContentView 다음
- ④ 메서드: MainActivity 안, onCreate 밖
- ⑤ 리스너·내부 View 클래스: MainActivity 안, onCreate 밖
- ⑥ XML: activity_main.xml

| 주차 | 먼저 그릴 블록 흐름 | 빈칸에서 답할 것 | 확인할 함정 |
|---|---|---|---|
| 09 | [ARGB](week-09/01-argb/) → 색 계산 → 배경에 적용 | 투명도를 바꾸는 첫 인수 | RGB만 바뀐다고 투명해지지 않음 |
| 10 | [클릭](week-10/01-click/) → 이벤트 → [Canvas/Paint](week-10/02-canvas/) | 연결 메서드와 원을 그리는 위치 | FrameLayout을 연결하지 않고 addView 호출 |
| 11 | [Bitmap·Text·Path](week-11/01-bitmap-text-path/) → [터치 그림판](week-11/02-drawing/) → 다시 그리기 | 좌표를 읽는 이벤트와 화면 갱신 호출 | 화면 전체 좌표와 View 내부 좌표 혼동 |
| 12 | [프레임](week-12/01-frame-animation/) / [이동·회전](week-12/02-move-rotate/) → 애니메이션 설정 → 대상 적용 | 움직일 View에 붙이는 호출 | 설정 객체를 만들고 대상에 적용하지 않음 |
| 13 | [원·별 추가](week-13/01-ball-stars/) → [Thread·Handler](week-13/02-handler-bounce/) → 화면 갱신 | UI를 바꾸는 코드를 둘 위치 | 작업 스레드에서 화면을 직접 바꿈 |
| 14 | [보드](week-14/01-memory-game-user/) → 중복 없는 숫자 → 값 따로 저장 → 클릭 판정 | 리스트 타입과 행을 추가하는 위치 | TextView를 두 리스트에 넣어도 복사되지 않음 |
| 15 | [Intent](week-15/01-intent/) / [ScrollView](week-15/02-scroll-inflater/) / [ListView](week-15/03-listview/) | 화면 전환·스크롤·목록 연결을 구분 | 화면 전환 대상 Activity를 Manifest에 누락 |

**15주차 자료 구분:** 표와 아래 Intent 문제는 이전 코드 문서의 보충 예제입니다. 별도로 확인한 15주차 강의에는 메모리게임이 포함됩니다. `i`(리스트 위치), `randomarray.get(i)`(숫자 값), `randi`(화면에서 선택한 열)는 각각 다릅니다. 표가 해당 영상 전체 범위를 뜻하지 않습니다.

## 빈칸 연습

- **09 / ③**: `tv.setBackgroundColor(Color.argb(____, 255, 0, 0));` 완전 불투명한 빨강을 만든다.
- **10 / ③·⑤**: `btn.setOnClickListener(____);`에서 어떤 객체를 넘기는가? 클릭 처리 메서드 이름은?
- **11 / ⑤**: `float x = event.____();`로 터치한 View 안의 가로 좌표를 읽는다. 값이 바뀐 뒤 어느 호출로 다시 그리는가?
- **12 / ③ 또는 클릭 처리 안**: 이미 만든 이동 애니메이션 `trans`를 `img.____(trans);`로 이미지에 적용한다.
- **13 / ②·⑤**: Handler는 어느 자리에 선언하고, Thread에서 상태 글자를 바꾸는 코드는 어느 블록에 넣는가?
- **14 / ②·③**: `st`는 30칸의 화면, `save`는 각 칸의 원래 숫자·빈칸을 보존한다. `save`의 원소 타입은? `tlBoard.addView(row)`는 어느 반복문에 두는가?
- **15 / ③ 또는 클릭 처리 안**: `Intent intent = new Intent(MainActivity.this, SecondActivity.class);` 다음에 무엇을 호출하는가?

## 확인 답안

1. `255`. `Color.argb(알파, 빨강, 초록, 파랑)`에서 알파 0은 투명, 255는 불투명.
2. `View.OnClickListener`를 구현한 객체. `onClick(View v)`는 ⑤, 버튼에 연결하는 한 줄은 ③.
3. `event.getX()`. 다시 그릴 대상 View의 `invalidate()`를 호출. `getY()`는 그 View 안의 세로 좌표.
4. `img.startAnimation(trans)`. 애니메이션 설정과 실제 실행은 별도.
5. `Handler handle = new Handler(Looper.getMainLooper());`는 ②. 화면 바꾸기는 `handle.post(new Runnable() { ... })`의 `run()` 안.
6. `ArrayList<String> save`. `row.addView(cell)`은 안쪽 칸 반복문, `tlBoard.addView(row)`는 칸 반복문이 끝난 뒤 바깥 행 반복문 안.
7. `startActivity(intent);`. 대상 Activity 등록과 화면 XML 연결도 확인.

## 14주차 응용: 1→50 규칙 바꾸기

**Scratch 흐름:** 보드 만들기 → 시작 누르면 숫자 숨기기 → 빈칸인지 확인 → 다음 숫자와 비교 → 맞으면 같은 칸에 후반 숫자 표시 또는 칸 숨기기 → 완료 표시.

**변형 연습:** 6×5 보드에 1~25를 한 번씩, 빈칸을 5개 둡니다. 시작 후 숫자 칸만 숨깁니다. 1~25를 맞히면 그 칸의 원래 값에 25를 더해 표시합니다. 26~50은 누른 칸을 숨기되 자리 이동은 없어야 합니다. 타이머 없이 먼저 만드세요.

② 다음에 눌러야 할 값을 클래스 필드에 둡니다.

```java
int next = 1;
```

⑤ 클릭 이벤트 내부의 판정 뼈대입니다. `cell`은 누른 TextView, `value`는 **화면에 표시된 문자열이 아니라 해당 칸에 저장한 숫자**입니다. 빈칸은 `-1`로 저장합니다. `values`가 `ArrayList<Integer>`라면 각 칸에 대응하는 `index`를 사용하세요.

```java
if (value == -1 || value != next) return;
if (next <= 25) {
    values.set(index, value + 25); // 화면과 저장값을 함께 변경
    cell.setText("" + values.get(index));
} else {
    cell.setVisibility(View.INVISIBLE); // GONE과 달리 자리를 유지
}
next++;
if (next == 51) tvStatus.setText("완료");
```

**직접 확인:** 틀린 칸 무반응 → 1을 맞히면 같은 칸에 26 → 25 뒤에 26만 정답 → 50 후 완료. 새 판을 만들면 `next`, 리스트, 화면을 함께 초기화합니다.

이 문서는 코드 조립용입니다. CoGo의 기본 Build는 `app/`의 독립 예제만 빌드합니다. `study/`의 모든 예제를 한꺼번에 앱에 붙이지 마세요.
