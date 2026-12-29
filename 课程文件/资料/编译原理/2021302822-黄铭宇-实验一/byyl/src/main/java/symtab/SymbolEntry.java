package symtab;

public class SymbolEntry {
    private String name;
    private String type;
    private String moduleName;
    private String structName;
    private String val;
    private SymbolEntry next;

    public SymbolEntry() {
        this(null, null, null, null, null);
    }

    public SymbolEntry(String name, String type, String moduleName, String structName, String val) {
        setName(name);
        setType(type);
        setModuleName(moduleName);
        setStructName(structName);
        setVal(val);
        this.next = null;
    }

    @Override
    public String toString() {
        return String.format("Module: %s | Struct: %s | Type: %s | Name: %s | Val: %s",
                moduleName != null ? moduleName : "None",
                structName != null ? structName : "None",
                type != null ? type : "None",
                name != null ? name : "None",
                val != null ? val : "None");
    }

    public void setName(String name) {
        this.name = name != null ? name : this.name;
    }

    public void setType(String type) {
        this.type = type != null ? type : this.type;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName != null ? moduleName : this.moduleName;
    }

    public void setStructName(String structName) {
        this.structName = structName != null ? structName : this.structName;
    }

    public void setVal(String val) {
        this.val = val != null ? val : this.val;
    }

    public void setNext(SymbolEntry next) {
        this.next = next;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getStructName() {
        return structName;
    }

    public String getVal() {
        return val;
    }

    public SymbolEntry getNext() {
        return next;
    }
}
