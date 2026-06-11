package https.github.com.GabrielPCdS.GabrielPCdS.arquiteturaspring.montadora.api;

import https.github.com.GabrielPCdS.GabrielPCdS.arquiteturaspring.montadora.CarroStatus;
import https.github.com.GabrielPCdS.GabrielPCdS.arquiteturaspring.montadora.Chave;
import https.github.com.GabrielPCdS.GabrielPCdS.arquiteturaspring.montadora.HondaHRV;
import https.github.com.GabrielPCdS.GabrielPCdS.arquiteturaspring.montadora.Motor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carros")
public class TesteFabricaController {

    @Autowired
    @Qualifier("motorTurbo")
    private Motor motor;

    @PostMapping
    public CarroStatus ligarcarro(@RequestBody Chave chave){
        var carro = new HondaHRV(motor);
        return carro.darIgnicao(chave);
    }
}
