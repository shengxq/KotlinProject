// 注意：必须是顶层函数（无 class 包裹），作为 Native 程序入口
fun main() {
    println("Windows 原生 EXE（不依赖 Java 环境）")
    println("Kotlin/Native 编译，直接运行！")

    // 可添加任意业务逻辑（支持 Kotlin 标准库、Native 兼容库）
    val message = "Hello Windows Native!"
    println("输出：$message")

    // 防止控制台一闪而过（Windows 控制台程序常用）
    println("\n按 Enter 键退出...")
    readLine()
}