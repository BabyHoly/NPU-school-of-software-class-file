//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package GenCode;

import GenCode.msgStructure.MemberDescriptor;
import GenCode.msgStructure.ScopedMemberDescriptor;
import GenCode.msgStructure.StructureDescriptor;
import check.SyntaxValidator;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import org.stringtemplate.v4.STGroupFile;
import symtab.SymbolEntry;
import symtab.SymbolRegistry;

public class HxxGenerator {
    private static final String outputFileName = "src/output/ex2HxxOUT.txt";
    private static SymbolRegistry symbolRegistry;
    private static ArrayList<StructureDescriptor> structs;
    private static Map<String, String> equalType;

    public HxxGenerator() {
    }

    public static void catchAllMsg() throws IOException {
        SyntaxValidator.check();
        symbolRegistry = SyntaxValidator.semanticChecker.symbolRegistry;
        equalType = new HashMap<>();
        equalType.put("int16", "short");
        equalType.put("int32", "long");
        equalType.put("int64", "long long");
        equalType.put("uint16", "unsigned short");
        equalType.put("uint32", "unsigned long");
        equalType.put("uint64", "unsigned long long");

        structs = new ArrayList<>();
        SymbolEntry query = new SymbolEntry();
        query.setType("struct");
        ArrayList<SymbolEntry> allStructs = symbolRegistry.lookupAll(query);

        for (SymbolEntry snd : allStructs) {
            StructureDescriptor smg = new StructureDescriptor();
            String moduleName = snd.getModuleName() != null ? snd.getModuleName() : "";
            String structName = moduleName.isEmpty() ? snd.getName() : moduleName.replace(",", "_").concat("_").concat(snd.getName());

            smg.setName(structName);

            SymbolEntry sn = new SymbolEntry();
            sn.setStructName("[" + snd.getName() + "]");
            sn.setModuleName(snd.getModuleName());

            ArrayList<MemberDescriptor> members = catchMembers(sn);
            smg.setMembers(members);
            ArrayList<ScopedMemberDescriptor> scopedMembers = catchScopedMembers(sn);
            smg.setScopeMembers(scopedMembers);
            smg.setHasScoped(!scopedMembers.isEmpty());

            structs.add(smg);
        }
    }

    // Assume catchMembers and catchScopedMembers are defined elsewhere.

    public static ArrayList<MemberDescriptor> catchMembers(SymbolEntry sn) {
        ArrayList<SymbolEntry> allMembers = symbolRegistry.lookupAll(sn);
        ArrayList<MemberDescriptor> members = new ArrayList();
        Iterator var3 = allMembers.iterator();

        while(true) {
            SymbolEntry snd;
            do {
                if (!var3.hasNext()) {
                    return members;
                }

                snd = (SymbolEntry)var3.next();
            } while(snd.getType().contains("::"));

            MemberDescriptor member = new MemberDescriptor();
            String oriType = snd.getType();
            if (oriType.contains("16") || oriType.contains("32") || oriType.contains("64")) {
                oriType = (String)equalType.get(oriType);
            }

            StringBuilder concatType = new StringBuilder();
            String[] oriTypes = oriType.split("\\s+");
            String[] var9 = oriTypes;
            int var10 = oriTypes.length;

            for(int var11 = 0; var11 < var10; ++var11) {
                String type = var9[var11];
                concatType.append(type.substring(0, 1).toUpperCase()).append(type.substring(1));
            }

            member.setType(concatType.toString());
            member.setName(snd.getName());
            member.setVal(snd.getVal());
            member.setHasVal(snd.getVal() != null);
            if (!snd.getType().startsWith("Array")) {
                member.setArray(false);
                member.setValNum("0");
            } else {
                member.setArray(true);
                String var10001 = snd.getType().substring(6, snd.getType().length() - 1).substring(0, 1).toUpperCase();
                member.setType(var10001 + snd.getType().substring(6, snd.getType().length() - 1).substring(1));
                StringBuilder vals = new StringBuilder(snd.getVal());
                String[] valSplit = vals.toString().split("#");
                String valNum = valSplit[0];
                vals = new StringBuilder();

                for(int i = 1; i < valSplit.length; ++i) {
                    if (i != 1) {
                        vals.append(", ");
                    }

                    vals.append(valSplit[i]);
                }

                member.setValNum(valNum);
                member.setVal("{" + vals + "}");
            }

            member.setString(snd.getType().contains("string"));
            members.add(member);
        }
    }

    public static ArrayList<ScopedMemberDescriptor> catchScopedMembers(SymbolEntry sn) {
        ArrayList<SymbolEntry> allScopedMembers = symbolRegistry.lookupAll(sn);
        ArrayList<ScopedMemberDescriptor> scopedMembers = new ArrayList<>();

        for (SymbolEntry snd : allScopedMembers) {
            if (!snd.getType().contains("::")) {
                continue;
            }

            ScopedMemberDescriptor scpMember = new ScopedMemberDescriptor();

            // 解析模块和结构名称
            String[] parts = snd.getType().split("::");
            String structName = parts[parts.length - 1];
            String[] moduleParts = parts[0].substring(1, parts[0].length() - 1).split(",");

            // 构建模块名
            StringBuilder moduleNameBuilder = new StringBuilder();
            for (String part : moduleParts) {
                moduleNameBuilder.append(part.trim()).append("_");
            }
            String moduleName = moduleNameBuilder.toString();

            scpMember.setType(moduleName + structName);
            scpMember.setName(snd.getName());

            // 获取成员
            SymbolEntry dad = new SymbolEntry();
            dad.setModuleName(parts[0]);
            dad.setStructName("[" + structName + "]");
            ArrayList<MemberDescriptor> members = catchMembers(dad);
            scpMember.setMembers(members);

            scopedMembers.add(scpMember);
        }

        return scopedMembers;
    }

    public static void main(String[] args) throws IOException {
        String name = "src/main/input/ex2/case3.txt";
        name = name.replace("\"", "").replace("txt", "").replace(".", "");
        name = name.split("/")[2];
        catchAllMsg();
        File outputFile = new File("src/output/outputHxx.txt");
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(outputFile));
        String result = "";
        STGroup stg = new STGroupFile("src/main/java/GenCode/Template.stg");
        ST hxxST = stg.getInstanceOf("headerTemplate");
        hxxST.add("fileName", name);
        result = result + hxxST.render() + "\n";
        hxxST = stg.getInstanceOf("bodyTemplate");
        hxxST.add("structs", structs);
        result = result + hxxST.render() + "\n";
        hxxST = stg.getInstanceOf("footerTemplate");
        hxxST.add("fileName", "hxx");
        result = result + hxxST.render() + "\n";
        bufferedWriter.write(result);
        bufferedWriter.flush();
        bufferedWriter.close();
    }
}
