package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "用户详情信息")
public class UserDetailOutInfo extends CommonOutput {

    private Long userId;

    private String username;

    private String status;

    private List<String> permissions;

    private List<String> roles;

    private EquipmentBindOutInfo equipmentOutInfo;
}
