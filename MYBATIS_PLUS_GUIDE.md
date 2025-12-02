# 旅行预订系统 - MyBatis Plus 使用指南

## 项目概述
旅行预订系统是一个基于Spring Boot和MyBatis Plus的Web应用，用于管理旅行相关的预订信息，包括航班、酒店和大巴的预订。

## 技术栈
- Spring Boot 2.7.14
- MyBatis Plus 3.5.3.1
- MySQL
- Thymeleaf（前端模板）
- Lombok

## 项目结构
```
├── src/
│   ├── main/
│   │   ├── java/com/example/reservation/
│   │   │   ├── controller/      # 控制器层
│   │   │   ├── entity/          # 实体类
│   │   │   ├── repository/      # MyBatis Plus Mapper接口
│   │   │   ├── service/         # 服务层
│   │   │   └── ReservationSystemApplication.java  # 主应用类
│   │   └── resources/
│   │       ├── mapper/          # XML映射文件目录
│   │       ├── static/          # 静态资源
│   │       ├── templates/       # Thymeleaf模板
│   │       └── application.properties  # 配置文件
│   └── test/                    # 测试代码
├── pom.xml                      # Maven依赖
├── README.md                    # 项目说明
└── MYBATIS_PLUS_GUIDE.md        # MyBatis Plus使用指南
```

## 数据库配置

### MySQL配置
在`application.properties`中配置MySQL数据库连接：

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/reservation_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQL5InnoDBDialect

# MyBatis Plus Configuration
mybatis-plus.mapper-locations=classpath:mapper/*.xml
mybatis-plus.type-aliases-package=com.example.reservation.entity
mybatis-plus.configuration.map-underscore-to-camel-case=true
mybatis-plus.configuration.log-impl=org.apache.ibatis.logging.stdout.StdOutImpl
```

### 表结构
系统包含5个主要表：
1. **CUSTOMERS** - 存储客户信息
2. **FLIGHTS** - 存储航班信息
3. **HOTELS** - 存储酒店信息
4. **BUS** - 存储大巴信息
5. **RESERVATIONS** - 存储预订记录

详细的建表语句请参考`MYSQL_CONFIG.md`文件。

## MyBatis Plus核心用法

### 实体类注解
实体类使用MyBatis Plus的注解来映射数据库表：

```java
@Data
@TableName("FLIGHTS")
public class Flight {
    @TableId(value = "flightNum", type = IdType.INPUT)
    private String flightNum;
    
    @TableField("price")
    private int price;
    
    @TableField("numSeats")
    private int numSeats;
    
    @TableField("numAvail")
    private int numAvail;
    
    @TableField("FromCity")
    private String fromCity;
    
    @TableField("ArivCity")
    private String arivCity;
}
```

### Mapper接口
Mapper接口继承MyBatis Plus的`BaseMapper`，并添加自定义方法：

```java
@Mapper
public interface FlightRepository extends BaseMapper<Flight> {
    @Select("SELECT * FROM FLIGHTS WHERE FromCity = #{fromCity} AND ArivCity = #{arivCity}")
    List<Flight> findByFromCityAndArivCity(@Param("fromCity") String fromCity, @Param("arivCity") String arivCity);
}
```

### Service层使用
Service层调用MyBatis Plus的方法进行数据库操作：

```java
@Service
public class FlightService {
    @Autowired
    private FlightRepository flightRepository;
    
    public List<Flight> getAllFlights() {
        return flightRepository.selectList(null);
    }
    
    public Flight getFlightByNum(String flightNum) {
        return flightRepository.selectById(flightNum);
    }
    
    public Flight saveFlight(Flight flight) {
        if (flightRepository.selectById(flight.getFlightNum()) != null) {
            flightRepository.updateById(flight);
        } else {
            flightRepository.insert(flight);
        }
        return flight;
    }
    
    public void deleteFlight(String flightNum) {
        flightRepository.deleteById(flightNum);
    }
}
```

### 常用MyBatis Plus方法
- `selectList(null)` - 查询所有记录
- `selectById(id)` - 根据ID查询记录
- `insert(entity)` - 插入记录
- `updateById(entity)` - 根据ID更新记录
- `deleteById(id)` - 根据ID删除记录
- `selectOne(queryWrapper)` - 根据条件查询单条记录
- `selectList(queryWrapper)` - 根据条件查询多条记录
- `selectCount(queryWrapper)` - 根据条件统计记录数

## 系统功能

### 1. 航班管理
- 查询所有航班
- 根据航班号查询航班
- 根据出发城市和到达城市查询航班
- 添加/更新航班
- 删除航班
- 预订航班
- 取消航班预订

### 2. 酒店管理
- 查询所有酒店
- 根据位置查询酒店
- 添加/更新酒店
- 删除酒店
- 预订酒店
- 取消酒店预订

### 3. 大巴管理
- 查询所有大巴
- 根据位置查询大巴
- 添加/更新大巴
- 删除大巴
- 预订大巴
- 取消大巴预订

### 4. 客户管理
- 查询所有客户
- 根据客户名查询客户
- 添加/更新客户
- 删除客户

### 5. 预订管理
- 查询所有预订
- 根据预订号查询预订
- 根据客户名查询预订
- 根据预订类型查询预订
- 预订服务（航班/酒店/大巴）
- 取消预订
- 查询客户的旅行线路
- 检查预订线路的完整性

## 如何运行项目

1. 确保已安装Java 8或更高版本
2. 确保已安装MySQL数据库
3. 创建数据库并执行建表语句（参考MYSQL_CONFIG.md）
4. 更新application.properties中的MySQL连接信息
5. 运行项目：
   ```bash
   mvn spring-boot:run
   ```
6. 访问应用：http://localhost:8080

## 如何扩展系统

### 添加新实体
1. 创建实体类，使用MyBatis Plus注解
2. 创建Mapper接口，继承BaseMapper
3. 创建Service类，实现业务逻辑
4. 创建Controller类，提供API接口

### 添加自定义查询
1. 在Mapper接口中添加方法，使用@Select等注解
2. 或在mapper目录下创建XML映射文件

### 使用代码生成器
MyBatis Plus提供了代码生成器，可以快速生成实体类、Mapper接口、Service类等。项目中已添加了代码生成器依赖，可以根据需要使用。

## 注意事项

1. 数据库表名和字段名区分大小写
2. 确保实体类的属性名与数据库字段名一致，或使用@TableField注解指定映射关系
3. 使用事务时，在方法上添加@Transactional注解
4. 复杂查询建议使用XML映射文件

## 文档与资源

- MyBatis Plus官方文档：https://baomidou.com/guide/
- Spring Boot官方文档：https://spring.io/projects/spring-boot
- MySQL官方文档：https://dev.mysql.com/doc/