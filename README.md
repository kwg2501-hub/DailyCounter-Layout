# Daily Counter Personal

개인용 Android 카운터. 최초 프로젝트의 Java, Gradle 8.9, AGP 8.7.3, minSdk 26, compileSdk/targetSdk 35 및 위젯/SQLite 구조를 유지합니다. 설치 충돌 분리를 위해 applicationId만 com.dailycounter.personal로 변경했습니다. 기존 앱과 별도로 설치되며 기존 기록은 이전되지 않습니다. 별도 서명 설정, 서명키 캐시, 외부 앱 라이브러리 없음. assembleDebug의 자동 디버그 서명을 사용합니다.

## 빌드
1. 새 GitHub 저장소 생성(Private 권장, README 자동 생성 안 함).
2. ZIP을 풀고 app/, build.gradle, settings.gradle, .github/workflows/build.yml 등을 저장소 루트에 업로드합니다. 숨김 폴더 누락 시 GitHub에서 .github/workflows/build.yml 경로로 직접 파일을 생성합니다.
3. Actions > Build APK > Run workflow. 완료된 실행의 Artifacts > DailyCounter-APK ZIP을 다운로드하고 압축 해제합니다.
4. app-debug.apk를 휴대폰에 옮겨 설치합니다. 기존 Daily Counter를 삭제할 필요가 없습니다.

## 화면
검은 배경, 2번 tally 아이콘, 위젯 전체 탭 +1/작은 -1, 일자별 SQLite 기록. 캘린더 평일 라벤더/토 파랑/일 빨강, 횟수 흰색. 월별 통계(평균 및 최저는 기록 있는 날 기준). 시간대별 24개 세로 막대 및 화면 맞춤/1시간 단위 가로 스크롤. 상세 기록은 시간대별 3열, 오래된 순, HH:mm, 이전 클릭 경과 분.

## 주의
새 GitHub runner에서 만든 디버그 APK는 이전 APK와 서명키가 다를 수 있어 나중에 덮어쓰기 설치가 안 될 수 있습니다. 기존 앱 삭제 시 그 앱의 기록이 사라집니다. 설치 오류가 반복되면 Android SDK Platform Tools의 adb install app-debug.apk 명령으로 정확한 오류 코드를 확인하세요. 이 소스는 실제 Android SDK 컴파일/휴대폰 설치 시험을 수행하지 못했습니다.
