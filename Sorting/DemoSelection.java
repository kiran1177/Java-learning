import java.util.Scanner;
//selection sort fixed mini elements that elemenets is first postion
class DemoSelection
{
    public void selection_sort(int[] arr, int n)
    {
        //scan the rest of the array for a smaller value and swap the minimum with arr[i]
        for(int i=0;i<n-1;i++)
        {
            int mini=i;
            //second mini values,then swap it
            for(int j=i+1;j<n;j++)
            {
               if(arr[j]<arr[mini])
               {
                    mini=j;//found out mini elements
               }

            }
            int temp=arr[mini];
            arr[mini]=arr[i];
            arr[i]=temp;
        }
    }
    public static void main(String args[])
    {
        DemoSelection obj=new DemoSelection();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n");
        int n=sc.nextInt();

        int []arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        obj.selection_sort(arr,n);
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
    
}
