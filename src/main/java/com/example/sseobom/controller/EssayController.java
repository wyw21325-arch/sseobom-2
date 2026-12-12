package com.example.sseobom.controller;

import com.example.sseobom.dto.EssayDto.EssayForm;
import com.example.sseobom.dto.EssayDto.WordForm;
import com.example.sseobom.entity.EssayEntity.Essay;
import com.example.sseobom.entity.EssayEntity.Word;
import com.example.sseobom.service.EssayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Slf4j
@Controller
public class EssayController {

    @Autowired
    private EssayService essayService;

    @GetMapping("/")
    public String home() {
        return "redirect:/essays";
    }

    @GetMapping("/essays")
    public String index(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Essay> essayList = essayService.index(keyword);
        model.addAttribute("essayList", essayList);
        model.addAttribute("keyword", keyword != null ? keyword.trim() : "");
        return "essays/index";
    }

    @GetMapping("/essays/new")
    public String newEssayForm() {
        return "essays/new";
    }

    @PostMapping("/essays/create")
    public String create(EssayForm form) {
        log.info(form.toString());
        Essay saved = essayService.create(form);
        return "redirect:/essays/" + saved.getId();
    }

    @GetMapping("/essays/{id}")
    public String show(@PathVariable Long id, Model model) {
        log.info("id = " + id);
        Essay essay = essayService.show(id);
        if (essay == null) {
            return "redirect:/essays";
        }
        List<Word> wordList = essayService.words(id);

        model.addAttribute("essay", essay);
        model.addAttribute("wordList", wordList);
        model.addAttribute("hasWords", !wordList.isEmpty());
        return "essays/show";
    }

    @GetMapping("/essays/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Essay essay = essayService.show(id);
        model.addAttribute("essay", essay);
        return "essays/edit";
    }

    @PostMapping("/essays/update")
    public String update(EssayForm form) {
        essayService.update(form.toEntity().getId(), form);
        return "redirect:/essays/" + form.toEntity().getId();
    }

    @GetMapping("/essays/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes rtt) {
        log.info("삭제 요청이 들어왔습니다");
        Essay target = essayService.delete(id);
        if (target != null) {
            rtt.addFlashAttribute("msg", "삭제 완료!");
        }
        return "redirect:/essays";
    }

    @PostMapping("/words/create")
    public String createWord(WordForm form) {
        log.info(form.toString());
        Word saved = essayService.createWord(form);
        return "redirect:/essays/" + saved.getEssayId();
    }

    @PostMapping("/words/bulk")
    public String createWords(@RequestParam Long essayId,
                              @RequestParam String partOfSpeech,
                              @RequestParam String bulk) {
        essayService.createWords(essayId, partOfSpeech, bulk);
        return "redirect:/essays/" + essayId;
    }

    @GetMapping("/words/{id}/delete")
    public String deleteWord(@PathVariable Long id) {
        Word deleted = essayService.deleteWord(id);
        if (deleted == null) {
            return "redirect:/essays";
        }
        return "redirect:/essays/" + deleted.getEssayId();
    }
}