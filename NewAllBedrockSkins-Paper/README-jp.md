# NewAllBedrockSkins

GeyserMC + Floodgate 環境において、統合版（Bedrock Edition）プレイヤーのスキンが Java 版クライアントや他のプレイヤーに正しく同期・表示されない問題（初期スキン化など）を緩和・解消する Minecraft サーバー用プラグインです。

---
> ⚠️ **【重要なお知らせ】**
> このコードは私自身の環境（個人用）に合わせて作成・テストしたものです。今後のアップデートや不具合報告・バグ修正への対応については、気が向いたら対応するかもしれません（基本は未定です）。もしバグ報告や質問等があればGitHubのIssueにご連絡いただければと思いますが、対応は気が向いた際になる点をご了承ください。あくまで「メモ・バックアップ」または「同様の機能を探している方向け」の現状渡しとしての公開となりますので、あらかじめご了承ください。
---
## 🤖 開発に関する注記
本プラグインのコード作成にあたっては、AI（Gemini）のサポートを受けています。私自身に簡単なプログラミングの知識はあるものの、ゼロからのコーディングは困難なため、AIの協力に感謝しています。

---
## 概要

統合版プレイヤーがサーバーに参加した際、Geyser / Floodgate によるスキンデータの取得・変換処理がログイン直後に間に合わず、周囲のプレイヤーからデフォルトスキン（スティーブ / アレックス）に見えてしまうことがあります。

本プラグインは、ログイン後の時間差チェックと定期的な再同期処理によって、周囲のプレイヤーに対して対象プレイヤーの見た目を強制的に再読み込み（リフレッシュ）させ、スキンの表示抜けを防ぎます。

## 主な機能

- **統合版プレイヤーの自動判別**: `FloodgateApi` を使用し、Geyser / Floodgate 経由で参加している統合版プレイヤーのみを対象に処理を行います（Java 版プレイヤーには影響しません）。
- **ログイン後の段階的同期**: プレイヤー参加後、**3秒後（60 tick）** と **10秒後（200 tick）** の2段階でスキンプロフィールの確認と再描画を実行します。
- **定期パトロール同期**: サーバー稼働中、**30秒ごと（600 tick）** にオンラインの統合版プレイヤーのスキン状態をチェックし、必要に応じて再同期します。
- **Spigot / Paper 両対応**: 環境に合わせた Spigot Edition と Paper Edition の2種類のビルド構成を用意しています。

## 動作要件

- **Minecraft サーバー**: Spigot または Paper（`1.21` 以降）
- **Java**: Java 21 以上
- **必須前提プラグイン**:
  - [GeyserMC](https://geysermc.org/)
  - [Floodgate](https://geysermc.org/)（`plugin.yml` の `depend` に指定済み）

## プロジェクト構成

```text
NewAllBedrockSkins/
├── NewAllBedrockSkins-Spigot/          # Spigot 用プロジェクト
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/example/allbedrockskins/
│       │   ├── AllBedrockSkinsPlugin.java
│       │   └── BedrockSkinSyncManager.java
│       └── resources/
│           └── plugin.yml
│
└── NewAllBedrockSkins-Paper/           # Paper 用プロジェクト
    ├── pom.xml
    └── src/main/
        ├── java/com/example/allbedrockskins/
        │   ├── AllBedrockSkinsPlugin.java
        │   └── BedrockSkinSyncManager.java
        └── resources/
            └── plugin.yml
```

## ビルド方法

Maven を使用して `.jar` ファイルを生成します。使用するサーバーソフトウェアに合わせて、対象のディレクトリ内で以下のコマンドを実行してください。

### Spigot 用をビルドする場合
```bash
cd NewAllBedrockSkins-Spigot
mvn clean package
```
ビルド成功後、`NewAllBedrockSkins-Spigot/target/NewAllBedrockSkins-Spigot-X.X.X.jar` が生成されます。

### Paper 用をビルドする場合
```bash
cd NewAllBedrockSkins-Paper
mvn clean package
```
ビルド成功後、`NewAllBedrockSkins-Paper/target/NewAllBedrockSkins-Paper-X.X.X.jar` が生成されます。

## 導入手順

1. サーバーを停止します。
2. サーバーの `plugins/` フォルダに **Geyser** と **Floodgate** が導入されていることを確認します。
3. 使用するサーバー環境（Spigot または Paper）に対応する `.jar` ファイルを `plugins/` フォルダに配置します。
4. サーバーを起動し、コンソールに以下のメッセージが表示されれば導入完了です。
   - Spigot 版: `AllBedrockSkins (Spigot Edition) enabled.`
   - Paper 版: `AllBedrockSkins (Paper Edition) enabled.`

## 注意事項・制限事項

- **3D パーツ・独自マントについて**: Java 版クライアントの仕様上、統合版キャラクタークリエイター特有の 3D パーツ（耳・羽・特殊な髪型や体型など）や未署名の独自マントは描画できません。通常のスキンテクスチャの同期が対象となります。
- **プロキシ環境（Velocity / BungeeCord）の場合**: プロキシ側とバックエンドサーバー側の `Floodgate` フォルダ内にある `key.pem` が一致していること、およびプロキシ側 Floodgate の `config.yml` で `send-floodgate-data: true` が有効になっていることを確認してください。