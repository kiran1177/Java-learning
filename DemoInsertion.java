import java.util.Scanner;
class DemoInsertion
{
    public void insertion_sort(int[] arr,int n)
    {
        for(int i=1;i<n;i++)
        {
            int j=i;
            while(j>0 && arr[j-1]>arr[j])
            {
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
        }
    }
    public static void main(String args[])
    {
        DemoInsertion obj=new DemoInsertion();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n");
        int n=sc.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        obj.insertion_sort(arr,n);
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
    }
}