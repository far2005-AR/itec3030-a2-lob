package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.trader.Trader;
import ca.yorku.cmg.lob.tradestandards.IOrder;

/**
 * Interface for accessing TradingStrategy functionality.
 */
public interface ITradingStrategy {
    IOrder actOnEvent(Event e, Trader trader, int pos, int price);
}