package com.gildedrose;

/**
 * Applies the daily update rules for one kind of item.
 */
interface ItemUpdater {

    void update(Item item);

    default void increaseQuality(Item item) {
        if (item.quality < 50) {
            item.quality++;
        }
    }

    default void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality--;
        }
    }

    default void decrementSellIn(Item item) {
        item.sellIn--;
    }
}
