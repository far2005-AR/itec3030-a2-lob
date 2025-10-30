package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * Factory for creating TradingAgent instances with specified types and strategies.
 */
public class TradingAgentFactory extends AbstractTradingAgentFactory {
    
    @Override
    public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {
        ITradingStrategy strategy;
        
        // Create the appropriate strategy
        if ("Aggressive".equalsIgnoreCase(style)) {
            strategy = new AggressiveStrategy();
        } else if ("Conservative".equalsIgnoreCase(style)) {
            strategy = new ConservativeStrategy();
        } else {
            throw new IllegalArgumentException("Unknown strategy style: " + style);
        }
        
        // Create the appropriate agent type with the strategy
        if ("Institutional".equalsIgnoreCase(type)) {
            return new TradingAgentInstitutional(t, e, n, strategy);
        } else if ("Retail".equalsIgnoreCase(type)) {
            return new TradingAgentRetail(t, e, n, strategy);
        } else {
            throw new IllegalArgumentException("Unknown agent type: " + type);
        }
    }
}