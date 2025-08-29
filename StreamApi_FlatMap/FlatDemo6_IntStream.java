package StreamApi_FlatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.LongStream;

public class FlatDemo6_IntStream {

	public static void main(String[] args) 
	{
	    int []arr1 = {1,4,0,2};	
	    int []arr2 = {81,50,100,20};	
	    int []arr3 = {10,40,0,1};
	    
	    List<int[]> list = Arrays.asList(arr1,arr2,arr3);
	    
        int[] array2 = list.stream().
        		flatMapToInt(ele->Arrays.stream(ele))
                .toArray();
        System.out.println(Arrays.toString(array2));
        
        
        System.out.println("----------------------");
        
        double[] d1 = {1.1,2.2,3.3};
        double[] d2 = {10.1,30.2,4.3};
        double[] d3 = {5.1,6.2,7.3};
        
        List<double[]> list2 = Arrays.asList(d1,d2,d3);
        
        double[] dArray = list2.stream()
        		.flatMapToDouble(d->Arrays.stream(d))
        		.toArray();
        System.out.println(Arrays.toString(dArray));
        
        
        LongStream of = LongStream.of(1L,2L,3L,4L);
        of.forEach(System.out::println);
        
	}

}
