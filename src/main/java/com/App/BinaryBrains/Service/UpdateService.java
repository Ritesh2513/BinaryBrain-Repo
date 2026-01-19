package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Update;
import com.App.BinaryBrains.Repository.UpdateRepository;
import com.App.BinaryBrains.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@AllArgsConstructor
public class UpdateService {
    private final UpdateRepository updateRepository;

    public List<Update> getAllUpdates(){
        return updateRepository.findAll();
    }

    public List<Update> getLatestUpdate(){
        List<Update> updates = updateRepository.findAll();
        updates.sort(Comparator.comparing(Update::getDate).reversed());

        return updates;
    }

    public Update registerUpdate(Update update) {
        return updateRepository.save(update);
    }
}
