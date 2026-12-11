import com.giftwise.model.*;
import com.giftwise.service.*;
import com.giftwise.util.*;
import java.math.BigDecimal;
import java.util.*;
import java.nio.file.*;
import java.util.regex.*;
public class OfflineChecks {
    private static int count;
    private static void check(String name,boolean value){if(!value)throw new AssertionError(name);System.out.println("PASS | "+name);count++;}
    private static void rejects(String name,Runnable action){try{action.run();throw new AssertionError(name);}catch(IllegalArgumentException e){check(name,true);}}
    public static void main(String[] args) throws Exception {
        String h=Passwords.hash("Sample!123");check("Password hash verifies",Passwords.verify("Sample!123",h));check("Incorrect password rejected",!Passwords.verify("wrong",h));check("Random salt",!h.equals(Passwords.hash("Sample!123")));
        String seed=Files.readString(Path.of("database/02_seed.sql"));Matcher hashes=Pattern.compile("pbkdf2\\$[0-9]+\\$[A-Za-z0-9+/=]+\\$[A-Za-z0-9+/=]+").matcher(seed);check("Admin seed hash present",hashes.find());check("Admin seed password matches",Passwords.verify("12345678",hashes.group()));check("User seed hash present",hashes.find());check("User seed password matches",Passwords.verify("12345678",hashes.group()));
        check("Valid registration",AuthValidation.registrationError("Noura","noura@example.com","Sample!123")==null);check("Invalid email rejected",!AuthValidation.validEmail("bad"));check("Admin route denied to USER",!AccessRules.allowed("/admin/gifts","USER"));check("Saved list requires USER",!AccessRules.allowed("/saved",null));
        List<Option> opts=List.of(new Option(1,"Photography"),new Option(2,"Travelling"));check("Valid recommendation input",FindInput.parse("23","2",new String[]{"1","2"},opts,opts).getAge()==23);rejects("Negative age rejected",()->FindInput.parse("-1","2",new String[]{"1"},opts,opts));rejects("Unknown interest rejected",()->FindInput.parse("23","2",new String[]{"99"},opts,opts));
        Gift g=new Gift(1,"Film","Photo film",new BigDecimal("65.00"),14,80);g.getInterests().put(1,"Photography");g.getOccasions().put(2,"Graduation");Gift expensive=new Gift(2,"Camera","Camera",new BigDecimal("200.00"),14,80);expensive.getInterests().put(1,"Photography");expensive.getOccasions().put(2,"Graduation");
        RecommendationService service=new RecommendationService();check("Matching and budget combined",service.recommend(List.of(g,expensive),23,2,Set.of(1),BudgetFilter.within(new BigDecimal("150"))).getRecommendations().size()==1);check("General fallback",service.recommend(List.of(g),23,2,Set.of(2),x->true).isGeneral());check("No results under small budget",service.recommend(List.of(g),23,2,Set.of(1),BudgetFilter.within(BigDecimal.ONE)).getRecommendations().isEmpty());check("Age boundary",service.recommend(List.of(g),14,2,Set.of(1),x->true).getRecommendations().size()==1);check("Budget boundary",BudgetFilter.within(BudgetFilter.parse("65.00")).test(g));rejects("Negative budget rejected",()->BudgetFilter.parse("-1"));rejects("Invalid decimal rejected",()->BudgetFilter.parse("1.001"));
        check("Valid admin gift",GiftInput.parse("Gift","Description","50","0","120",new String[]{"1"},new String[]{"2"},opts,opts).name.equals("Gift"));rejects("Reversed age range rejected",()->GiftInput.parse("Gift","Description","50","90","10",new String[]{"1"},new String[]{"2"},opts,opts));check("JSON escapes quotes and newlines",Json.quote("a\"b\n").equals("\"a\\\"b\\n\""));
        System.out.println("Offline checks passed: "+count);
    }
}
