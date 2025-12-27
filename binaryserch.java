public class binaryserch {
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,6};
        int l=0;
        int k=4;
        int f=0;
        int r=arr.length-1;
        while(l<=r){   
            int m=(l+r)/2;
            if(arr[m]==k){
                System.out.println("the element is found :");
                f=1;
                break;
            }
            else if(arr[m]>k){
                r=m-1;
            }
            else{
                l=m+1;
            }
        }
        if(f==0){
            System.out.println("the element not found :");
        }
        
    }
}
