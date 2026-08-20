# HelloKotlin

一个基于 Kotlin 的 Android 应用项目，包含专门的 Kotlin 试验模块

## 项目概览

HelloKotlin 是一个使用 Kotlin 和现代 Android 开发实践构建的 Android 应用程序。该项目包含两个主要模块：
- `app`：主 Android 应用模块
- `Kotlin-playground`：独立的 Kotlin 试验模块，用于学习和实验

## 技术栈

- **平台**：Android
- **语言**：Kotlin
- **构建系统**：Gradle
- **IDE**：Android Studio（推荐）
- **JVM 目标**：Java 11 / Kotlin JVM 11

## 模块详情

### App 模块 (`app`) - Android 应用主模块
主 Android 应用模块具有以下特性：
- 包名：`com.example.hellokotlin`
- 编译 SDK：36（API 级别 1）
- 最低 SDK：24
- 目标 SDK：36
- **MainActivity 作为应用程序启动界面**，显示默认 UI

关键依赖包括：
- AndroidX Core KTX
- AndroidX AppCompat
- Material Design 组件
- AndroidX Activity
- ConstraintLayout

### Kotlin Playground 模块 (`Kotlin-playground`) - 独立 Kotlin 试验模块
一个独立的 Kotlin JVM 模块，专为**独立的 Kotlin main 函数实验**而设计：
- 作为 Java 库构建，支持 Kotlin JVM
- JVM 目标：Java 11
- 包含独立的 `main()` 函数，可在 Android 上下文之外直接执行
- 适合在隔离环境中测试 Kotlin 语言特性、算法或工具函数

## 构建与运行

### 对于 Android 应用 (`app`)：
1. 在 Android Studio 中打开项目
2. 使用 Gradle 构建项目：
   ```bash
   ./gradlew assembleDebug
   ```
3. 在 Android 模拟器或物理设备上运行：
   - 在 Android Studio 中：点击 "Run" 按钮（绿色三角形）
   - 从命令行：
     ```bash
     ./gradlew installDebug
     ```

### 对于 Kotlin Playground (`Kotlin-playground`)：
1. 该模块可作为独立的 Kotlin 应用程序运行
2. 从 Android Studio 或通过 Gradle 执行 main 函数：
   ```bash
   ./gradlew :Kotlin-playground:run
   ```

## 项目结构

```
repo-1/
├── app/                    # Android 应用模块
│   ├── build.gradle.kts    # 模块构建配置
│   └── src/
│       └── main/
│           ├── java/       # Kotlin 源代码
│           │   └── com/example/hellokotlin/
│           │       └── MainActivity.kt
│           └── res/        # 资源文件（布局、drawable、values）
├── Kotlin-playground/      # 独立 Kotlin 模块
│   ├── build.gradle.kts    # 模块构建配置
│   └── src/
│       └── main/
│           ── java/       # Kotlin 源代码
├── build.gradle.kts        # 根项目构建配置
├── settings.gradle.kts     # 项目设置和模块包含
├── gradle.properties       # Gradle 属性
└── gradlew                 # Gradle 包装脚本
```

## 入门指南

1. 克隆仓库
2. 在 Android Studio 中打开（推荐）
3. 同步 Gradle 依赖
4. 构建并运行 app 模块

对于贡献者：请遵循项目风格指南中定义的标准 Kotlin 和 Android 编码规范。