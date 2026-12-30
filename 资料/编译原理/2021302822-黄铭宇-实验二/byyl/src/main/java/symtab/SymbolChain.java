package symtab;

import java.util.ArrayList;
import java.util.Objects;

public class SymbolChain {
    private SymbolEntry head = new SymbolEntry();

    public SymbolChain() {
    }

    public void insertNode(SymbolEntry sn) {
        sn.setNext(head.getNext());
        head.setNext(sn);
    }

    public SymbolEntry getHead() {
        return head;
    }

    public SymbolEntry findNode(SymbolEntry toFind) {
        SymbolEntry current = head.getNext();
        while (current != null) {
            if (matches(current, toFind)) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }

    public ArrayList<SymbolEntry> findNodes(SymbolEntry toFind) {
        ArrayList<SymbolEntry> results = new ArrayList<>();
        SymbolEntry current = head.getNext();
        while (current != null) {
            if (matches(current, toFind)) {
                results.add(current);
            }
            current = current.getNext();
        }
        return results;
    }

    private boolean matches(SymbolEntry node, SymbolEntry toFind) {
        return (toFind.getName() == null || Objects.equals(node.getName(), toFind.getName())) &&
                (toFind.getModuleName() == null || Objects.equals(node.getModuleName(), toFind.getModuleName())) &&
                (toFind.getStructName() == null || Objects.equals(node.getStructName(), toFind.getStructName())) &&
                (toFind.getType() == null || Objects.equals(node.getType(), toFind.getType())) &&
                (toFind.getVal() == null || Objects.equals(node.getVal(), toFind.getVal()));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (SymbolEntry node = head.getNext(); node != null; node = node.getNext()) {
            sb.append(node.toString()).append("\n");
        }
        return sb.toString();
    }
}