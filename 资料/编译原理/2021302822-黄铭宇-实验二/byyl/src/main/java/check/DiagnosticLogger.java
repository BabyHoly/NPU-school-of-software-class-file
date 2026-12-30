package check;

import java.util.ArrayList;
import java.util.List;

public class DiagnosticLogger {
    public List<String> errors = new ArrayList<>();
    public static final String[] ErrorType = new String[]{"redefined", "undefined", "typeError", "overflow", "outIndex"};

    public DiagnosticLogger() {
    }

    public void addError(String line, String type, String name, int error, String expected) {
        StringBuilder sb = new StringBuilder();
        sb.append("line ").append(line).append(" exception: ").append(type).append(" ").append(name).append(" ").append(ErrorType[error]);
        if (expected != null) {
            sb.append(" , Expected: ").append(expected);
        }
        errors.add(sb.toString());
    }

    public String getErrString() {
        StringBuilder sb = new StringBuilder();
        for (String error : errors) {
            sb.append(error).append("\n");
        }
        return sb.toString();
    }
}
