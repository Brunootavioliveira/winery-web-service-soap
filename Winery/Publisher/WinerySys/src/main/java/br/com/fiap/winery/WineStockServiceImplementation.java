package br.com.fiap.winery;

import br.com.fiap.winery.service.WineStockService;
import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.service.WineStockService")
public class WineStockServiceImplementation implements WineStockService {
    @Override
    public String getMenu() {
        return "Menu de Vinhos: \n" +
                "Cabernet Sauvignon \n" +
                "Merlot \n" +
                "Pinot Noir \n" +
                "Chardonnay";
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado! Vinho: " + name + " - Quantidade: " + quantity ;
    }
}
