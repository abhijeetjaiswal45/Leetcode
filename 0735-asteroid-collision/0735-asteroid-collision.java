class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
    for(int i=0;i<asteroids.length;i++) {
        if(asteroids[i]>0) {
            st.push(asteroids[i]);
        }
        else {
            int curr=asteroids[i]*-1;
            int j=1;
            while(!st.isEmpty() && st.peek()>0 && st.peek()<curr) {
                st.pop();
            }
            if(!st.isEmpty() && curr==st.peek()) {
                st.pop();
            }
           else if(st.isEmpty() || st.peek()<0) {
                st.push(asteroids[i]);
            }
        }
    }
    int[] ans=new int[st.size()];
    for(int i=ans.length-1;i>=0;i--) {
        ans[i]=st.pop();
    }
    return ans;
    }
}