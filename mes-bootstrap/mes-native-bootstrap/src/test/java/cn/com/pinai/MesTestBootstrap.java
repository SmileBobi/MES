package cn.com.pinai;

import cn.com.pinai.service.helper.IdGenerator;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
@Slf4j
public class MesTestBootstrap {

    @Resource
    private IdGenerator idGenerator;

    @Test
    public void generatorPackageCode() {
    }

}
