import java.util.*;

public class permutation(String str, String permutation){
    if(str.length==0){
        system.out.println(permutation);
        return;

    }

    for(i=0;i<str.length;i++){
        char currchar=str.charAt(i);
        String newstr=str.substring(0,i)+str.substring(i+1);
        permutation(newstr,permutation+currchar);
    }
}
public Static void main (String args[]){
    String str='abc';
    permutation(str,"");
}