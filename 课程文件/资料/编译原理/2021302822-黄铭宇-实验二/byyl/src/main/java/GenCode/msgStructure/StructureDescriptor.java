//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package GenCode.msgStructure;

import java.util.ArrayList;

public class StructureDescriptor {
    String name;
    ArrayList<MemberDescriptor> members;
    ArrayList<ScopedMemberDescriptor> scopeMembers;
    boolean hasScoped;

    public StructureDescriptor(String name, ArrayList<MemberDescriptor> members, ArrayList<ScopedMemberDescriptor> scopeMembers, boolean hasScoped) {
        this.name = name;
        this.members = members;
        this.scopeMembers = scopeMembers;
        this.hasScoped = hasScoped;
    }

    public StructureDescriptor() {
        this.scopeMembers = null;
        this.members = null;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMembers(ArrayList<MemberDescriptor> members) {
        this.members = members;
    }

    public void setScopeMembers(ArrayList<ScopedMemberDescriptor> scopeMembers) {
        this.scopeMembers = scopeMembers;
    }

    public void setHasScoped(boolean hasScoped) {
        this.hasScoped = hasScoped;
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<MemberDescriptor> getMembers() {
        return this.members;
    }

    public ArrayList<ScopedMemberDescriptor> getScopeMembers() {
        return this.scopeMembers;
    }

    public boolean isHasScoped() {
        return this.hasScoped;
    }
}
