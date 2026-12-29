//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package GenCode.msgStructure;

import java.util.ArrayList;

public class ScopedMemberDescriptor {
    String name;
    String type;
    ArrayList<MemberDescriptor> members;

    public ScopedMemberDescriptor() {
    }

    public ScopedMemberDescriptor(String name, String type, ArrayList<MemberDescriptor> members) {
        this.name = name;
        this.type = type;
        this.members = members;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setMembers(ArrayList<MemberDescriptor> members) {
        this.members = members;
    }

    public void setType(String type) {

        this.type = type;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public ArrayList<MemberDescriptor> getMembers() {
        return this.members;
    }
}
