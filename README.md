# 🃏 7-Card Stud Poker AI

Android APK 형식의 7장 스터드 포커 게임입니다. AI 플레이어와 대전하고 칩을 모아보세요!

## 🎮 게임 특징

### 게임 규칙
- **정식 7장 스터드 포커**: 게임 머니만 사용
- **플레이어**: 2~6명 (AI와 플레이)
- **AI 난이도**: 쉬움 / 보통 / 어려움
- **AI 행동**: 체크, 콜, 레이즈, 폴드 + 가끔 블러프(어려움)

### 화면
1. **메인 메뉴**: 게임 시작, 전적 보기, 설정
2. **게임 화면**: 실시간 게임 플레이
3. **결과 화면**: 라운드 결과 및 통계
4. **전적 화면**: 승/패, 승률, 플레이 횟수
5. **설정 화면**: 음성, 밝기, 난이도 조정

### 저장 기능
- 💰 칩 보유량
- 🏆 승/패 기록
- 📊 승률
- 📈 플레이 횟수

### 그래픽
- 🎴 실제 카드처럼 보이는 디자인
- 💥 칩 애니메이션
- ✨ 카드 나눠주는 애니메이션

## 🛠️ 기술 스택

- **언어**: Kotlin
- **IDE**: Android Studio
- **최소 API**: Android 8.0 (API 26)
- **데이터 저장**: SharedPreferences
- **UI**: Android Views/Canvas

## 📁 프로젝트 구조

```
stud-poker-ai/
├── app/
│   ├── src/main/
│   │   ├── java/com/pokerai/
│   │   │   ├── ui/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── GameActivity.kt
│   │   │   │   ├── ResultActivity.kt
│   │   │   │   ├── StatsActivity.kt
│   │   │   │   └── SettingsActivity.kt
│   │   │   ├── game/
│   │   │   │   ├── Card.kt
│   │   │   │   ├── Deck.kt
│   │   │   │   ├── Hand.kt
│   │   │   │   ├── HandRanking.kt
│   │   │   │   ├── Game.kt
│   │   │   │   └── Player.kt
│   │   │   ├── ai/
│   │   │   │   ├── AIPlayer.kt
│   │   │   │   ├── AIStrategy.kt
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

```bash
# 프로젝트 클론
git clone https://github.com/carrot943-code/stud-poker-ai.git

# Android Studio에서 열기
# Build > Build Bundle(s) / APK(s) > Build APK(s)

# 에뮬레이터 또는 실기기에서 실행
```

## 📝 라이센스

MIT License

## 👨‍💻 개발자

carrot943-code
