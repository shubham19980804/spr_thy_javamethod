package com.jmethod.controller;
import java.util.*;
import java.util.stream.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import com.jmethod.model.MethodService;
@Controller
@SessionAttributes({"evenNumbers","oddNumbers","vowels","consonants"})//session attributes now storing the data.
//to remove this data we have to add another metog i.e. reset
public class JmethodController {
    @GetMapping("/")
    public String viewpage(Model model) {
        model.addAttribute("mservice", new MethodService());
        return "viewpage";
    }
    @PostMapping("/button1")
    public String separateEvenOdd(@ModelAttribute MethodService mservice, Model model) {
        String numberString = mservice.getNumbers();
        if (numberString != null && !numberString.isEmpty()) {
            List<Integer> numbers = Arrays.stream(numberString.split(",")).map(Integer::parseInt).collect(Collectors.toList());
            List<Integer> evenNumbers = new ArrayList<>();
            List<Integer> oddNumbers = new ArrayList<>();
            for (Integer number : numbers) {
                if (number % 2 == 0) {
                    evenNumbers.add(number);
                } else {
                    oddNumbers.add(number);                }            }
            model.addAttribute("evenNumbers", evenNumbers);
            model.addAttribute("oddNumbers", oddNumbers);
        }   
        model.addAttribute("mservice", mservice);
        return "viewpage";
    }
    
@PostMapping("/button2")
public String separateVowels(@ModelAttribute("mservice") MethodService mservice, Model model) {
String characterString= mservice.getCharacters();
if(characterString != null && !characterString.isEmpty()) 
{
	List<Character> chara= Arrays.stream(characterString.split(",")).map(s -> s.charAt(0)).collect(Collectors.toList());
List<Character> vowels=chara.stream().filter(c -> "AEIUaeiou".indexOf(c) !=-1).collect(Collectors.toList());
List<Character> consonants=chara.stream().filter(s -> "AEIUaeiou".indexOf(s) ==-1).collect(Collectors.toList());

model.addAttribute("vowels", vowels);
model.addAttribute("consonants", consonants);
}

model.addAttribute("mservice",mservice);
return "viewpage";
}

@GetMapping("/reset")
public String reset(SessionStatus sessionStatus) {
sessionStatus.setComplete();
return "redirect:/";
}
@PostMapping("/button3")
public String countCharFromString(@ModelAttribute("mservice") MethodService mservice, Model model) { 
int cnt=0;
	String txtarestr = mservice.getTextAreaString();
if(txtarestr !=null && !txtarestr.isEmpty()){

	List<Character> bigStr=txtarestr.trim().chars()               // Create an IntStream of character codes
            .mapToObj(c -> (char) c) // Convert int to Character
            .collect(Collectors.toList());
cnt=bigStr.size(); 	
//System.out.println(bigStr);
System.out.println(cnt);
model.addAttribute("bigStr", bigStr);
model.addAttribute("cnt", cnt);
}
model.addAttribute(mservice);
return "viewpage";
}

@PostMapping("/button4")
public String concatTwoString(@ModelAttribute("mservice") MethodService mservice, Model model) {
	String str1=mservice.getString1();
	String str2=mservice.getString2();
	String concatenatedString= str1+" "+ str2;
	System.out.println(concatenatedString);

model.addAttribute("concatenatedString", concatenatedString);

return "viewpage";
}	

/*
@PostMapping("/button5")
public String listinReverseOrder(@ModelAttribute("mservice") MethodService mservice , Model model) {
String s1=mservice.getString1();
List <String> s2=Arrays.stream(s1.split("\\s+")).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
System.out.println(s2);
//s2.forEach(System.out::println);	
model.addAttribute("reversedStringList", s2);

model.addAttribute("mservice", mservice);

return "viewpage";
}
}
*/
@PostMapping("/button5")
public String listinReverseOrder(@ModelAttribute("mservice") MethodService mservice, Model model) {
    String s1 = mservice.getString3();
    if (s1 != null && !s1.isEmpty()) {
        List<String> s2 = Arrays.stream(s1.split("\\s+"))
                                .sorted(Comparator.reverseOrder())
                                .collect(Collectors.toList());
        System.out.println(s2);
        model.addAttribute("reversedStringList", s2);
    }
    model.addAttribute("mservice", mservice);
    return "viewpage";
}
}