class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n=s.length();
        for(int len=1;len<=n/2;len++){//Check substring lengths up to half of the original length-->A repeating substring must appear at least twice
            if(n%len==0){//Check whether the original length is exactly divisible by the candidate substring length bcoz the substring must fit an exact number of times into the original string
                String sub=s.substring(0,len);//Extract the first 'len' chars
                String repeated=sub.repeat(n/len);//Calculate how many times the substring must repeat to reconstruct the original string
            if(s.equals(repeated)){//Check whether the repeated string matches the original string
                return true;//No repeating substring was found
            }
        }
    }
    return false;
    }
}
/* Practical Approach:
Find the length of the given string
Try substring lengths from 1 to half of the original length
Check whether the original length is exactly divisible by the substring length
Extract the prefix substring of the selected length
Calculate the repetition count using original length / substring length
Repeat the substring using repeat()
Compare the repeated string with the original string
Return true if both strings match
Return false if no repeating substring is found */