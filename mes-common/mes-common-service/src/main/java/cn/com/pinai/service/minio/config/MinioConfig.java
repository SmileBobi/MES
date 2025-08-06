package cn.com.pinai.service.minio.config;

import cn.com.pinai.service.minio.prop.MinioProperties;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class MinioConfig {

    @Autowired
    private MinioProperties minioProperties;

    @Bean
    public MinioClient minioClient() {
        MinioClient client = MinioClient.builder()
                .endpoint(minioProperties.getEndpoint())
                .credentials(minioProperties.getAccessKey(), minioProperties.getSecretKey())
                .build();
        // 创建默认存储桶
        try {
            boolean bucketExists = client.bucketExists(BucketExistsArgs.builder().bucket(minioProperties.getBucket()).build());
            if (!bucketExists) {
                client.makeBucket(MakeBucketArgs.builder().bucket(minioProperties.getBucket()).build());
            }
        } catch (Exception e) {
            log.error("创建 bucket 失败，bucket : {}", minioProperties.getBucket());
        }
        return client;
    }

    @Bean(name = "minioClient24")
    public MinioClient minioClient24() {
        //正式环境
        MinioClient client = MinioClient.builder()
                .endpoint("http://192.168.202.224:9090")
                .credentials("admin", "12345678")
                .build();
        //测试环境
//                MinioClient client = MinioClient.builder()
//                .endpoint("http://192.168.202.225:29000")
//                .credentials("admin", "P1n@i_mes_minio")
//                .build();
        return client;
    }

}
