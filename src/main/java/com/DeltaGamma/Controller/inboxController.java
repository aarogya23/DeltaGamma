package com.DeltaGamma.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // for passing message to HTML
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.DeltaGamma.Model.InboxClass;
import com.DeltaGamma.Repository.InboxRepository;

@Controller
public class inboxController {

    @Autowired
    private InboxRepository inrepo;

    @GetMapping("/inbox")
    public String inboxPage() {
        return "inbox";
    }

    @PostMapping("/messageForm")
    public String inboxMapping(@ModelAttribute InboxClass ic, Model model) {
        try {
            InboxClass savedMessage = inrepo.save(ic);

            if (savedMessage != null && savedMessage.getId() > 0) {
                model.addAttribute("message", "Message sent successfully!");
                model.addAttribute("messageType", "success");
            } else {
                model.addAttribute("message", "Message not sent. Please try again.");
                model.addAttribute("messageType", "error");
            }

        } catch (Exception e) {
            model.addAttribute("message", "An error occurred while sending the message.");
            model.addAttribute("messageType", "error");
        }

        return "inbox"; // Show the same page with message
    }
}
