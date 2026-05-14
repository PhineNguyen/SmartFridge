package com.tienproject.smartfridge.entity.Enum;

public enum Unit {
    GRAM("g"),
    KILOGRAM("kg"),
    MILLILITER("ml"),
    LITER("l"),
    PIECE("pcs"),//cái/trái
    SPOON("spoon");

    private final String symbol;

    Unit(String symbol){
        this.symbol = symbol;
    }
    public String getSymbol(){
        return symbol;
    }
}
