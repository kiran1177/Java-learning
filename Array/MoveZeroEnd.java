//this brute-force solution the time complexity is a o(n) and  space complexity is o(n).
/**class MoveZeroEnd
{
    public static void main(String []args)
    {
        int []arr={1,2,3,0,0,5,1,0,4};
        int n=arr.length;
        int []temp=new int[n];
        int nonzero=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]!=0)
            {
                // Store at the next open position
                temp[nonzero]=arr[i];
                nonzero++; // Store at the next open position
            }
        }
        for(int i= 0;i<n;i++)
        {
            arr[i]=temp[i];
        }
        for(int value:arr)
        {
            System.out.print(value);
        }
    }
}**/

//better approach use it,time complexity is o(n),space complexity is o(1)
class MoveZeroEnd
{
    public static void main(String args[])
    {
        int []arr={1,0,2,3,0,60,3,0,0,6};
        int n=arr.length;
        int temp;
        int j=0;

        while(j<n && arr[j]!=0)
        {
             j++;
        }

        for(int i=j+1;i<n;i++)
        {
            if(arr[i]!=0)
            {
                
                temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            
                j++;

            }
           

        }
        for(int value:arr)
        {
                System.out.print(value);
        }
    }
}