class Solution {
    public int calPoints(String[] operations) {
        Stack<String> stack = new Stack<>();
        for(int i=0;i<operations.length; i++){
            switch(operations[i]){
                case "+":
                    int a = Integer.parseInt(stack.pop());
                    int b = Integer.parseInt(stack.peek());
                    stack.push(Integer.toString(a));
                    stack.push(Integer.toString(a+b));
                    break;
                case "D":
                    int c = Integer.parseInt(stack.peek());
                    stack.push(Integer.toString(2*c));
                    break;
                case "C":
                    stack.pop();
                    break;
                default:
                    stack.add(operations[i]);
            }
        }
        int sum = 0;
        while(!stack.isEmpty())
        sum+=Integer.parseInt(stack.pop());

        return sum;
    }
}