# 旅行预订系统接口文档

## 项目简介

这是一个基于Spring Boot开发的旅行预订系统，支持航班、酒店、大巴的预订管理功能。系统提供了完整的RESTful API接口，用于管理基础数据、处理预订请求以及查询旅行线路。

## 技术栈

- **后端框架**: Spring Boot 3.1.0
- **持久层**: MyBatis Plus
- **数据库**: MySQL
- **前端**: HTML5, Bootstrap 5, JavaScript
- **构建工具**: Maven

## 数据模型

### 1. 航班 (FLIGHTS)
```java
@Data
@TableName("FLIGHTS")
public class Flight {
    @TableId(value = "flightNum", type = IdType.INPUT)
    private String flightNum;    // 航班号
    @TableField("price")
    private int price;          // 价格
    @TableField("numSeats")
    private int numSeats;       // 总座位数
    @TableField("numAvail")
    private int numAvail;       // 可用座位数
    @TableField("FromCity")
    private String fromCity;    // 出发城市
    @TableField("ArivCity")
    private String arivCity;    // 到达城市
}
```

### 2. 酒店 (HOTELS)
```java
@Data
@TableName("HOTELS")
public class Hotel {
    @TableId(value = "location", type = IdType.INPUT)
    private String location;    // 位置
    @TableField("price")
    private int price;          // 价格
    @TableField("numRooms")
    private int numRooms;       // 总房间数
    @TableField("numAvail")
    private int numAvail;       // 可用房间数
}
```

### 3. 大巴 (BUS)
```java
@Data
@TableName("BUS")
public class Bus {
    @TableId(value = "location", type = IdType.INPUT)
    private String location;    // 位置
    @TableField("price")
    private int price;          // 价格
    @TableField("numBus")
    private int numBus;         // 总车辆数
    @TableField("numAvail")
    private int numAvail;       // 可用车辆数
}
```

### 4. 客户 (CUSTOMERS)
```java
@Data
@TableName("CUSTOMERS")
public class Customer {
    @TableId(value = "custName", type = IdType.INPUT)
    private String custName;    // 客户姓名
    @TableField("custID")
    private String custID;      // 客户ID
}
```

### 5. 预订 (RESERVATIONS)
```java
@Data
@TableName("RESERVATIONS")
public class Reservation {
    @TableId(value = "resvKey", type = IdType.INPUT)
    private String resvKey;     // 预订关键字
    @TableField("custName")
    private String custName;    // 客户姓名
    @TableField("resvType")
    private int resvType;       // 预订类型 (1:航班, 2:酒店, 3:大巴)
}
```

## API接口说明

### 1. 航班管理接口

#### 获取所有航班
- **URL**: `/api/flights`
- **Method**: GET
- **Response**: `List<Flight>`

#### 根据航班号获取航班
- **URL**: `/api/flights/{flightNum}`
- **Method**: GET
- **Response**: `Flight`

#### 根据航线搜索航班
- **URL**: `/api/flights/search?fromCity={fromCity}&arivCity={arivCity}`
- **Method**: GET
- **Response**: `List<Flight>`

#### 创建航班
- **URL**: `/api/flights`
- **Method**: POST
- **Request Body**: `Flight`
- **Response**: `Flight`

#### 更新航班
- **URL**: `/api/flights/{flightNum}`
- **Method**: PUT
- **Request Body**: `Flight`
- **Response**: `Flight`

#### 删除航班
- **URL**: `/api/flights/{flightNum}`
- **Method**: DELETE
- **Response**: `void`

### 2. 酒店管理接口

#### 获取所有酒店
- **URL**: `/api/hotels`
- **Method**: GET
- **Response**: `List<Hotel>`

#### 根据位置获取酒店
- **URL**: `/api/hotels/{location}`
- **Method**: GET
- **Response**: `Hotel`

#### 创建酒店
- **URL**: `/api/hotels`
- **Method**: POST
- **Request Body**: `Hotel`
- **Response**: `Hotel`

#### 更新酒店
- **URL**: `/api/hotels/{location}`
- **Method**: PUT
- **Request Body**: `Hotel`
- **Response**: `Hotel`

#### 删除酒店
- **URL**: `/api/hotels/{location}`
- **Method**: DELETE
- **Response**: `void`

### 3. 大巴管理接口

#### 获取所有大巴
- **URL**: `/api/buses`
- **Method**: GET
- **Response**: `List<Bus>`

#### 根据位置获取大巴
- **URL**: `/api/buses/{location}`
- **Method**: GET
- **Response**: `Bus`

#### 创建大巴
- **URL**: `/api/buses`
- **Method**: POST
- **Request Body**: `Bus`
- **Response**: `Bus`

