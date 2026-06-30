## 本项目完整源码是收费的  接毕业设计和论文

### 作者微信：grapro666 QQ：3642795578 (支持部署调试、支持代做毕设)

### 接javaweb、python、小程序、H5、APP、各种管理系统、单片机、嵌入式等开发

### 选题+开题报告+任务书+程序定制+安装调试+论文+答辩ppt

**博客地址：
[https://blog.csdn.net/2303_76227485/article/details/161594450](https://blog.csdn.net/2303_76227485/article/details/161594450)**

**视频演示：
[https://www.bilibili.com/video/BV148Vd6TEwV/](https://www.bilibili.com/video/BV148Vd6TEwV/)**

**毕业设计所有选题地址：
[https://github.com/codegitpro/allProject](https://github.com/codegitpro/allProject)**

## 基于Java+Springboot+vue3的物流配送管理系统(源代码+数据库)

## 项目编号：276

## 一、系统介绍
本项目前后端分离(可以改为ssm版本)，分为用户、司机、物流工作人员、管理员4种角色
### 1、用户：
- 注册、登录、快递下单、支付、物流查看、订单查看、服务评价、百度地图引入、在线咨询、留言、个人信息、密码修改
### 2、司机：
- 快递接单配送
### 3、物流工作人员：
- 数据大屏：配送订单总数、服务评价总数、订单金额统计柱状图、配送状态统计饼状图、评价分数柱状图、出库数量柱状图、货物入库数量折线图
- 司机管理、配送货物管理、配送订单管理、配送信息管理、服务评价管理、仓库管理(出库、入库、盘点)、出库管理、入库管理、盘点管理、留言板管理
### 4、管理员：
- 物流工作人员全部功能、用户管理、物流人员管理、新闻资讯管理、友情链接管理、网站介绍管理、轮播图管理、操作日志管理
### 5、亮点：
- 使用aop切面记录操作日志，方便排查问题
- 后台首页大屏使用echarts图表统计，更直观的看出系统的运行数据。
## 二、所用技术
后端技术栈：

- Springboot
- mybatisPlus
- Mysql
- Maven

前端技术栈：

- Vue3
- Vue-router
- axios
- elementPlus
- echarts

## 三、环境介绍
基础环境 :IDEA/eclipse, JDK1.8, Mysql5.7及以上, Maven3.6, node14, navicat

所有项目以及源代码本人均调试运行无问题 可支持远程调试运行

## 四、页面截图
### 1、用户：
![contents](./picture/picture1.png)
![contents](./picture/picture2.png)
![contents](./picture/picture3.png)
![contents](./picture/picture4.png)
![contents](./picture/picture5.png)
![contents](./picture/picture6.png)
![contents](./picture/picture7.png)
![contents](./picture/picture8.png)
![contents](./picture/picture9.png)
![contents](./picture/picture10.png)
![contents](./picture/picture11.png)
![contents](./picture/picture12.png)
![contents](./picture/picture13.png)
![contents](./picture/picture14.png)
![contents](./picture/picture15.png)
![contents](./picture/picture16.png)
![contents](./picture/picture17.png)
### 2、司机：
![contents](./picture/picture18.png)
![contents](./picture/picture19.png)
![contents](./picture/picture20.png)
### 3、物流工作人员：
![contents](./picture/picture21.png)
![contents](./picture/picture22.png)
![contents](./picture/picture23.png)
![contents](./picture/picture24.png)
![contents](./picture/picture25.png)
![contents](./picture/picture26.png)
![contents](./picture/picture27.png)
![contents](./picture/picture28.png)
![contents](./picture/picture29.png)
![contents](./picture/picture30.png)
![contents](./picture/picture31.png)
![contents](./picture/picture32.png)
![contents](./picture/picture33.png)
![contents](./picture/picture34.png)
![contents](./picture/picture35.png)
![contents](./picture/picture36.png)
![contents](./picture/picture37.png)
![contents](./picture/picture38.png)
### 4、管理员：
![contents](./picture/picture39.png)
![contents](./picture/picture40.png)
![contents](./picture/picture41.png)
![contents](./picture/picture42.png)
![contents](./picture/picture43.png)
![contents](./picture/picture44.png)
![contents](./picture/picture45.png)
![contents](./picture/picture46.png)
## 五、浏览地址

前台地址：http://localhost:8082

用户账号密码：用户1/123456

后台地址：http://localhost:8081

司机账号密码：driver001/123456

物流工作人员账号密码：worker001/123456

管理员账户密码：admin/admin

## 六、部署教程
1. 使用Navicat或者其它工具，在mysql中创建对应名称的数据库，并执行项目的sql文件

2. 使用IDEA/Eclipse导入server_code项目，若为maven项目请选择maven，等待依赖下载完成

3. 修改application.yml里面的数据库配置,src/main/java/com/SpringbootSchemaApplication.java启动后端项目

4. vscode或idea打开client_code前台项目

5. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run serve,执行成功后会显示访问地址

6. vscode或idea打开manage_code后台项目

7. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run serve,执行成功后会显示访问地址

