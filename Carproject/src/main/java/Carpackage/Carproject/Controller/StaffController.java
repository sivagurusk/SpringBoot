package Carpackage.Carproject.Controller;

import Carpackage.Carproject.Service.StaffService;

import org.springframework.web.bind.annotation.*;


public class StaffController {
    @RestController
    @RequestMapping("/api/staff")
    private final StaffService Service;

    public StaffController(StaffService Service) {
        this.Service = Service;
    }




}
