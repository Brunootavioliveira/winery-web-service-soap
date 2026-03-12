package br.com.fiap.winery;

import javax.xml.namespace.QName;

import br.com.fiap.stubclasses.WineStockService;
import jakarta.xml.ws.Service;
import org.jvnet.staxex.util.FinalArrayList;

import java.net.URL;

public class ApllicationClient1 {
    public static void main(String[] args) throws Exception{
        final String WSDL = "http://localhost:8085/WineStockService?wsdl";
        final String TARGET = "http://winery.fiap.com.br/";
        final String QNAME = "WineStockServiceImplementationService";

        URL url = new URL(WSDL);

        QName qName = new QName(TARGET, QNAME);

        Service service = Service.create(url,qName);
        WineStockService wineStockService = service.getPort(WineStockService.class);

        String menu = wineStockService.getMenu();
        System.out.println(menu);

    }
}
