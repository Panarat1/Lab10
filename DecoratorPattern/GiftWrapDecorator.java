package DecoratorPattern;

import FactoryMethodPattern.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator {
    public GiftWrapDecorator (Shipment warppedShipment) {
        super(warppedShipment ,  warppedShipment) ;
    }

    @Override 
    public String getInfo() {
        return super.getInfo() + " + Gift Wraped" ;
    }

    @Override 
    public double getCost() {
        return super.getCost() + 50.0 ;
        
    }
    
}
