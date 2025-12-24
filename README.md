# 💰 理财app (Financial Management App)

这是一个基于 Android (Java) 开发的个人家庭理财应用程序。
本项目是一个完整的练手项目，旨在实现移动端的日常收支记录与管理，采用标准的三层架构设计，逻辑清晰，易于扩展。

## 📺 项目演示

* **演示视频**: 根目录下的 `.mp4` 文件包含完整的 App 操作演示。
* **技术报告**: 详细的设计文档和实现细节请查阅 `report/` 目录。

## ✨ 主要功能

* **收支记录**：用户可以录入日常的收入和支出信息（金额、时间、类别、备注）。
* **数据存储**：使用 SQLite 本地数据库进行持久化存储。
* **数据管理**：支持对账目进行增、删、改、查操作。
* **数据查看**：列表形式展示收支明细。

## 🛠 技术栈

* **开发语言**: Java
* **开发环境**: Android Studio
* **数据库**: SQLite (原生)
* **架构模式**: MVC / 三层架构
    * **Model**: 实体类 (Bean/Model)
    * **Dao**: 数据库访问层 (Data Access Object)
    * **View/Controller**: Activity 业务逻辑与 UI

## 📂 目录结构说明

```text
Financial_management_app/
├── code/                # Android Studio 项目源码
│   ├── app/             # App 核心模块
│   │   ├── src/main/java/com/example/...
│   │   │   ├── Dao/         # 数据库操作
│   │   │   ├── Modle/       # 实体类模型
│   │   │   └── MyActivity/  # 页面交互逻辑
│   │   └── src/main/res/    # 布局文件 (Layouts)
│   └── build.gradle     # 构建配置
├── report/              # 项目技术报告/课程论文
├── *.mp4                # 项目演示视频
└── README.md            # 项目说明文档

```

## 🚀 如何运行

1. **克隆仓库**
```bash
git clone git@github.com:Fxy2021201516/Financial_management_app.git

```


2. **导入项目**
* 打开 Android Studio。
* 选择 `File` -> `Open`。
* **注意**：请选择项目中的 **`code`** 文件夹作为根目录打开。


3. **环境配置**
* 等待 Gradle Sync 完成。
* 建议使用 **Android SDK API 33 (Android 13)** 或 **API 34** 的模拟器运行，以获得最佳稳定性。


4. **运行**
* 点击工具栏绿色的 `Run` 按钮即可启动 App。



## 📝 学习心得

本项目在开发过程中克服了以下挑战：

* **架构设计**：严格遵循 Model-Dao-Activity 分层，提高了代码的可读性。
* **数据库调试**：掌握了 App Inspection 工具以及真机调试与 SQLite 的交互。
* **环境适配**：解决了 Android 模拟器渲染与 API 版本兼容性问题。

---

*Created by Fengxy
