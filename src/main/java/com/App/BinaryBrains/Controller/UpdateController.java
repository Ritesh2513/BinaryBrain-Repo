package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Entity.Update;
import com.App.BinaryBrains.Service.UpdateService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bb/updates")
public class UpdateController {
private final UpdateService updateService;

//get all updates
    @GetMapping
    public List<Update> getAllUpdates(){
        return updateService.getAllUpdates();
    }

    //get latest update
    @GetMapping("/latest")
    public List<Update> getLatestUpdate(){
        return updateService.getLatestUpdate();
    }

    // register Updates
    @PostMapping("/register")
    public Update regiserUpdates(@RequestBody Update update){
        return updateService.registerUpdate(update);
    }

}

