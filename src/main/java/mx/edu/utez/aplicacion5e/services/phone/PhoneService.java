package mx.edu.utez.aplicacion5e.services.phone;

import mx.edu.utez.aplicacion5e.models.phone.PhoneRepository;
import org.springframework.stereotype.Service;

@Service
public class PhoneService {
    private PhoneRepository phoneRepository;

    public PhoneService(PhoneRepository phoneRepository){
        this.phoneRepository = phoneRepository;
    }
}
