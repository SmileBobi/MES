package cn.com.pinai.core.extension.repository;

import cn.com.pinai.core.extension.ExtensionPointI;
import cn.com.pinai.core.extension.dto.ExtensionCoordinate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ExtensionRepository {

    private Map<ExtensionCoordinate, ExtensionPointI> extensionRepo = new HashMap<>();

    public ExtensionPointI put(ExtensionCoordinate extensionCoordinate, ExtensionPointI extensionPoint) {
        return this.extensionRepo.put(extensionCoordinate, extensionPoint);
    }

    public ExtensionPointI get(ExtensionCoordinate extensionCoordinate) {
        return this.extensionRepo.get(extensionCoordinate);
    }

}
