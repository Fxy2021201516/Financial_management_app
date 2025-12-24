# 理财app产品报告

## 第一章 产品概述

### 1.1 开发背景与设计初衷

随着移动互联网与数字支付的深度普及，现代人的消费场景呈现出高度碎片化、高频化的特征。传统的纸质记账难以坚持，而复杂的商业理财软件往往功能冗余且存在隐私泄露风险。基于此背景，本项目设计并开发了一款**轻量级、纯本地化**的 Android 平台应用——“家庭理财通”。

- **应用价值**：旨在为用户提供一个“零启动负担”的财务管理工具，通过移动端的便捷性，帮助用户随时随地记录收支流向，培养健康的理财习惯。
- **课程实践意义**：本项目作为 Android 课程的结课实践，旨在综合运用 Activity 生命周期管理、SQLite 嵌入式数据库、UI 界面布局设计以及事件回调机制等核心知识点，构建一个具备完整 CRUD（增删改查）能力的移动端应用。

### 1.2 系统核心功能模块详解

本系统遵循 Android 原生设计规范，将业务逻辑划分为四大核心模块，各模块之间低耦合高内聚，确保了系统的稳定性。

#### 1.2.1 收支录入模块

该模块是用户最高频使用的功能，设计重点在于“高效”与“准确”。

- **多维度记录**：支持金额、时间、类别（如餐饮、交通）、地点/付款方及备注的完整信息录入，对应底层模型 `Tb_outaccount` 与 `Tb_inaccount`。
- **交互优化**：
  - **时间选择**：摒弃传统的手动输入文本，集成 Android 原生 DatePickerDialog（日期选择对话框），利用 `Calendar` 类获取系统当前时间作为默认值，既减少了用户输入成本，又规避了日期格式错误的异常。
  - **类别预设**：利用 Spinner（下拉列表控件）预置常用消费类型，规范了数据录入格式，便于后续的统计查询。
- **健壮性校验**：在数据提交 DAO 层之前，应用层会自动进行非空校验（Validator），防止无效脏数据污染数据库。

#### 1.2.2 账目可视化管理模块

该模块负责数据的持久化展示与维护，实现了数据从“后台数据库”到“前台 UI”的动态映射。

- **列表展示**：使用 ListView 控件承载海量账目数据。为了解决主线程 UI 卡顿问题，底层 DAO 层实现了 `getScrollData()` 分页查询接口，结合 SQL 的 `Limit` 语法，实现了数据的高效按需加载。
- **数据适配**：通过自定义逻辑将数据库游标数据转换为对象列表，并利用 ArrayAdapter 实现数据源与视图的绑定。
- **交互式管理**：采用“主从视图”设计模式，用户点击列表项即可通过 Intent 机制传递唯一的 `_id` 标识符，跳转至详情页（`InfoManage`）进行数据的修改（Update）或删除（Delete）操作。

#### 1.2.3 便签备忘模块

考虑到家庭理财中存在“非账目类”的信息记录需求（如：下周需还信用卡、理财产品到期提醒），系统独立设计了便签模块。

- **独立存储**：拥有独立的数据库表 `tb_flag` 和数据访问对象 `FlagDao`，与收支账目解耦。
- **文本处理**：支持长文本输入，并在列表展示页自动处理过长文本的截断显示，优化界面美观度。

#### 1.2.4 安全隐私模块 (Security & Privacy)

针对财务数据的敏感性，构建了基于本地数据库的身份验证机制。

- **冷启动逻辑判断**：系统在 `Login` Activity 中实现了智能判断逻辑。启动时自动检测 `tb_pwd` 表状态：
  - **无密码状态**：若检测到用户未设置密码，则跳过拦截直接进入主界面，降低首次使用门槛。
  - **有密码状态**：若检测到密码记录，则强制要求输入密码匹配，保障数据安全。
- **密码管理**：支持用户在设置中新增或修改密码，通过 DAO 层的 `count()` 方法判断是执行 `insert` 还是 `update` 操作。

### 1.3 运行环境与技术选型

本项目基于标准的 Android 开发技术栈构建。

- **开发语言**：Java (JDK 1.8) 。
- **开发工具**：Android Studio —— 利用 Gradle 进行项目构建与依赖管理。
- **数据存储**：**SQLite** —— Android 原生轻量级关系型数据库。
- **UI 框架**：Android Native UI (XML Layouts) —— 使用 `LinearLayout`、`RelativeLayout` 及 `GridView` 构建多屏幕适配的界面。

## 第二章 程序概要设计

### 2.1 系统架构设计

