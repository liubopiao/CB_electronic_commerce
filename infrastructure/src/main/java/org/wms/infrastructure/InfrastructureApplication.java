package org.wms.infrastructure;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
// 扫描所有模块的包
@ComponentScan({"org.wms.modules", "org.wms.system", "org.wms.common"})
@MapperScan({"org.wms.modules.**.mapper", "org.wms.system.**.mapper"})
public class InfrastructureApplication {

    public static void main(String[] args) {
        SpringApplication.run(InfrastructureApplication.class, args);
    }

}
