package com.gildedrose;

final class NormalItemUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {
        decreaseQuality(item);
        decrementSellIn(item);

        if (item.sellIn < 0) {
            decreaseQuality(item);
        }
    }
}
