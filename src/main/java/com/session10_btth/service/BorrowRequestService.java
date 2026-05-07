package com.session10_btth.service;

import com.session10_btth.model.BorrowRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class BorrowRequestService {

    private final List<BorrowRequest> requests = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public void saveRequest(BorrowRequest request) {
        request.setId(idCounter.getAndIncrement());
        requests.add(request);
    }

    public List<BorrowRequest> getAllRequests() {
        return requests;
    }

    public List<BorrowRequest> getRequestsByEquipmentId(Long equipmentId) {
        return requests.stream()
                .filter(r -> r.getEquipmentId().equals(equipmentId))
                .collect(Collectors.toList());
    }
}
