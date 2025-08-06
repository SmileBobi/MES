package cn.com.pinai.service.relation;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class Condition implements Serializable {

    private String key;

    private Object value;

}
