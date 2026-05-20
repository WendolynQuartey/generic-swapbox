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
            this.rightItem = this.leftItem;
    }

    public String describe() {
       return "Left: " + this.leftItem + ", Right: " + this.rightItem;
    }
}
