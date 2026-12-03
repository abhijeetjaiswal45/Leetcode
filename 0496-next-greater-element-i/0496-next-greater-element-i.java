class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<nums1.length;i++) {
            int curr1=nums1[i];
            int temp=-1;
            for(int j =nums2.length-1;j>=0;j--) {
                int curr2=nums2[j];
                st.push(curr2);
                if(curr2>curr1) {
                    temp=curr2;
                }
                if(!st.isEmpty() && curr2==curr1) {
                    nums1[i]=temp;
                    break;
                }
            }
        }
        return nums1;
    }
}