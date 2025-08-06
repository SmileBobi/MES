package cn.com.pinai.generator;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class Template {
    private String classNameKey;
    private String classNameSuffix;
    private String packageNameKey;
    private String packageNameSuffix;
    private String pathKey;
    private String pathSuffix;
    private String templateName;
}
