class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sum = new StringBuilder();
		int min=Integer.MAX_VALUE;
		int minindex=0;
		for(int i=0;i<strs.length;i++)
		{
			if(strs[i].length()<min)
			{
				min=strs[i].length();
				minindex=i;
			}
		}
		
		String str=strs[minindex];
			for(int j=0;j<str.length();j++)
			{
				char ch=str.charAt(j);
				int count=0;
				for(int k=0;k<strs.length;k++)
				{
						if(((strs[k]).charAt(j)) == ch)
						{
							count++;
						}
				}
				if(count==strs.length)
				{
					sum.append(ch);
				}
				else
				{
					break;
				}
			}
        return (sum.toString());    

// Arrays.sort(strs);

// String s="";
// for(int i=0; i<strs.length; i++){
//     for(int j=i+1; j<strs.length; j++){
//         if(strs[i].equals(strs[i+1])){
//             s+=strs[i];
//         }
//     }
// }
// return s;
    }
}