为了降低系统耦合度，提高代码的可维护性与扩展性，本系统采用了经典的 **Android 分层架构模式**，严格遵循了“关注点分离”的设计原则，将系统逻辑划分为以下三层：

#### 2.1.1 表现层

- **职责**：负责与用户进行直接交互，展示图形化界面（UI）并响应用户的触摸事件。
- **实现组件**：
  - **Activity**：如 `MainActivity`（主入口）、`AddOutaccount`（记账页）、`Showinfo`（报表页）。它们负责生命周期的管理、界面的初始化（`setContentView`）以及控件事件的绑定（`OnClickListener`）。
  - **XML Layouts**：位于 `res/layout` 目录下，使用 `LinearLayout` 和 `RelativeLayout` 等布局容器定义界面的静态结构。
  - **Adapter**：如 `PictureAdapter`，作为连接后端数据与前端 `GridView/ListView` 的桥梁。

#### 2.1.2 业务逻辑与数据访问层 (DAO Layer)

- **职责**负责将业务逻辑转换为数据库操作指令，屏蔽了底层的 SQL 细节，使得上层 UI 代码更加简洁。
- **核心设计**：采用了 **DAO (Data Access Object)** 设计模式。
  - 系统为每个数据实体定义了对应的 DAO 类（如 `OutaccountDao`, `PwdDao`）。
  - 封装了 `add()`、`update()`、`delete()`、`find()` 及 `getScrollData()` 等方法。
  - **技术亮点**：该层持有 `SQLiteDatabase` 的写操作引用，通过 `execSQL()` 执行非查询操作，通过 `rawQuery()` 执行查询操作并返回 `Cursor` 游标对象。

#### 2.1.3 数据持久层

- **职责**：负责数据的物理存储与读取。
- **实现组件**：
  - **SQLite 数据库**：文件名为 `account.db`。
  - **DBOpenHelper**：继承自 Android 原生的 `SQLiteOpenHelper` 类。该类采用了单例模式的思想，负责数据库的创建（`onCreate`）、版本升级（`onUpgrade`）以及表的初始化。

### 2.2 数据库设计

本系统的数据存储核心采用 Android 内置的轻量级关系型数据库 SQLite。依据需求分析，在数据库 `account.db` 中设计了四张核心数据表，均满足第三范式（3NF），确保无数据冗余。

#### 2.2.1 支出信息表 (`tb_outaccount`)

用于记录用户所有的支出明细，是系统中数据量增长最快的表。

| **字段名称** | **数据类型** | **约束条件**               | **字段说明**                |
| ------------ | ------------ | -------------------------- | --------------------------- |
| **_id**      | INTEGER      | PRIMARY KEY, AUTOINCREMENT | 记录唯一标识符              |
| **money**    | DECIMAL      | NOT NULL                   | 支出金额                    |
| **time**     | VARCHAR(10)  | NOT NULL                   | 消费日期 (格式: YYYY-MM-DD) |
| **type**     | VARCHAR(10)  | -                          | 消费类别 (如: 餐饮, 交通)   |
| **address**  | VARCHAR(100) | -                          | 消费地点                    |
| **mark**     | VARCHAR(200) | -                          | 备注信息                    |

#### 2.2.2 收入信息表 (`tb_inaccount`)

用于记录用户的各类收入来源。

| **字段名称** | **数据类型** | **约束条件**               | **字段说明**              |
| ------------ | ------------ | -------------------------- | ------------------------- |
| **_id**      | INTEGER      | PRIMARY KEY, AUTOINCREMENT | 记录唯一标识符            |
| **money**    | DECIMAL      | NOT NULL                   | 收入金额                  |
| **time**     | VARCHAR(10)  | NOT NULL                   | 收入日期                  |
| **type**     | VARCHAR(10)  | -                          | 收入类别 (如: 工资, 奖金) |
| **handler**  | VARCHAR(100) | -                          | 付款方/经办人             |
| **mark**     | VARCHAR(200) | -                          | 备注信息                  |

#### 2.2.3 密码信息表 (`tb_pwd`)

用于存储用户的登录凭证。由于本系统为单用户模式，该表通常仅包含一条记录。

| **字段名称** | **数据类型** | **约束条件** | **字段说明**       |
| ------------ | ------------ | ------------ | ------------------ |
| **password** | VARCHAR(20)  | NOT NULL     | 用户设置的登录密码 |

#### 2.2.4 便签信息表 (`tb_flag`)

用于存储非结构化的文本备忘。

| **字段名称** | **数据类型** | **约束条件**               | **字段说明** |
| ------------ | ------------ | -------------------------- | ------------ |
| **_id**      | INTEGER      | PRIMARY KEY, AUTOINCREMENT | 便签编号     |
| **flag**     | VARCHAR(200) | NOT NULL                   | 便签具体内容 |

