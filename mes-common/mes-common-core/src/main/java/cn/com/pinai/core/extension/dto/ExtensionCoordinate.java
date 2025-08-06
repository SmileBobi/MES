package cn.com.pinai.core.extension.dto;

import lombok.Getter;

public class ExtensionCoordinate {

    private String extensionPointName;
    private String uniqueIdentity;

    @Getter
    private Class extensionPointClass;
    @Getter
    private BizScenario bizScenario;

    public ExtensionCoordinate(Class extPtClass, BizScenario bizScenario) {
        this.extensionPointClass = extPtClass;
        this.extensionPointName = extPtClass.getName();
        this.bizScenario = bizScenario;
        this.uniqueIdentity = bizScenario.getIdentity();
    }

    public static ExtensionCoordinate valueOf(Class extPtClass, BizScenario bizScenario) {
        return new ExtensionCoordinate(extPtClass, bizScenario);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        ExtensionCoordinate other = (ExtensionCoordinate) obj;
        if (uniqueIdentity == null) {
            if (other.uniqueIdentity != null) {
                return false;
            }
        } else if (!uniqueIdentity.equals(other.uniqueIdentity)) {
            return false;
        }
        if (extensionPointName == null) {
            if (other.extensionPointName != null) {
                return false;
            }
        } else if (!extensionPointName.equals(other.extensionPointName)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + (uniqueIdentity == null ? 0 : uniqueIdentity.hashCode());
        result = prime * result + (extensionPointName == null ? 0 : extensionPointName.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "ExtensionCoordinate [extensionPointName = " + extensionPointName + ", uniqueIdentity = " + uniqueIdentity;
    }
}
