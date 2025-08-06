package cn.com.pinai.sequence;

import cn.com.pinai.sequence.exception.SequenceException;

public interface Sequence {

    long nextValue(String name) throws SequenceException;

    long nextPrefixValue(String prefixName,String name);

}