### 2.3 数据模型设计

为了在 Java 代码中操作数据库表中的数据，系统实现了 **ORM (Object-Relational Mapping)** 的初步思想，定义了 `Model` 包。

- **设计原则**：每个实体类（JavaBean）严格对应数据库中的一张表。
- **类结构**：
  - **成员变量**：均为 `private` 私有属性，对应表字段。
  - **构造函数**：提供无参构造器和全参构造器，便于对象的实例化。
  - **访问器**：提供标准的 `public` getter/setter 方法，体现了面向对象的**封装性**。
- **主要类**：
  - `Tb_outaccount.java`：映射支出表。
  - `Tb_inaccount.java`：映射收入表。
  - `Tb_flag.java`：映射便签表。
  - `Tb_pwd.java`：映射密码表。

### 2.4 核心功能流程设计

#### 2.4.1 数据录入流程 (以新增支出为例)

1. **UI 交互**：用户在 `AddOutaccount` 界面输入金额，点击时间输入框触发 `DatePickerDialog` 选择日期，通过 `Spinner` 选择类别。
2. **数据校验**：点击“保存”按钮后，Activity 首先检查金额是否为空。
3. **对象封装**：若校验通过，系统实例化 `Tb_outaccount` 对象，将 UI 控件中的数据注入该对象。
4. **持久化操作**：调用 `OutaccountDao` 的 `add(Tb_outaccount)` 方法。
5. **SQL 执行**：DAO 层拼接 `INSERT` SQL 语句，通过 `db.execSQL()` 写入数据库。
6. **反馈**：通过 `Toast` 提示用户“保存成功”，并重置输入框。

#### 2.4.2 数据查询与展示流程

1. **触发**：用户在主界面点击“我的支出”。
2. **DAO 查询**：`Outaccountinfo` Activity 调用 `OutaccountDao.getScrollData()` 方法。
3. **游标遍历**：DAO 层执行 `SELECT` 语句获取 `Cursor`，通过 `while(cursor.moveToNext())` 遍历结果集，将每一行数据转换为 `Tb_outaccount` 对象并存入 `List` 集合。
4. **适配器装载**：Activity 将获取的 `List` 数据集合传递给 `ArrayAdapter`。
5. **UI 渲染**：`ListView` 接收适配器通知，动态绘制列表项，展示最终数据

## 第三章 软件架构图

本系统采用经典的 Android 分层架构设计。该架构将整个系统自上而下划分为表现层 (UI Layer)、业务逻辑与数据访问层 (DAO Layer) 以及 数据存储层 (DB Layer)。

### 3.1 架构图示

```mermaid
graph TD
    %% --- 定义科研风格主题色 ---
    %% 表现层：冷蓝调
    classDef presentation fill:#E1F5FE,stroke:#0277BD,stroke-width:2px,rx:10,ry:10;
    %% 业务逻辑层：清爽绿调
    classDef business fill:#E8F5E9,stroke:#2E7D32,stroke-width:2px,rx:10,ry:10;
    %% 数据存储层：暖橙调 (强调基础设施)
    classDef data fill:#FFF3E0,stroke:#EF6C00,stroke-width:2px,rx:10,ry:10;
    %% 模型层：中性紫调，虚线边框 (强调流动性对象)
    classDef model fill:#F3E5F5,stroke:#8E24AA,stroke-width:2px,stroke-dasharray: 5 5,rx:15,ry:15;
    %% 子图样式
    classDef subgraphStyle fill:#FAFAFA,stroke:#B0BEC5,stroke-width:1px,rx:15,ry:15;

    %% --- 跨层流动的实体模型对象 ---
    %% 将其放在层级之外，体现其跨层传递的特性
    Models("实体模型 Model (JavaBean)<br/>(Tb_outaccount, Tb_inaccount等)")
    class Models model

    %% --- 表现层 ---
    subgraph Layer1 [表现层 Presentation Layer]
        UI_Activity("Activity 组件<br/>(MainActivity, AddOutaccount等)")
        UI_Layout("XML Layouts / Views<br/>(界面布局)")
        UI_Adapter("Adapter 适配器<br/>(PictureAdapter等)")
    end
    class UI_Activity,UI_Layout,UI_Adapter presentation

    %% --- 业务逻辑与数据访问层 ---
    subgraph Layer3 [业务逻辑与数据访问层 DAO Layer]
        DAO_Interfaces("DAO 类<br/>(OutaccountDao, PwdDao等)")
        DAO_Logic("业务逻辑封装<br/>(CRUD方法, 分页逻辑)")
    end
    class DAO_Interfaces,DAO_Logic business

    %% --- 数据存储层 ---
    subgraph Layer4 [数据持久层 Data Storage Layer]
        DB_Helper("DBOpenHelper<br/>(数据库管家)")
        SQLite[("SQLite 数据库<br/>account.db")]
    end
    class DB_Helper,SQLite data

    %% --- 定义层级调用关系 (实线:强依赖/直接调用) ---
    UI_Activity -->|调用业务方法| DAO_Interfaces
    DAO_Interfaces --> DAO_Logic
    DAO_Logic -->|获取读写实例| DB_Helper
    DB_Helper -->|操作物理文件| SQLite

    %% --- 定义数据与辅助关系 (虚线:数据流向/弱关联) ---
    UI_Adapter -.->|绑定数据展示| UI_Layout
    
    %% 数据对象在层之间的流转
    UI_Activity -.->|数据封装与解析| Models
    Models -.->|ORM映射传输| DAO_Logic

    %% 应用子图样式
    class Layer1,Layer3,Layer4 subgraphStyle
```

