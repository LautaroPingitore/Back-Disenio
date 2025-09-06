package agregacion.services.impl;

import agregacion.models.repositories.ISpamRepository;
import agregacion.services.ISpamService;
import org.springframework.stereotype.Service;

@Service
public class SpamService implements ISpamService {
    private ISpamRepository spamRepository;

    public SpamService(ISpamRepository spamRepository) {
        this.spamRepository = spamRepository;
    }

    // TODO
    @Override
    public Boolean esSpam(String texto) {
        return null;
    }

    @Override
    public Boolean agregarComoSpam(String texto) {
        return null;
    }
}
