---
name: smolvm get-dev セットアップ
description: todayプロジェクト用smolvmサンドボックス環境の構成と起動手順
type: project
---

# smolvm get-dev セットアップ

todayプロジェクトのClaude Code作業をsmolvm VMで隔離する環境。

**Why:** コード作業全体をサンドボックス内で行い、ホスト環境と隔離する。

## 構成

- マシン名: `get-dev`
- イメージ: `alpine:3.21`
- マウント: `~/StudioProjects/today` → `/home/today`
- 作業ディレクトリ: `/home/today`
- インストール済み: Node.js, npm, git, curl, Claude Code 2.1.121
- SSH agent転送: 有効
- ネットワーク: 有効

## 毎回の起動手順

```bash
smolvm machine start --name get-dev
smolvm machine exec --name get-dev -i -t -- claude
```

## 終了手順

```bash
smolvm machine stop --name get-dev
```

**How to apply:** VM内でClaude Codeを起動するだけ。ホスト側のディレクトリは不要。
