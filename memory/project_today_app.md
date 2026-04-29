---
name: ToDay アプリ開発進捗
description: 認知症ケア向けAndroidアプリ（com.reasonf.today）の開発状況
type: project
---

# ToDay アプリ開発進捗

認知症を持つ方向けのAndroidアプリ。現在の日付・時刻を大きな文字で表示し、画面タップで音声読み上げする機能のみ。

**Why:** シンプルさが最優先。認知症ケアには余計な機能は不要。

## 現在の構成

- `TodayApplication.kt` — `TtsManager` をlazyシングルトンで保持
- `TtsManager.kt` — Android TextToSpeech ラッパー（初期化前のキュー対応）
- `MainActivity.kt` — `TtsManager.speak` を `HomeScreen` に渡す
- `HomeScreen.kt` — 60秒ごとに更新、日付・時刻を大きく表示、タップで読み上げ
- `Color.kt` / `Theme.kt` / `Type.kt` — 高コントラスト・大文字テーマ

## 機能スコープ（これ以上追加しない）

- 日付・時刻の大きな表示（日本語ロケール）
- 画面タップで音声読み上げ
- それだけ

**How to apply:** 機能追加は行わない。リリース準備や不具合対応のみ。
