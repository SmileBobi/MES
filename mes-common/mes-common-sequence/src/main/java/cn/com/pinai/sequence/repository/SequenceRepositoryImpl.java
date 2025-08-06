package cn.com.pinai.sequence.repository;

import cn.com.pinai.sequence.database.ShardSequenceDO;
import cn.com.pinai.sequence.mapper.ShardSequenceMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Repository
public class SequenceRepositoryImpl implements SequenceRepository {
    @Resource
    private ShardSequenceMapper shardSequenceMapper;

    @Override
    public Long selectCurrentValue(String name) {
        LambdaQueryWrapper<ShardSequenceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ShardSequenceDO::getName, name);
        ShardSequenceDO shardSequenceDO = shardSequenceMapper.selectOne(queryWrapper);
        return shardSequenceDO == null ? null : shardSequenceDO.getValue();
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public boolean insert(String name) {
        ShardSequenceDO shardSequenceDO = new ShardSequenceDO();
        shardSequenceDO.setName(name);
        shardSequenceDO.setValue(0L);
        shardSequenceDO.setUpdateTime(new Date());
        return shardSequenceMapper.insert(shardSequenceDO) > 0;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = Exception.class)
    public boolean updateCurrentValue(String name, Long oldValue, Long newValue) {
        LambdaUpdateWrapper<ShardSequenceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ShardSequenceDO::getName, name);
        updateWrapper.eq(ShardSequenceDO::getValue, oldValue);
        updateWrapper.set(ShardSequenceDO::getValue, newValue);
        return shardSequenceMapper.update(null, updateWrapper) > 0;
    }

    @Override
    public boolean resetVal(String name) {
        LambdaUpdateWrapper<ShardSequenceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ShardSequenceDO::getName, name);
        updateWrapper.set(ShardSequenceDO::getValue, 0L);
        updateWrapper.set(ShardSequenceDO::getUpdateTime, new Date());
        return shardSequenceMapper.update(null, updateWrapper) > 0;
    }

    @Override
    public boolean batchResetVal(List<String> valList) {
        LambdaUpdateWrapper<ShardSequenceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.in(ShardSequenceDO::getName, valList);
        updateWrapper.set(ShardSequenceDO::getValue, 0L);
        updateWrapper.set(ShardSequenceDO::getUpdateTime, new Date());
        return shardSequenceMapper.update(null, updateWrapper) > 0;
    }
}
