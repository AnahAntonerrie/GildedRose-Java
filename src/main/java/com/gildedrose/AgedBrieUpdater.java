package com.gildedrose;

final class AgedBrieUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {
        increaseQuality(item);
        decrementSellIn(item);

        if (item.sellIn < 0) {
            increaseQuality(item);
        }
    }
}
