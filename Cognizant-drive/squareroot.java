//Square root using binary search
class squareroot{
    public static void main(String args[]){
        int n=49;
        int ans=0;
        int start=0;
        int end=n;
        while(start<=end){
            int mid=(start+end)/2;
            if(mid*mid==n){
                ans=mid;
                break;
            }
            if(mid*mid<n){
                ans=mid;
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        System.out.println(ans);
    }
}