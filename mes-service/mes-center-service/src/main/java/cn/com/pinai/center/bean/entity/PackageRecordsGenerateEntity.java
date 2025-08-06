package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PackageRecordsGenerateEntity {

    private String materialCode;

    private Integer packageCapacity;

    private LocalDate packageDate;
}
