package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ShiftsDO;
import cn.com.pinai.center.bean.entity.ShiftsEntity;
import cn.com.pinai.center.converter.ShiftsConverter;
import cn.com.pinai.center.mapper.ShiftsMapper;
import cn.com.pinai.center.repository.ShiftsRepository;
import cn.com.pinai.core.helper.DateHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author ljz
 */
@Repository
public class ShiftsRepositoryImpl extends ServiceImpl<ShiftsMapper, ShiftsDO> implements ShiftsRepository {

    @Resource
    private ShiftsConverter shiftsConverter;

    @Resource
    private ShiftsMapper shiftsMapper;

    @Value("${spring.shardingsphere.datasource.master.driver-class-name}")
    private String driverClassName;

    @Value("${spring.shardingsphere.datasource.master.jdbc-url}")
    private String jdbcUrl;

    @Value("${spring.shardingsphere.datasource.master.username}")
    private String userName;

    @Value("${spring.shardingsphere.datasource.master.password}")
    private String password;


    @Override
    public boolean edit(ShiftsEntity entity) {
        LambdaUpdateWrapper<ShiftsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ShiftsDO::getShiftDate, entity.getShiftDate());
        updateWrapper.eq(ShiftsDO::getShiftCategory, entity.getShiftCategory());
        updateWrapper.set(ShiftsDO::getShiftType, entity.getShiftType());
        updateWrapper.set(ShiftsDO::getMaterialCode, entity.getMaterialCode());
        updateWrapper.set(ShiftsDO::getUpdateTime, new Date());
        return super.update(updateWrapper);
    }

    @Override
    public ShiftsEntity findByDate(LocalDate date, String shiftCategory) {
        LambdaQueryWrapper<ShiftsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShiftsDO::getShiftDate, date);
        queryWrapper.eq(ShiftsDO::getShiftCategory, shiftCategory);
        return shiftsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ShiftsEntity> listByDates(LocalDate startDate, LocalDate endDate, String shiftCategory) {
        return shiftsMapper.listByDates(startDate, endDate, shiftCategory);
    }

    @Override
    public List<Map<String, Object>> selectShiftsByYearAndMonth(int year, int month) {
        return shiftsMapper.selectShiftsByYearAndMonth(year, month);
    }

    @Override
    public void callGenerateShifts(int year, int month) {
        this.generateShifts(year, month);
    }

    public void generateShifts(int year, int month) {
        Connection connection = null;
        CallableStatement callableStatement = null;

        try {
            // 加载驱动
            Class.forName(driverClassName);
            // 建立连接
            connection = DriverManager.getConnection(jdbcUrl, userName, password);
            // 使用 CallableStatement 调用存储过程
            String sql = "{CALL sp_generate_shifts(?, ?)}";
            callableStatement = connection.prepareCall(sql);
            // 设置参数
            callableStatement.setInt(1, year);
            callableStatement.setInt(2, month);
            // 执行存储过程
            callableStatement.execute();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            // 关闭资源
            try {
                if (callableStatement != null) {
                    callableStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public ShiftsEntity getOneByDateAndCategory(Date shiftDate, String shiftCategory) {
        LambdaQueryWrapper<ShiftsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShiftsDO::getShiftDate, DateHelper.asLocalDate(shiftDate));
        queryWrapper.eq(ShiftsDO::getShiftCategory, shiftCategory);
        return shiftsConverter.doToEntity(super.getOne(queryWrapper));
    }
}
