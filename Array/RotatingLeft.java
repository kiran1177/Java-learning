// i write all approach so comment two approach you can test it comment two like that
//better approach use it,also time complexity is o(n) and space complexity is o(d).
class RotatingLeft
{
    public static void main(String[] args)
    {
        int[] arr={1,2,3,4,5};
        int d=2,temp[]=new int[d];
        //first copy the first d elements
        for(int i=0;i<d;i++)
        {
            temp[i]=arr[i];
        }
        //shift the rest of the elements to the left
        for(int i=d;i<arr.length;i++)
        {
         arr[i-d]=arr[i];
         System.out.println(arr[i-d]);
        }
        //copy the temp elements to the end of the array
        for(int i=arr.length-d;i<arr.length;i++)
        {
         arr[i]=temp[i-(arr.length-d)];
         System.out.println(arr[i]);
        }
        
    }
}
/** 
//brute force approach,time complexity is o(n*d) and space complexity is O(1).
class RotatingLeft {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int d = 2;

        // perform d rotataions
        for (int rotation = 0; rotation < d; rotation++)
       {
            int first = arr[0];
            //shift all elements to left by one postion
            for (int i = 0; i < arr.length - 1; i++) 
            {
                arr[i] = arr[i + 1];
            }
           //put the first elements at the end of the array
            arr[arr.length - 1] = first;
        }
        //use for each loop to print the array
        for (int value : arr) 
        {
            System.out.print(value);
        }
    }
}
**/

/** 
//optimized approach ,time complexity is o(n) and space complexity is o(1)
class RotatingLeft
{
    static void reverse(int []arr,int left,int right)
    {
        while(left<right)
        {
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }
    }
    public static void main(String []args)
    {
         int[] arr={1,2,3,4,5};
         int d=2;
         int n=arr.length;
         reverse(arr,0,d-1);
         reverse(arr,d,n-1);
         reverse(arr,0,n-1);
         for(int value:arr)
         {
            System.out.print(value);
         }

    }
}
**/
