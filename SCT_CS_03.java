import java.util.*;
class SCT_CS_03
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a password to check its strength:");
        String password = sc.nextLine();
        int len = password.length();
        int strength = 0;
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false; 

        if (len >= 8) 
        {
            strength++;
        }

        for (int i = 0; i < len; i++)
        {
            char ch = password.charAt(i);
            
            if (Character.isUpperCase(ch)) 
            {
                hasUpper = true;
            } 
            
            else if (Character.isLowerCase(ch)) 
            {
                hasLower = true;
            }
            
            else if (Character.isDigit(ch)) 
            {
                hasDigit = true;
            }
            
            else 
            {
                if (!Character.isWhitespace(ch)) 
                { 
                    hasSpecial = true;
                }
            }
        }
        
        if (hasUpper) 
        {
            strength++;
        }
        
        if (hasLower) 
        {
            strength++;
        }
        
        if (hasDigit) 
        {
            strength++;
        }
        
        if (hasSpecial) 
        {
            strength++;    
        }

        System.out.println("\n--- ASSESSMENT RESULT ---");
        System.out.println("Total Score: " + strength + " / 5");
        
        if (strength == 5) 
        {
            System.out.println("Your password strength is **STRONG**. Excellent security!");
        } 
        
        else if (strength >= 3) 
        {
            System.out.println("Your password strength is **DECENT**. It's good, but you can increase security.");
        } 
        
        else 
        {
            System.out.println("Your password strength is **WEAK**. Try increasing the length and including more character types (upper/lower/digit/special).");
        }
    }
}