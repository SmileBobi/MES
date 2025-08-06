package cn.com.pinai.fm.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FmTaskTypeEnum {

    IMPORT(1), EXPORT(2);

    private final Integer type;

}
