---
name: ToDay アプリ開発進捗
description: 認知症ケア向けAndroidアプリ（com.reasonf.today）の開発状況・次回作業内容
type: project
---

# ToDay アプリ開発進捗

認知症を持つ方向けの「今日のやること」リマインダーAndroidアプリ。

**Why:** 毎日の服薬・食事等のリマインドを、大きな文字と音声で伝える。

## 完了した作業

### 環境・設定
- JDK17 + Android Studio セットアップ
- com.reasonf.today プロジェクト作成
- Gradle依存: Room / WorkManager / Navigation / Coroutines / material-icons-extended

### データ層
- `TaskEntity.kt` — Room エンティティ
- `TaskDao.kt` — Room DAO（observeAll/insert/update/delete）
- `TaskDatabase.kt` — Singleton Room DB
- `Task.kt` — ドメインモデル
- `TaskRepository.kt` — インターフェース
- `TaskRepositoryImpl.kt` — Entity↔Task マッピング付き実装

### アラーム/通知
- `AlarmScheduler.kt` — setExactAndAllowWhileIdle で毎日繰り返し
- `AlarmReceiver.kt` — 通知表示 + TTS読み上げ + バイブレーション（3パルス）
- `BootReceiver.kt` — 端末再起動後に有効タスクのアラームを全復元（goAsync + coroutine）

### 音声
- `TtsManager.kt` — 日本語TTS（0.85倍速）

### UI
- `Color.kt` — 暖色アンバーパレット（認知症ケア向け高コントラスト）
- `Theme.kt` — ライトテーマのみ
- `Type.kt` — 大文字サイズ（bodyLarge=18sp〜displaySmall=36sp）
- `HomeViewModel.kt` — UiState + HomeEvent、add/toggle/delete/edit 対応
- `AddTaskDialog.kt` — タイトル+時・分入力ダイアログ
- `EditTaskDialog.kt` — 既存タスク編集ダイアログ（プリフィル済み）
- `HomeScreen.kt` — 日付ヘッダー・タスクカード（ON/OFFトグル・鉛筆編集ボタン・削除ボタン）・FAB
- `ExactAlarmPermissionDialog.kt` — SCHEDULE_EXACT_ALARM 未許可時の設定誘導ダイアログ
- `MainActivity.kt` — viewModels Factory DI、通知パーミッション要求、onResume でアラームパーミッション確認

### AndroidManifest
- RECEIVE_BOOT_COMPLETED / SCHEDULE_EXACT_ALARM / USE_EXACT_ALARM / POST_NOTIFICATIONS / VIBRATE
- AlarmReceiver・BootReceiver 登録済み

## 完了した追加作業

- `import androidx.glance.appwidget.updateAll` 抜けを修正（ビルドエラー解消）
- `HomeViewModelTest` — 13ケース全パス（FakeTaskRepository + FakeAlarmScheduler + Turbine）
- スワイプ削除（SwipeToDismissBox）— 実装済み・動作確認済み
- ウィジェット（TodayWidget / TodayWidgetReceiver）— 実装済み

- 繰り返し設定（曜日指定）— 実装済み（DB v2 migration / AlarmReceiver 自動再スケジュール修正込み）

## 次回の作業候補

1. **バックアップ** — タスクをエクスポート/インポートする機能
2. **リリース準備** — ProGuard / 署名設定 / Play Store 向け最終調整

**How to apply:** 主要機能・テスト・ウィジェット・繰り返し設定まで完備。残りはバックアップかリリース準備。
