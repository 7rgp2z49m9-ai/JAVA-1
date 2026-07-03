# JAVA-1 学生信息管理系统

Java 高级开发实训项目，基于 Swing、Maven、MyBatis 和 Socket 实现。

## 功能

- 学生信息登录与管理
- 学生信息查询、新增、修改、删除
- MyBatis 数据库访问
- Socket 聊天窗口
- Maven 打包为可执行 jar，后续可通过 exe4j 生成 exe

## 运行说明

1. 启动 MySQL。
2. 执行 `xq-om/src/main/resources/sql/student_manager.sql`。
3. 按需修改 `xq-om/src/main/resources/db.properties` 中的数据库账号和密码。
4. 在 IDEA 中运行 `org.example.Main`。

默认登录账号：

```text
admin
```

默认登录密码：

```text
123456
```

## 打包

在 `xq-om` 目录执行：

```bash
mvn package
```

打包结果：

```text
xq-om/target/xq-om-1.0-SNAPSHOT-jar-with-dependencies.jar
```
