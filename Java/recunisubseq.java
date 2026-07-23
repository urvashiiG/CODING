import java.util.HashSet;
public class recunisubseq{
    public static void subsequences(String str, int idx, String newstr, HashSet<String> set)
    {
        if(idx == str.length())
            {
                if(set.contains(newstr))
                {
                    return;
                }
                else
                {
                    System.out.println("New String: " + newstr);
                    set.add(newstr);
                    return;
                }
            }
        char currchar = str.charAt(idx);
        //to be or not to be
        subsequences(str, idx+1, newstr + currchar, set);
        subsequences(str, idx+1, newstr, set);
    }
    public static void main(String args[])
    {
        HashSet<String> set=new HashSet<>();
        String str = "aaa";
        subsequences(str, 0, "", set);
    }
}
