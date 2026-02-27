public class Q2 {
    public static void main(String[] args) {
        String input = "55526";
        //System.out.println(helper(input , 0 , 0));
        int[] array = new int[input.length() + 1];
        array[0] = 1;
        array[1] = input.charAt(0) == '0' ? 0 : 1;

        for(int i = 2 ; i <= input.length() ; i++){
            int oneDigit = Integer.parseInt(input.substring(i - 1 , i));
            int twoDigit= Integer.parseInt(input.substring(i - 2 , i));

            if(oneDigit >= 1){
                array[i] = array[i] + array[i - 1];
            }

            if(twoDigit >= 10 && twoDigit <= 26){
                array[i] = array[i] + array[i - 2];
            }
        }
        System.out.println(array[input.length()]);
    }

//    private static int helper(String input , int oneDigit , int twoDigit){
//        if(input.isEmpty()) return oneDigit + twoDigit;
//        if(input.charAt(0) == '0') return 0;
//
//        oneDigit += 1;
//
//        if(Integer.parseInt(input.substring(0 , )) >= 10 && Integer.parseInt(input.substring(0 , 2)) <= 26){
//            twoDigit += 1;
//        }
//        return helper(input.substring(2) , oneDigit , twoDigit);
//    }
}
