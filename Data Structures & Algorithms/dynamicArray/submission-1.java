class DynamicArray {
    int size;
    int capacity;
    Object[] arr;

    public DynamicArray(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.arr = new Object[capacity];
    }

    public int get(int i) {
        return (int) arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if (size == capacity) {
            // this means array size is out of bounds now, as we do size++ post adding an element so it means size points to the next empty slot and this means there are no empty slots
            resize();
        }
        arr[size] = n;
        size++;
    }

    public int popback() {
        int val = (int) arr[size - 1];
        arr[size - 1] = null;
        size--;
        return val;
    }

    private void resize() {
        capacity = 2 * capacity;
        arr = java.util.Arrays.copyOf(arr, capacity);
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
