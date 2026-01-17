package com.dinesh.edtechstudentplatform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class RoadmapController {

    @GetMapping("/roadmap/{step}")
    public String roadmapPage(@PathVariable String step) {
        return "roadmap-" + step;
    }
}
