package lt.webdev.currency.service;

import lt.webdev.currency.dto.CurrencyRateDTO;
import lt.webdev.currency.exception.*;
import lt.webdev.currency.repository.RateRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class RateService {
    private final RateRepository repo;
    private final Random random = new Random();

    public RateService(RateRepository repo) {
        this.repo = repo;
    }

    public List<CurrencyRateDTO> getAll() {
        return repo.findAll();
    }

    public CurrencyRateDTO getById(int id) {
        if (!repo.exists(id)) {
            throw new RateNotFoundException("Rate with id " + id + " not found");
        }
        return repo.findById(id);
    }

    public int create(CurrencyRateDTO dto) {
        if (repo.existsByCurrency(dto.getCurrency())) {
            throw new RateAlreadyExistsException("Currency already exists");
        }
        return repo.save(dto);
    }

    public void update(int id, CurrencyRateDTO dto) {
        if (!repo.exists(id)) {
            throw new RateNotFoundException("Cannot update: id not found");
        }
        repo.update(id, dto);
    }

    public void delete(int id) {

        if (!repo.exists(id)) {
            throw new RateNotFoundException("Cannot delete: id not found");
        }

        if (random.nextBoolean()) {
            throw new RandomDeleteException("Random failure during delete!");
        }

        repo.delete(id);
    }
}
