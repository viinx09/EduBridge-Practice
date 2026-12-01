class SmallerLargerArray {
    public static void main(String[] args){
        int a[]={12,3,2,3,40};
        int max=a[0];
        int min=a[0];
        for(int i=0;i<a.length;i++){
            if(max<a[i]){
                max=a[i];
            }
        }
        for(int i=0;i<a.length;i++){
            if(min>a[i]){
                min=a[i];
            }
        }
        System.out.println("The larger number is ;"+max);
        System.out.println("The Smaller number is ;"+min);
    }
}
