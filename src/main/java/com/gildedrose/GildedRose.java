package com.gildedrose;

class GildedRose {

    private static final String AGED_BRIE_NAME = "Aged Brie";
    private static final String BACKSTAGE_PASS_NAME = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS_NAME = "Sulfuras, Hand of Ragnaros";

    private static final ItemUpdater AGED_BRIE_UPDATER = new AgedBrieUpdater();
    private static final ItemUpdater BACKSTAGE_PASS_UPDATER = new BackstagePassUpdater();
    private static final ItemUpdater SULFURAS_UPDATER = new SulfurasUpdater();
    private static final ItemUpdater NORMAL_ITEM_UPDATER = new NormalItemUpdater();

    final Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updaterFor(item).update(item);
        }
    }

    private static ItemUpdater updaterFor(Item item) {
        if (item.name.equals(SULFURAS_NAME)) {
            return SULFURAS_UPDATER;
        }
        if (item.name.equals(AGED_BRIE_NAME)) {
            return AGED_BRIE_UPDATER;
        }
        if (item.name.equals(BACKSTAGE_PASS_NAME)) {
            return BACKSTAGE_PASS_UPDATER;
        }
        return NORMAL_ITEM_UPDATER;
    }
}
