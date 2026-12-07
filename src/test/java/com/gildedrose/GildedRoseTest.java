package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Characterization tests: they describe the behaviour of the legacy code as it
 * is today, including behaviour that may later be considered incorrect.
 */
class GildedRoseTest {

    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";

    @Test
    void normalItemLosesOneQualityPointPerDay() {
        Item item = update(new Item("+5 Dexterity Vest", 10, 20));

        assertEquals(9, item.sellIn);
        assertEquals(19, item.quality);
    }

    @Test
    void normalItemQualityNeverBecomesNegative() {
        Item item = update(new Item("+5 Dexterity Vest", 10, 0));

        assertEquals(9, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void normalItemDegradesTwiceAsFastAfterSellByDate() {
        Item item = update(new Item("+5 Dexterity Vest", 0, 10));

        assertEquals(-1, item.sellIn);
        assertEquals(8, item.quality);
    }

    @Test
    void normalItemQualityStopsAtZeroAfterSellByDate() {
        Item item = update(new Item("+5 Dexterity Vest", 0, 1));

        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void agedBrieGainsOneQualityPointPerDay() {
        Item item = update(new Item(AGED_BRIE, 2, 0));

        assertEquals(1, item.sellIn);
        assertEquals(1, item.quality);
    }

    @Test
    void agedBrieGainsTwoQualityPointsAfterSellByDate() {
        Item item = update(new Item(AGED_BRIE, 0, 10));

        assertEquals(-1, item.sellIn);
        assertEquals(12, item.quality);
    }

    @Test
    void agedBrieQualityNeverExceedsFifty() {
        Item item = update(new Item(AGED_BRIE, 2, 49));

        assertEquals(1, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void agedBrieQualityStaysAtFiftyWhenAlreadyFifty() {
        Item item = update(new Item(AGED_BRIE, 2, 50));

        assertEquals(1, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void sulfurasNeverChanges() {
        Item item = update(new Item(SULFURAS, 0, 80));

        assertEquals(0, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void sulfurasWithNegativeSellInNeverChanges() {
        Item item = update(new Item(SULFURAS, -1, 80));

        assertEquals(-1, item.sellIn);
        assertEquals(80, item.quality);
    }

    @Test
    void backstagePassGainsOneQualityPointWhenMoreThanTenDaysRemain() {
        Item item = update(new Item(BACKSTAGE_PASS, 15, 20));

        assertEquals(14, item.sellIn);
        assertEquals(21, item.quality);
    }

    @Test
    void backstagePassGainsTwoQualityPointsWhenTenDaysOrLessRemain() {
        Item item = update(new Item(BACKSTAGE_PASS, 10, 20));

        assertEquals(9, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void backstagePassGainsTwoQualityPointsWhenSixDaysRemain() {
        Item item = update(new Item(BACKSTAGE_PASS, 6, 20));

        assertEquals(5, item.sellIn);
        assertEquals(22, item.quality);
    }

    @Test
    void backstagePassGainsThreeQualityPointsWhenFiveDaysOrLessRemain() {
        Item item = update(new Item(BACKSTAGE_PASS, 5, 20));

        assertEquals(4, item.sellIn);
        assertEquals(23, item.quality);
    }

    @Test
    void backstagePassQualityDropsToZeroAfterConcert() {
        Item item = update(new Item(BACKSTAGE_PASS, 0, 20));

        assertEquals(-1, item.sellIn);
        assertEquals(0, item.quality);
    }

    @Test
    void backstagePassQualityNeverExceedsFifty() {
        Item item = update(new Item(BACKSTAGE_PASS, 5, 49));

        assertEquals(4, item.sellIn);
        assertEquals(50, item.quality);
    }

    @Test
    void conjuredItemCurrentlyBehavesLikeANormalItem() {
        Item item = update(new Item("Conjured Mana Cake", 3, 6));

        assertEquals(2, item.sellIn);
        assertEquals(5, item.quality);
    }

    @Test
    void eachItemIsUpdatedIndependently() {
        Item[] items = new Item[] {
                new Item("+5 Dexterity Vest", 10, 20),
                new Item(AGED_BRIE, 2, 0),
                new Item(SULFURAS, 0, 80),
                new Item(BACKSTAGE_PASS, 15, 20)
        };

        new GildedRose(items).updateQuality();

        assertEquals(9, items[0].sellIn);
        assertEquals(19, items[0].quality);
        assertEquals(1, items[1].sellIn);
        assertEquals(1, items[1].quality);
        assertEquals(0, items[2].sellIn);
        assertEquals(80, items[2].quality);
        assertEquals(14, items[3].sellIn);
        assertEquals(21, items[3].quality);
    }

    private static Item update(Item item) {
        GildedRose app = new GildedRose(new Item[] { item });
        app.updateQuality();
        return app.items[0];
    }
}
