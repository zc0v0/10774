package com.ruinsexplorer.items;

public class Filter extends Item {
    private FilterType filterType;

    public enum FilterType {
        ND("ND\u6ee4\u955c", "\u4e2d\u548c\u5f3a\u5149", Item.ItemType.FILTER),
        LOW_LIGHT("\u4f4e\u5149\u6ee4\u955c", "\u589e\u5f3a\u6697\u533a\u53ef\u89c1\u5ea6", Item.ItemType.FILTER),
        POLARIZER("\u504f\u632f\u955c", "\u6d88\u9664\u7729\u5149", Item.ItemType.FILTER),
        COLOR_CORRECTION("\u8272\u5f69\u6821\u6b63\u955c", "\u7ea0\u6b63\u8272\u504f", Item.ItemType.FILTER),
        SOFT_FOCUS("\u67d4\u5149\u955c", "\u67d4\u5316\u5149\u7ebf", Item.ItemType.FILTER);

        private final String name;
        private final String description;
        private final Item.ItemType itemType;

        FilterType(String name, String description, Item.ItemType itemType) {
            this.name = name;
            this.description = description;
            this.itemType = itemType;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public Item.ItemType getItemType() {
            return itemType;
        }
    }

    public Filter(FilterType filterType) {
        super(filterType.getItemType(), filterType.getName(), filterType.getDescription(), 1);
        this.filterType = filterType;
    }

    public FilterType getFilterType() {
        return filterType;
    }

    public void setFilterType(FilterType filterType) {
        this.filterType = filterType;
    }

    public static Filter createNDFilter() {
        return new Filter(FilterType.ND);
    }

    public static Filter createLowLightFilter() {
        return new Filter(FilterType.LOW_LIGHT);
    }

    public static Filter createPolarizerFilter() {
        return new Filter(FilterType.POLARIZER);
    }

    public static Filter createColorCorrectionFilter() {
        return new Filter(FilterType.COLOR_CORRECTION);
    }

    public static Filter createSoftFocusFilter() {
        return new Filter(FilterType.SOFT_FOCUS);
    }
}
