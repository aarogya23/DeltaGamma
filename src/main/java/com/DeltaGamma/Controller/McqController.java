package com.DeltaGamma.Controller;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.DeltaGamma.Model.McqClass;
import com.DeltaGamma.Model.TestResult;
import com.DeltaGamma.Model.UserClass;
import com.DeltaGamma.Repository.McqRepository;

@Controller
public class McqController {
    
	int correctanswer = 0;
    @Autowired
    private McqRepository mrepo;
    
    // Your existing mappings
    @GetMapping("/Mcqpage")
    public String mappingmcapage() {
        return "Mcqpage";
    }
    
    @PostMapping("/McqOperation")
    public String Mcqpageoperation(@Validated @ModelAttribute McqClass mcq, BindingResult result) {
        if (result.hasErrors()) {
            return "Mcqpage";
        }
        mrepo.save(mcq);
        return "/successpage";
    }
    
   
    
    // Display all MCQs
    @GetMapping("/mcqs")
    public String showMcqs(Model model) {
        List<McqClass> mcqs = mrepo.findAll();
        model.addAttribute("mcqs", mcqs);
        return "mcqs";
    }
    
    // Handle MCQ answer submission
    @PostMapping("/submit")
    public String submitMcq(@RequestParam Map<String, String> formData, RedirectAttributes redirectAttributes) {
        int totalCorrectAnswer = 0;
        int totalQuestions = 0;
        List<Map<String, Object>> resultDetails = new ArrayList<>();

        // Process each answer from the form
        for (int i = 0; formData.containsKey("mcq_id_" + i); i++) {
            String mcqIdKey = "mcq_id_" + i;
            String answerKey = "answer_" + i;
            totalQuestions++;

            if (formData.containsKey(answerKey)) {
                int mcqId = Integer.parseInt(formData.get(mcqIdKey));
                String userAnswer = formData.get(answerKey); // A, B, C, or D

                McqClass mcq = mrepo.findById(mcqId).orElse(null);
                if (mcq != null) {
                    int correctOption = mcq.getCorrectOption();
                    int userAnswerIndex = "A".equals(userAnswer) ? 1 :
                                         "B".equals(userAnswer) ? 2 :
                                         "C".equals(userAnswer) ? 3 :
                                         "D".equals(userAnswer) ? 4 : 0;

                    boolean isCorrect = (userAnswerIndex == correctOption);

                    if (isCorrect) {
                        totalCorrectAnswer++;
                    }

                    Map<String, Object> resultDetail = new HashMap<>();
                    resultDetail.put("question", mcq.getQuestion());
                    resultDetail.put("userAnswer", userAnswer);
                    resultDetail.put("isCorrect", isCorrect);
                    resultDetails.add(resultDetail);
                }
            }
        }

        int incorrectAnswers = totalQuestions - totalCorrectAnswer;
        double scorePercentage = totalQuestions > 0 ? (double) totalCorrectAnswer / totalQuestions * 100 : 0;

        redirectAttributes.addFlashAttribute("score", totalCorrectAnswer);
        redirectAttributes.addFlashAttribute("total", totalQuestions);
        redirectAttributes.addFlashAttribute("incorrect", incorrectAnswers);
        redirectAttributes.addFlashAttribute("percentage", String.format("%.2f", scorePercentage));
        redirectAttributes.addFlashAttribute("resultDetails", resultDetails);

        return "/result";
    }



    
    // Filter MCQs by subject
    @GetMapping("/mcqs/filter")
    public String filterMcqs(@RequestParam String subject, Model model) {
        List<McqClass> mcqs = mrepo.findBySubject(subject);
        model.addAttribute("mcqs", mcqs);
        return "mcqs";
    }
    
    
}