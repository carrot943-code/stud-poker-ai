# 📱 Stud Poker AI - 모바일 게임

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Android API](https://img.shields.io/badge/API-26%2B-blue.svg)](https://www.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)

## 📋 개요

**Stud Poker AI**는 정식 7장 스터드 포커를 Android에서 즐길 수 있는 게임입니다.
AI 플레이어와 대전하고, 통계를 추적하고, 여러 난이도를 경험해보세요!

## 🎮 주요 기능

### 📊 게임 규칙
- ✅ 정식 7장 스터드 포커
- ✅ 게임 머니 기반 (실제 돈 X)
- ✅ 2~6명 플레이 가능
- ✅ AI만 상대 가능

### 🤖 AI 난이도
- **쉬움**: 단순한 족보 기반 판단
- **보통**: 족보 + 위험도 계산
- **어려움**: 블러프 + 포지션 전략

### 🎨 화면
1. **메인 메뉴** - 게임 시작, 전적 보기, 설정
2. **게임 화면** - 실시간 플레이, 카드/칩 애니메이션
3. **결과 화면** - 라운드 결과 표시
4. **전적 화면** - 승/패, 승률, 플레이 횟수
5. **설정 화면** - 난이도 및 음성 조정

### 💾 저장 기능
- 💰 칩 보유량
- 🏆 승/패 통계
- 📈 승률 계산
- 📊 플레이 횟수

### 🎨 그래픽
- 🃏 실제 카드처럼 보이는 디자인
- 💎 3D 효과의 포커 칩
- 🎬 카드 분배 애니메이션
- 🎪 칩 베팅 애니메이션
- ✨ 승리/패배 이펙트

## 📁 프로젝트 구조

```
stud-poker-ai/
├── app/
│   ├── src/main/
│   │   ├── java/com/pokerai/
│   │   │   ├── ui/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── GameActivity.kt
│   │   │   │   ├── GameActivityImproved.kt (개선버전)
│   │   │   │   ├── ResultActivity.kt
│   │   │   │   ├── StatsActivity.kt
│   │   │   │   ├── SettingsActivity.kt
│   │   │   │   └── custom/
│   │   │   │       ├── CardView.kt
│   │   │   │       ├── ChipView.kt
│   │   │   │       ├── PokerTableView.kt
│   │   │   │       ├── PotView.kt
│   │   │   │       └── AnimatedBackgroundView.kt
│   │   │   ├── game/
│   │   │   │   ├── Card.kt
│   │   │   │   ├── Deck.kt
│   │   │   │   ├── Hand.kt
│   │   │   │   ├── HandRanking.kt
│   │   │   │   ├── Game.kt
│   │   │   │   └── Player.kt
│   │   │   ├── ai/
│   │   │   │   ├── AIPlayer.kt
│   │   │   │   ├── EasyAI.kt
│   │   │   │   ├── NormalAI.kt
│   │   │   │   └── HardAI.kt
│   │   │   ├── data/
│   │   │   │   ├── GameData.kt
│   │   │   │   └── PreferencesManager.kt
│   │   │   └── utils/
│   │   │       └── AnimationUtils.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── drawable/
│   │   │   ├── values/
│   │   │   └── anim/
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## 🚀 빌드 및 실행

### 요구사항
- Android Studio 2022.1+
- Kotlin 1.8.10+
- Android SDK 26+
- Gradle 8.0+

### 빌드
```bash
# 프로젝트 클론
git clone https://github.com/carrot943-code/stud-poker-ai.git
cd stud-poker-ai

# Android Studio에서 열기
# 또는 Gradle로 빌드
./gradlew build
```

### APK 생성
```bash
./gradlew assembleRelease
# APK 경로: app/build/outputs/apk/release/app-release.apk
```

### 에뮬레이터/기기에서 실행
```bash
./gradlew installDebug
```

## 🎯 게임 플레이

### 기본 흐름
1. **메인 메뉴**에서 게임 시작
2. **난이도 선택** (쉬움/보통/어려움)
3. **카드 분배** - 2장의 홀 카드 + 1장의 커뮤니티 카드
4. **베팅 라운드** - 체크, 콜, 레이즈, 폴드
5. **4~7번째 거리** - 카드 분배 후 베팅
6. **쇼다운** - 최고 족보 비교
7. **결과 화면** - 통계 업데이트

### 족보 순서 (높은 순서)
1. 로얄 플러시
2. 스��레이트 플러시
3. 포카드 (같은 숫자 4장)
4. 풀하우스 (3장 + 2장)
5. 플러시 (같은 무늘 5장)
6. 스트레이트 (연속 5장)
7. 트리플 (같은 숫자 3장)
8. 투 페어 (같은 숫자 2개)
9. 원 페어 (같은 숫자 2장)
10. 하이 카드

## 🎨 커스텀 뷰

### CardView
- 카드 앞면/뒷면 렌더링
- 번호와 무늘 표시
- 플립 애니메이션 지원

### ChipView
- 3D 칩 그래픽
- 다양한 색상 (빨강, 검정, 금색)
- 칩 값 표시

### PokerTableView
- 타원형 포커 테이블
- 플레이어 위치 표시
- 플레이어 상태 (폴드, 활성) 표시

### PotView
- 냄비 금액 표시
- 3D 냄비 그래픽

## 🎬 애니메이션

- **카드 분배**: 회전 + 페이드 인
- **칩 베팅**: 이동 + 바운스 이펙트
- **카드 플립**: 3D 회전 효과
- **승리**: 크기 변화 + 회전
- **펄스**: 알파 펄싱
- **쉐이크**: 진동 이펙트

## 📊 AI 알고리즘

### 족보 강도 평가
```kotlin
handStrength = 0.0 (약함) ~ 1.0 (강함)
```

### 위험도 계산
```kotlin
risk = 상대방 강도 평가 기반
```

### 액션 결정
```kotlin
if (handStrength < 0.3) FOLD
else if (handStrength < 0.5) CHECK/FOLD
else if (handStrength < 0.7) CALL
else RAISE
```

### 블러프 (어려움 난이도)
```kotlin
bluffChance = 상황 기반 30% 확률
```

## 💾 데이터 저장

**SharedPreferences** 사용:
- `chips`: 현재 칩 개수
- `wins`: 승리 횟수
- `losses`: 패배 횟수
- `total_games`: 총 게임 수
- `difficulty`: 선택 난이도

## 🔧 기술 스택

| 항목 | 기술 |
|------|------|
| **언어** | Kotlin |
| **최소 API** | 26 (Android 8.0) |
| **대상 API** | 34 (Android 14) |
| **UI** | Android Views + Canvas |
| **애니메이션** | ObjectAnimator, AnimatorSet |
| **데이터** | SharedPreferences |
| **빌드** | Gradle 8.0+ |

## 🎯 향후 기능

- [ ] 멀티플레이 (로컬 네트워크)
- [ ] 온라인 멀티플레이
- [ ] 더 많은 카드 게임 모드
- [ ] 토너먼트 모드
- [ ] 리더보드 (온라인)
- [ ] 화려한 이펙트 추가
- [ ] 사운드 및 음악
- [ ] 다국어 지원

## 📄 라이선스

MIT License - 자유롭게 사용, 수정, 배포 가능

## 👨‍💻 개발자

**carrot943-code**
- GitHub: https://github.com/carrot943-code
- 이메일: carrot943@naver.com

## 🤝 기여

버그 리포트, 기능 제안, 풀 리퀘스트를 환영합니다!

## 📞 피드백

게임에 대한 피드백이나 질문이 있으면 Issue를 등록해주세요.

---

**즐거운 게임되세요! 🎴💰**
