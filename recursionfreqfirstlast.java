public class recursionfreqfirstlast {
  public static int first = -1;
  public static int last = -1;
  public static void findoccurrance(String str, int idx, char element)
  {
    if(idx == str.length())
    {
        System.out.println("First Occurrence: " + first);
        System.out.println("Last Occurrence: " + last);
        return;
    }
    char currntchar = str.charAt(idx);
    if(currntchar == element)
    {
        if(first == -1)
        {
             first = idx;
        }
        else
        {
             last = idx;
        }
    }
    findoccurrance(str, idx+1, element);
  }
   public static void main(String args[])
   {
    String str = "abcabc";
    findoccurrance(str, 0, 'a');
   } 
}
//O(n) time complexity and O(1) space complexity