package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CustomSwitchEntity;

import java.util.List;

public interface CustomSwitchRepository {

    boolean add(CustomSwitchEntity CustomSwitchEntity);

    boolean edit(CustomSwitchEntity CustomSwitchEntity);

    boolean edit(String category, String status);

    CustomSwitchEntity getOneByCategory(String category);

    List<CustomSwitchEntity> listAll();
}