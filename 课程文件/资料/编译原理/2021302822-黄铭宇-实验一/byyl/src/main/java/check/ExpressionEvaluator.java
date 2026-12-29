package check;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExpressionEvaluator {
    public static ArrayList<String> exps = new ArrayList();
    public static ArrayList<String> nums = new ArrayList();

    public ExpressionEvaluator() {
    }

    static boolean checkOverFlow(String numss, boolean isPos) {
        String up = "32767";
        String down = "32768";
        if (isPos) {
            return numss.length() > 5 || numss.length() == 5 && numss.compareTo(up) > 0;
        } else {
            return numss.length() > 5 || numss.length() == 5 && numss.compareTo(down) > 0;
        }
    }

    public static void preProcess(String inputs) {
        exps.clear();
        nums.clear();

        // 使用更精确的正则表达式来匹配数字和操作符
        String numRegex = "-?\\d+\\.?\\d*"; // 匹配整数和浮点数
        String expRegex = "[*+\\-/<>%&|^~]|<<|>>"; // 匹配所有可能的操作符，包括双字符操作符

        Pattern numPattern = Pattern.compile(numRegex);
        Matcher numMatcher = numPattern.matcher(inputs);

        // 提取所有数字
        while (numMatcher.find()) {
            nums.add(numMatcher.group());
            System.out.println(numMatcher.group()); // 打印找到的数字
        }

        Pattern expPattern = Pattern.compile(expRegex);
        Matcher expMatcher = expPattern.matcher(inputs);

        // 提取所有操作符
        while (expMatcher.find()) {
            exps.add(expMatcher.group());
            System.out.println(expMatcher.group()); // 打印找到的操作符
        }
    }


    public static String calAns(String inputs, String type, boolean isPos) {
        preProcess(inputs);
        String result = "";

        try {
            while (!exps.isEmpty()) {
                String exp = exps.remove(exps.size() - 1);
                String num1 = nums.remove(nums.size() - 1);
                String num2 = nums.size() > 0 ? nums.remove(nums.size() - 1) : "0";

                result = calculateExpression(num1, num2, exp, type, isPos);
                nums.add(result); // Add the result back to be used in the next operation
            }

            if (!nums.isEmpty()) {
                result = nums.get(nums.size() - 1);
            }
        } catch (Exception e) {
            return e.getMessage(); // Return error message in case of any exception
        }

        return result;
    }

    private static String calculateExpression(String num1, String num2, String exp, String type, boolean isPos) throws ArithmeticException {
        int intResult;
        float floatResult;

        switch (exp) {
            case "+":
            case "-":
            case "*":
            case "/":
            case "<<":
            case ">>":
            case "|":
            case "&":
            case "^":
            case "%":
                if (type.equals("INTEGER")) {
                    intResult = performIntegerOperation(Integer.parseInt(num2), Integer.parseInt(num1), exp);
                    if (checkOverFlow(String.valueOf(intResult), isPos)) {
                        throw new ArithmeticException("Overflow");
                    }
                    return String.valueOf(intResult);
                } else if (type.equals("FLOATING_PT")) {
                    floatResult = performFloatingPointOperation(Float.parseFloat(num2), Float.parseFloat(num1), exp);
                    return String.valueOf(floatResult);
                }
                break;
            case "~":
                if (!type.equals("INTEGER")) {
                    throw new IllegalArgumentException("Unary operator ~ is not valid for floating point numbers.");
                }
                intResult = ~Integer.parseInt(num1);
                return String.valueOf(intResult);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + exp);
        }

        return ""; // Return empty string in case of no operation
    }

    private static int performIntegerOperation(int num1, int num2, String exp) {
        switch (exp) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                return num1 / num2; // Should handle divide by zero elsewhere
            case "<<":
                return num1 << num2;
            case ">>":
                return num1 >> num2;
            case "|":
                return num1 | num2;
            case "&":
                return num1 & num2;
            case "^":
                return num1 ^ num2;
            case "%":
                return num1 % num2;
            default:
                throw new IllegalArgumentException("Invalid integer operation: " + exp);
        }
    }

    private static float performFloatingPointOperation(float num1, float num2, String exp) {
        switch (exp) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                return num1 / num2; // Should handle divide by zero elsewhere
            default:
                throw new IllegalArgumentException("Invalid floating point operation: " + exp);
        }
    }
}

