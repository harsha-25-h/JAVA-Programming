package arrayy;
public class ArraysSeven {
	public static void main(String[] args) {
		int [] arr= {1,7,2,3,1,2,4};
		int smallest=arr[0];
		int secsmallest=arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (smallest>arr[i]) {
				secsmallest=smallest;
				smallest=arr[i];
			}else if(secsmallest>arr[i]|| secsmallest==smallest) {
				if(secsmallest!=arr[i]) {
					secsmallest=arr[i];
				}
			}
		}System.out.println(smallest);
		System.out.println(secsmallest);
	}
	}
//public static void main(String[] args) {
//	int[]arr= {1,7,2,3,1,2,4};
//	int smallest=arr[0];
//	int secsmall=arr[0];
//	for(int i=0;i<arr.length;i++) {
//		if(smallest>arr[i]) {
//			secsmall=smallest;
//			smallest=arr[i];
//		} if (secsmall>arr[i]||smallest==secsmall) {
//			if(smallest!=arr[i]) {
//				secsmall=arr[i];
//			}
//		}
//	}System.out.println(smallest);
//	System.out.println(secsmall);
//}
//}
