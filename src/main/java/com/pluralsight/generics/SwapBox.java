package com.pluralsight.generics;

public class SwapBox<T> {
    private T leftItem;
    private T rightItem;

    public SwapBox(T leftItem, T rightItem){
        this.leftItem = leftItem;
        this.rightItem = rightItem;
    }

    //region getters/setters
    public T getLeftItem() {
        return leftItem;
    }

    public void setLeftItem(T leftItem) {
        this.leftItem = leftItem;
    }

    public T getRightItem() {
        return rightItem;
    }

    public void setRightItem(T rightItem) {
        this.rightItem = rightItem;
    }
    //endregion

    public void swap() {
            T temp = this.leftItem;
            this.leftItem = this.rightItem;
            this.rightItem = temp;
    }

    public String describe() {
       return "Left: " + this.leftItem + ", Right: " + this.rightItem;
    }

    public boolean itemsMatch() {
        return this.rightItem == this.leftItem;
    }

    public boolean contains(T item) {
        if (item instanceof String) {
            String stringItem = (String) item;
            if (this.rightItem instanceof String) {
                String rightString = (String) rightItem;
                return rightString.contains(stringItem);

            } else if (this.leftItem instanceof String) {
                String leftString = (String) leftItem;
                return leftString.contains(stringItem);
            }
        }
        return false;
    }
}
