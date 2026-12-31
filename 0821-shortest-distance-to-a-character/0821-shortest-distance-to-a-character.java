class Solution {
    public int[] shortestToChar(String s, char c) {
        int n=s.length();
        int[] result= new int[n];
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)==c)
            {
                result[i]=0;
            }
            else
            {
                int l=i-1,r=i+1;
                while(true)
                {
                    if(l>=0 &&s.charAt(l)==c)
                    {
                        result[i]=i-l;
                        break;
                    }
                    else if(r<n&&s.charAt(r)==c)
                    {
                        result[i]=r-i;
                        break;
                    }
                    else
                    {
                        l--;
                        r++;
                    }
                }
            }

        }
        return result;
    }
}