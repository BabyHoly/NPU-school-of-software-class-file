package symtab;

import java.util.ArrayList;

public class SymbolRegistry {
    public static final int SIZE = 211;
    public static final int SHIFT = 4;
    public SymbolChain[] symTable;

    public SymbolRegistry() {
        symTable = new SymbolChain[SIZE];
        for (int i = 0; i < SIZE; i++) {
            symTable[i] = new SymbolChain();  // 初始化所有槽位避免 null 检查
        }
    }

    public static int hash(String key) {
        int hashCode = 0;
        for (int i = 0; i < key.length(); i++) {
            hashCode = (hashCode << SHIFT) ^ key.charAt(i); // 使用异或增强哈希散列
            hashCode %= SIZE;
        }
        return hashCode;
    }

    public void insertST(SymbolEntry sn) {
        int hashCode = hash(sn.getName());
        symTable[hashCode].insertNode(sn);
    }

    public SymbolEntry lookupSt(SymbolEntry sn) {
        int hashCode = hash(sn.getName());
        return symTable[hashCode].findNode(sn);
    }

    public ArrayList<SymbolEntry> lookupAll(SymbolEntry sn) {
        ArrayList<SymbolEntry> ans = new ArrayList<>();
        for (SymbolChain sl : symTable) {
            if (sl != null) {
                ans.addAll(sl.findNodes(sn));
            }
        }
        return ans;
    }

    @Override
    public String toString() {
        StringBuilder syms = new StringBuilder();
        for (SymbolChain sl : symTable) {
            if (sl != null && sl.getHead().getNext() != null) {
                syms.append(sl.toString()).append("\n");
            }
        }
        return syms.toString();
    }
}
