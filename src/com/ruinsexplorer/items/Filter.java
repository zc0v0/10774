package com.ruinsexplorer.items;

public class Filter extends Item {
    private FilterType filterType;

    public enum FilterType {
        ND("ND滤镜", "中和强光", Item.ItemType.FILTER),
        LOW_LIGHT("低光滤镜", "增强暗区可见度", Item.ItemType.FILTER),
        POLARIZER("偏振镜", "消除眩光", Item.ItemType.FILTER),
        COLOR_CORRECTION("色彩校正镜", "纠正色偏", Item.ItemType.FILTER),
        SOFT_FOCUS("柔光镜", "柔化光线", Item.ItemType.FILTER);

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
