package br.com.fiap.winery;

import br.com.fiap.stubclasses.WineStockService;
import br.com.fiap.stubclasses.WineWarningService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URL;

public class ApplicationClient2 {
    public static void main(String[] args) throws Exception{
        String WSDL = "http://localhost:8085/WineStockService?wsdl";
        String TARGET = "http://winery.fiap.com.br/";
        String QNAME = "WineStockServiceImplementationService";

        URL url = new URL(WSDL);
        QName qName = new QName(TARGET, QNAME);

        Service service = Service.create(url, qName);

        WineStockService wineStockService =
                service.getPort(WineStockService.class);

        String order = wineStockService.placeOrder("Merlot",2);
        System.out.println(order);

        WSDL = "http://localhost:8086/WineWarningService?wsdl";
        TARGET = "http://winery.fiap.com.br/";
        QNAME = "WineWarningServiceImplementationService";

        URL url2 = new URL(WSDL);
        QName qName2 = new QName(TARGET, QNAME);

        Service service2 = Service.create(url2, qName2);

        WineWarningService wineWarningService = service2.getPort(WineWarningService.class);

        String warn = wineWarningService.sendWarn();
        System.out.println(warn);
    }
}
