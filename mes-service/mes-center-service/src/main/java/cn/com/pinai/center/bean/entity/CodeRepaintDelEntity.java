package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
* <p>
* 序列号重绘表
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CodeRepaintDelEntity extends ObjectEntity {

    private List<CodeRepaintEntity> codeRepaints;

}