#### 更新大巴
- **URL**: `/api/buses/{location}`
- **Method**: PUT
- **Request Body**: `Bus`
- **Response**: `Bus`

#### 删除大巴
- **URL**: `/api/buses/{location}`
- **Method**: DELETE
- **Response**: `void`

### 4. 客户管理接口

#### 获取所有客户
- **URL**: `/api/customers`
- **Method**: GET
- **Response**: `List<Customer>`

#### 根据姓名获取客户
- **URL**: `/api/customers/{custName}`
- **Method**: GET
- **Response**: `Customer`

#### 创建客户
- **URL**: `/api/customers`
- **Method**: POST
- **Request Body**: `Customer`
- **Response**: `Customer`

#### 更新客户
- **URL**: `/api/customers/{custName}`
- **Method**: PUT
- **Request Body**: `Customer`
- **Response**: `Customer`

#### 删除客户
- **URL**: `/api/customers/{custName}`
- **Method**: DELETE
- **Response**: `void`

### 5. 预订管理接口

#### 获取所有预订
- **URL**: `/api/reservations`
- **Method**: GET
- **Response**: `List<Reservation>`

#### 根据客户获取预订
- **URL**: `/api/reservations/customer/{custName}`
- **Method**: GET
- **Response**: `List<Reservation>`

#### 根据类型获取预订
- **URL**: `/api/reservations/type/{resvType}`
- **Method**: GET
- **Response**: `List<Reservation>`

#### 创建预订
- **URL**: `/api/reservations`
- **Method**: POST
- **Request Body**: `ReservationRequest`
- **Response**: `Reservation`

```json
// ReservationRequest
{
    "custName": "张三",
    "resvType": 1,
    "resvKey": "CA1234"
}
```

#### 取消预订
- **URL**: `/api/reservations/{id}`
- **Method**: DELETE
- **Response**: `void`

### 6. 旅行线路接口

#### 获取客户旅行线路
- **URL**: `/api/reservations/route/{custName}`
- **Method**: GET
- **Response**: `List<Reservation>`

#### 检查线路完整性
- **URL**: `/api/reservations/route/{custName}/check`
- **Method**: GET
- **Response**: `Boolean`

## 系统功能

1. **基础数据管理**: 支持航班、酒店、大巴、客户的增删改查操作
2. **预订管理**: 支持预订航班、酒店、大巴，以及取消预订
3. **查询功能**: 支持查询所有基础数据和预订信息
4. **旅行线路**: 支持查询客户的完整旅行线路
5. **线路完整性检查**: 自动检查旅行线路是否完整
6. **资源可用检查**: 预订时自动检查资源可用性并更新可用数量
7. **事务管理**: 确保预订操作的原子性，避免资源冲突

## 前端页面

系统提供了以下前端页面：

- **首页**: `/` - 系统主入口
- **航班管理**: `/flights.html` - 航班的增删改查
- **酒店管理**: `/hotels.html` - 酒店的增删改查
- **大巴管理**: `/buses.html` - 大巴的增删改查
- **客户管理**: `/customers.html` - 客户的增删改查
- **预订管理**: `/reservations.html` - 预订的创建和管理
- **旅行线路**: `/routes.html` - 旅行线路查询和完整性检查

## 运行方式

### 1. 数据库准备
- 确保MySQL服务已安装并启动
- 执行项目根目录下的 `CREATE_TABLES.sql` 文件创建数据库和表结构
- 或手动执行以下步骤：
  1. 连接MySQL：`mysql -u root -p`
  2. 创建数据库：`CREATE DATABASE reservation_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;`
  3. 使用数据库：`USE reservation_db;`
  4. 执行 `CREATE_TABLES.sql` 中的建表语句

### 2. 配置修改
- 打开 `src/main/resources/application.properties`
- 修改数据库连接信息：
  ```properties
  spring.datasource.username=root
  spring.datasource.password=your_password
  ```

### 3. 项目运行
1. 使用Maven构建项目：`mvn clean compile`
2. 运行Spring Boot应用：`mvn spring-boot:run`
3. 访问系统：`http://localhost:8080`

## 注意事项

1. 系统使用MySQL数据库，数据持久化存储
2. 所有API接口支持JSON格式的数据交互
3. 前端页面使用响应式设计，支持各种设备访问
4. 预订操作会自动更新对应资源的可用数量
5. 取消预订会自动释放对应资源的可用数量
6. 确保数据库服务正常运行且配置正确
7. 首次运行请先执行建表SQL语句

## 联系信息

如有问题，请联系系统管理员。