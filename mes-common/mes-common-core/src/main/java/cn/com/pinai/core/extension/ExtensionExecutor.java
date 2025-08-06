package cn.com.pinai.core.extension;

import cn.com.pinai.core.exception.IllegalArgumentException;
import cn.com.pinai.core.extension.dto.BizScenario;
import cn.com.pinai.core.extension.dto.ExtensionCoordinate;
import cn.com.pinai.core.extension.repository.ExtensionRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;
import java.util.function.Function;

@Component
@Slf4j
public class ExtensionExecutor {

    @Autowired
    private ExtensionRepository extensionRepository;

    public <R, T> R execute(Class<T> targetClz, BizScenario bizScenario, Function<T, R> exeFunction) {
        T extension = locateExtension(targetClz, bizScenario);
        return exeFunction.apply(extension);
    }

    public <T> void executeVoid(Class<T> targetClz, BizScenario bizScenario, Consumer<T> exeFunction) {
        T extension = locateExtension(targetClz, bizScenario);
        exeFunction.accept(extension);
    }

    public <T> T getExtension(Class<T> targetClz, BizScenario bizScenario) {
        return locateExtension(targetClz, bizScenario);
    }

    private <Ext> Ext locateExtension(Class<Ext> targetClz, BizScenario bizScenario) {
        checkNull(bizScenario);

        Ext extension;

        log.debug("BizScenario in locateExtension is : {}", bizScenario.getIdentity());

        extension = firstTry(targetClz, bizScenario);
        if (extension != null) {
            return extension;
        }

        extension = defaultTry(targetClz, bizScenario);
        if (extension != null) {
            return extension;
        }

        throw new RuntimeException("Can not find extension with ExtensionPoint : "
                + targetClz + " BizScenario : " + bizScenario.getIdentity());
    }

    private <Ext> Ext firstTry(Class<Ext> targetClz, BizScenario bizScenario) {
        log.debug("First trying with {}", bizScenario.getIdentity());
        return locate(targetClz, bizScenario);
    }

    private <Ext> Ext defaultTry(Class<Ext> targetClz, BizScenario bizScenario) {
        log.debug("Default trying with {}", bizScenario.getIdentity());
        return locate(targetClz, BizScenario.newDefault());
    }

    private <Ext> Ext locate(Class<Ext> targetClz, BizScenario bizScenario) {
        return (Ext) extensionRepository.get(new ExtensionCoordinate(targetClz, bizScenario));
    }

    private void checkNull(BizScenario bizScenario) {
        if (bizScenario == null) {
            throw new IllegalArgumentException("BizScenario can not be null for extension");
        }
    }


}
