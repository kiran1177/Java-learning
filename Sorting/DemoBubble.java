import java.util.Scanner;
//bobble sort first fixed last elemenet,last elements is max
class DemoBubble
{
    public void bubble_sort(int[] arr,int n)
    {
       for(int i=0;i<n-1;i++)
       {
          //last i elements are already sorted, so compare only up to n-i-1
          for(int j=0;j<n-i-1;j++)
          {
             if(arr[j]>arr[j+1])
             {
                int temp=arr[j+1];
                arr[j+1]=arr[j];
                arr[j]=temp;
             }
          }
       }
    }
    public static void main(String args[])
    {
        DemoBubble obj=new DemoBubble();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n");
        int n=sc.nextInt();

        int []arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        obj.bubble_sort(arr,n);
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
