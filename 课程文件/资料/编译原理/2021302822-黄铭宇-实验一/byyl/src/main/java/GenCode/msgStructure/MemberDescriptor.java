//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package GenCode.msgStructure;

public class MemberDescriptor {
    public String type;
    public String name;
    public String val;
    public boolean hasVal;
    public boolean isArray;
    public String valNum;
    public boolean isString;
    public String upperType;

    public MemberDescriptor(String type, String name, String val, boolean hasVal, boolean isArray, String valNum, boolean isString) {
        this.type = type;
        this.name = name;
        this.val = val;
        this.hasVal = hasVal;
        this.isArray = isArray;
        this.valNum = valNum;
        this.isString = isString;
    }

    public MemberDescriptor() {
    }

    public void setType(String type) {
        this.type = type;
        this.upperType = type.toUpperCase();
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setVal(String val) {

        this.val = val;
    }

    public void setHasVal(boolean hasVal) {

        this.hasVal = hasVal;
    }

    public void setArray(boolean array) {

        this.isArray = array;
    }

    public void setValNum(String valNum) {

        this.valNum = valNum;
    }

    public void setString(boolean string) {

        this.isString = string;
    }
}
