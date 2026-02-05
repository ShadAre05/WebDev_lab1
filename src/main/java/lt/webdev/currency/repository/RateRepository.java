package lt.webdev.currency.repository;

import java.util.*;

import lt.webdev.currency.dto.CurrencyRateDTO;

import org.springframework.stereotype.Repository;

@Repository
public class RateRepository {
    private final Map<Integer, CurrencyRateDTO> storage = new HashMap<>();
    private int idCounter = 1;

    public List<CurrencyRateDTO> findAll() {
        return new ArrayList<>(storage.values());
    }

    public CurrencyRateDTO findById(int id) {
        return storage.get(id);
    }

    public int save(CurrencyRateDTO dto) {
        int id = idCounter++;
        storage.put(id, dto);
        return id;
    }

    public void update(int id, CurrencyRateDTO dto) {
        storage.put(id, dto);
    }

    public void delete(int id) {
        storage.remove(id);
    }

    public boolean exists(int id) {
        return storage.containsKey(id);
    }

    public boolean existsByCurrency(String currency) {
        return storage.values().stream()
                .anyMatch(r -> r.getCurrency().equals(currency));
    }
}
