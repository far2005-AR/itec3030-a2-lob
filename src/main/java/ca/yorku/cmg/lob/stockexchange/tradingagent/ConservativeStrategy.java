package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.orderbook.Ask;
import ca.yorku.cmg.lob.orderbook.Bid;
import ca.yorku.cmg.lob.stockexchange.events.BadNews;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.GoodNews;
import ca.yorku.cmg.lob.trader.Trader;
import ca.yorku.cmg.lob.tradestandards.IOrder;

/**
 * Conservative trading strategy - reacts cautiously to news events.
 */
public class ConservativeStrategy implements ITradingStrategy {
    
    @Override
    public IOrder actOnEvent(Event e, Trader trader, int pos, int price) {
        IOrder newOrder = null;
        
        if (e instanceof GoodNews) {
            newOrder = new Bid(trader, e.getSecrity(), 
                             (int) Math.round(price * 1.05), 
                             (int) Math.round(pos * 0.2), 
                             e.getTime());
        } else if (e instanceof BadNews) {
            newOrder = new Ask(trader, e.getSecrity(), 
                             (int) Math.round(price * 0.95), 
                             (int) Math.round(pos * 0.2), 
                             e.getTime());
        } else {
            System.out.println("Unknown event type");
        }
        
        return newOrder;
    }
}