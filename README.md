# 学生宿舍设备报修系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/51303) · [GitHub](https://github.com/ouyangxiaobai/dorm-repairs-ssm) · [Gitee](https://gitee.com/asdfasdasdfe/dorm-repairs-ssm)

学生从宿舍报修门户提交故障，管理端维护楼栋、设备分类和报修记录。可从 BrokenController 查看业务处理，从 BuildingsController 查看楼栋维护。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 报修门户

![报修门户](docs/1.png)

### 用户入口

![用户入口](docs/2.png)

### 信息填写

![信息填写](docs/3.png)

### 后台处理表单

![后台处理表单](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 10 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE ssm_ssbxxt CHARACTER SET utf8mb4;
USE ssm_ssbxxt;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8 和 Tomcat 8.5，将 src 设为源码目录，web 设为站点根目录。编辑 [Spring 数据源](src/springmvc-servlet.xml) 中的 url、username 和 password。用户及后台入口分别位于 users 和 admin 目录。

建议使用隔离的 JDK 8、Tomcat 8.5 和 MySQL 5.7 环境。按文末清单补齐有权使用的依赖，将业务依赖放入 WEB-INF/lib。Servlet 和 JSP API 由容器提供。

若 Tomcat 使用 8080 端口，部署上下文设为 `/ssm_ssbxxt`，访问 `http://localhost:8080/ssm_ssbxxt/`。
请勿将本机数据库口令提交到仓库。

## 功能检查

配置一栋测试楼和设备类型，提交一张模拟故障单。后台查看故障描述，更新处理状态，再回用户端核对。

## 原工程依赖清单

下列文件名从原工程提取，仅用于定位依赖，不包含二进制文件。旧工程可能同时保留同一组件的多个版本，部署前请核对兼容性。

~~~text
cglib-3.2.5.jar
classes12.jar
com.springsource.org.aopalliance-1.0.0.jar
com.springsource.org.aspectj.weaver-1.6.8.RELEASE.jar
commons-collections-3.1.jar
commons-dbcp2-2.4.0.jar
commons-fileupload-1.2.2.jar
commons-io-1.3.2.jar
commons-lang3-3.1.jar
commons-logging-1.2.jar
commons-pool2-2.4.2.jar
commons-util-1.0.0.jar
fastjson-1.2.35.jar
jackson-annotations-2.8.0.jar
jackson-core-2.8.5.jar
jackson-core-asl-1.9.13.jar
jackson-databind-2.8.5.jar
jackson-mapper-asl-1.9.13.jar
jcommon-1.0.12.jar
jstl.jar
jta-1.1.jar
jtds1.2.jar
jxl.jar
log4j-1.2.16.jar
mybatis-3.4.5.jar
mybatis-spring-1.3.1.jar
mysql-connector-java-5.1.47.jar
mysql-connector-java-8.0.15.jar
org.json.jar
servlet-api.jar
spring-aop-4.3.0.RELEASE.jar
spring-aspects-4.3.0.RELEASE.jar
spring-beans-4.3.0.RELEASE.jar
spring-context-4.3.0.RELEASE.jar
spring-context-support-4.3.0.RELEASE.jar
spring-core-4.3.0.RELEASE.jar
spring-expression-4.3.0.RELEASE.jar
spring-instrument-4.3.0.RELEASE.jar
spring-instrument-tomcat-4.3.0.RELEASE.jar
spring-jdbc-4.3.0.RELEASE.jar
spring-jms-4.3.0.RELEASE.jar
spring-messaging-4.3.0.RELEASE.jar
spring-orm-4.3.0.RELEASE.jar
spring-oxm-4.3.0.RELEASE.jar
spring-test-4.3.0.RELEASE.jar
spring-tx-4.3.0.RELEASE.jar
spring-web-4.3.0.RELEASE.jar
spring-webmvc-4.3.0.RELEASE.jar
spring-webmvc-portlet-4.3.0.RELEASE.jar
spring-websocket-4.3.0.RELEASE.jar
standard.jar
~~~

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
