# Winery SOAP Web Services

This project was developed to practice the creation and consumption of SOAP Web Services using Java and Maven.

The idea is to simulate a simple winery system where it is possible to:

- View the wine menu
- Place wine orders
- Receive stock warning messages

## Technologies used

- Java
- Maven
- JAX-WS
- SOAP
- WSDL

## Project structure

The project is divided into three parts:

**WinerySys**

Responsible for publishing the web services.

Services available:
- WineStockService
- WineWarningService

**WineStockClient**

Client application that consumes the service and displays the wine menu.

**WineOrderClient**

Client application that sends an order request and receives a stock warning.

## Running the project

1. Run the `Loader` class in the `WinerySys` project.
2. The services will be available at:
- http://localhost:8085/WineStockService
- http://localhost:8086/WineWarningService
3. Run the client applications to test the services.
## Example output
- Pedido confirmado! Vinho: Merlot Quantidade: 2
- Estoque insuficiente!

## Author

Bruno Otavio Oliveira  
Software Engineering Student - FIAP - RM:556196

Adolfo Kentaro Hada  
Software Engineering Student - FIAP - RM:556884

Guilherme Flores Pereira de Almeida  
Software Engineering Student - FIAP - RM:554948

Luiz Fernando de Aragão  
Software Engineering Student - FIAP - RM:555561

Marcello Moreira  
Software Engineering Student - FIAP - RM:RM557531
