# CoGo · 주차별 실행 프로젝트

**태블릿에서 가장 쉬운 방법:** 원하는 주차의 ZIP 하나만 내려받아 압축을 풉니다. CoGo 첫 화면의 **Open a saved project → Open from folder → Use this folder**에서 `settings.gradle`이 바로 보이는 폴더를 선택하세요. 개별 ZIP에는 기본 숫자판이 없습니다. 16주차 폴더는 공식 강의 원본이 아닌 별도 연습이라 개별 배포에서 제외했습니다.

Git에서 **Pull 한 번** 또는 [ZIP 다운로드](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/main.zip) 후 압축을 풉니다. **CoGo에서 열 때는 저장소 최상단이 아니라 `run-weekly/week-09`처럼 원하는 주차 폴더를 프로젝트로 여세요.** 그 폴더 안에 자체 `settings.gradle`이 있습니다.

- 기존에 열었던 앱을 닫고, CoGo 프로젝트 목록에서 다른 폴더를 엽니다. 다른 주차로 갈 때 Git 브랜치를 바꿀 필요 없습니다.
- Build → Run을 누르면 해당 주차만 빌드합니다. 주차별 앱은 패키지/설치 이름이 달라 별도로 설치됩니다.
- [수업 코드 원본과 공부 자료](../study/README.md)는 실행본과 분리돼 있습니다. 저장소 맨 위 `app/`은 여전히 1 to 12입니다.

| 프로젝트 폴더 | 실행해 볼 것 | 개별 ZIP |
|---|---|---|
| [week-09](week-09/) | 막대를 움직여 A(투명도)·R·G·B와 배경색을 확인. | [9주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-09.zip) |
| [week-10](week-10/) | 점·선·사각형·원 버튼으로 Canvas와 Paint 연습. | [10주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-10.zip) |
| [week-11](week-11/) | 터치해 그림을 그리고 색·굵기를 바꾸는 실습. | [11주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-11.zip) |
| [week-12](week-12/) | 사각형 이동·회전과 보간기 비교. | [12주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-12.zip) |
| [week-13](week-13/) | 시작·빠르게를 누르면 Handler로 공 이동. 원본의 Thread 설명은 study 참고. | [13주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-13.zip) |
| [week-14](week-14/) | 각 행 한 칸에 0~9가 섞여 있는 메모리게임. 숫자를 숨긴 뒤 순서대로 클릭. | [14주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-14.zip) |
| [week-15](week-15/) | 1~25를 맞히면 같은 칸에서 +25가 나타나는 1→50 응용. 이전 자료의 Intent·목록 예제와 별개. | [15주차 ZIP](https://github.com/khaku25/cogo-android-practice/archive/refs/heads/open/week-15.zip) |
| [week-16](week-16/) | 강의 원본 미확인. 입력 좌표와 Canvas를 조합한 별도 종합 연습. | 별도 연습 |

도구 설정은 기존 CoGo 연습 저장소와 같은 Gradle 9.6.1 / AGP 9.3.1 / SDK 36입니다. 실행본은 기본 Android View를 사용하며 AndroidX 라이브러리를 따로 추가하지 않았습니다. 8개 폴더 모두 SDK 36 기준 리소스 링크·Java 컴파일·DEX 변환을 확인했습니다. CoGo 태블릿에서의 설치·조작은 별도 확인이 필요합니다.