### 3.2 典型业务数据流图

以 **“用户查询支出明细”** 这一核心场景为例，系统内部的数据流向如下：

1. **UI 发起请求**：用户在 `Showinfo` 界面点击“支出信息”按钮。
2. **调用 DAO**：`Showinfo` Activity 调用 `OutaccountDao.getScrollData(0, count)`。
3. **数据库查询**：`OutaccountDao` 内部通过 `SQLiteDatabase.rawQuery()` 执行 SELECT SQL 语句。
4. **数据映射**：
   - SQLite 返回原生 `Cursor` 对象。
   - DAO 层遍历 Cursor，将每一行数据实例化为一个 `Tb_outaccount` 对象。
   - 所有对象被装入 `List<Tb_outaccount>` 集合。
5. **返回结果**：DAO 层将 List 集合返回给 UI 层。
6. **界面渲染**：UI 层利用 `ArrayAdapter` 将 List 数据绑定到 `ListView` 上，最终呈现在用户眼前。

## 第四章 技术亮点

### 4.1 列表渲染性能优化：分页加载策略

针对作业要求中提到的“**无卡顿、无明显资源泄露**”的性能指标，本项目在数据查询模块进行了针对性优化。

- 痛点分析：随着用户使用时间的增长，收支记录可能累积至数千条。如果直接使用 SELECT * FROM table 一次性加载所有数据到内存，极易导致主线程阻塞（UI 卡顿）甚至触发 OOM 异常。

- 实现方案：在 Dao 层实现了基于游标的分页查询算法。通过 SQL 的 LIMIT 和 OFFSET 语法，系统实现了数据的按需加载 (Lazy Loading)。这种策略显著降低了内存峰值占用，确保了即使在海量数据场景下，列表滚动依然流畅丝滑。

  ```java
  // 代码片段示意 (OutaccountDao.java)
  public List<Tb_outaccount> getScrollData(int start, int count){
      // 利用 SQL 的 LIMIT 子句限制一次查询的数据量
      String sql = "select * from tb_outaccount limit ?, ?";
      cursor = db.rawQuery(sql, new String[]{String.valueOf(start), String.valueOf(count)});
      // ... 转换为 List
  }
  ```

### 4.2 防御性编程与数据完整性保障

为了防止“脏数据”导致应用崩溃，系统在数据入口处构建了多重防御机制。

- 日期格式强一致性：摒弃了传统的文本框输入日期，集成 `DatePickerDialog`。这从 UI 交互层面彻底杜绝了用户输入 2025-02-31 等非法日期格式的可能性，确保了数据库中 time 字段的绝对规范。
- 空指针异常防护：在 `AddOutaccount` 等录入页面，逻辑层在调用 DAO 写入之前，会通过 `if(!strInMoney.isEmpty())` 等语句进行严格的非空校验。只有通过校验的数据才会被提交至 SQLite，保证了数据库记录的完整性。

### 4.3 智能的冷启动逻辑

- 实现原理：

  在 Login Activity 中，系统并不只是简单地校验密码，而是先检查环境。

  ```java
  // 逻辑示意
  if (pwdDao.getCount() == 0) {
      // 数据库无密码记录 -> 判定为首次使用或未设防 -> 直接通行
      startActivity(new Intent(..., MainActivity.class));
  } else {
      // 数据库有记录 -> 启动密码校验逻辑
  }
  ```

- 技术优势：这种逻辑兼顾了用户体验与安全性。新用户无需繁琐设置即可直接体验核心功能，而有隐私需求的用户也能得到有效保护。