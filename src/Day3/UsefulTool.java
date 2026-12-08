package Day3;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * @author Jackson_kcw
 * @Time 2026-12-08  14:55
 */
public class UsefulTool {
    public boolean isValid(String s) {

        // 1. 创建栈
        Deque<Character> stack = new ArrayDeque<>();
        // 2. 遍历字符串
        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            // 3. 遇到左括号，入栈
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }

            // 4. 遇到右括号，进行匹配
            else {
                // 栈为空，说明没有左括号
                if (stack.isEmpty()) {
                    return false;
                }
                // 取出最近的左括号
                char top = stack.pop();
                // 判断括号是否匹配
                if (c == ')' && top != '(') {
                    return false;
                }

                if (c == ']' && top != '[') {
                    return false;
                }

                if (c == '}' && top != '{') {
                    return false;
                }
            }
        }

        // 5. 判断是否还有没有匹配的左括号
        return stack.isEmpty();
    }


}
