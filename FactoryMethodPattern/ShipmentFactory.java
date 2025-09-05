package FactoryMethodPattern;

public class ShipmentFactory    {
    public Shipment createShipment(String type) {
        if ("STANDARD".equalsIgnoreCase(type)){
            return new StandardShipment() ;
        } else if ("EXPRSS".equalsIgnoreCase(type)){
            return new ExpressShipment() ;

        }
        throw new IllegalArgumentException("Unknown shipment") ;
    }
    
    
}
