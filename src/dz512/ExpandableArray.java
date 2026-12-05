package dz512;

/*
class ExpandableArray для класса товар
- создание (+ с начальной мощностью)
- добавление в конец
- добавление по индексу
- получение элемента по индексу
- удаление элемента по индексу (возвращать удаленный элемент)
- длина/размер
- isEmpty()
- indexOf - индекс вхождения элемента
- toString
 */

public class ExpandableArray {
    private Product[] arr;
    private int count = 0;

    public ExpandableArray(int capacity) {
        arr = new Product[capacity];
    }

    private void extendIfNecessary() {
        if (count == arr.length) {
            Product[] mas = new Product[arr.length * 2];
            for (int i = 0; i < count; ++i) {
                mas[i] = arr[i];
            }
            arr = mas;
        }
    }

    public void add(Product product) {
        extendIfNecessary();
        arr[count] = product;
        ++count;
    }

    public void add(int position, Product product) {
        extendIfNecessary();
        for(int i = count; i > position; --i) {
            arr[i] = arr[i-1];
        }
        arr[position] = product;
        ++count;
    }

    public Product getProduct(int index) {
        if (index >= 0 && index < count) {
            return arr[index];
        } else {
            return null;
        }
    }

    public Product remove(int index) {
        if (index >= 0 && index < count) {
            Product p = arr[index];
            for(int i = index; i < count - 1; ++i) {
                arr[i] = arr[i + 1];
            }
            --count;
            return p;
        } else {
            return null;
        }
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int indexOf(Product product) {
        for(int i = 0; i < count; ++i) {
            if (arr[i].equals(product)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        String s = "ExpandableArray\n";
        for(int i = 0; i < count; ++i) {
            s += arr[i] + "\n";
        }
        return s;
    }

    public static void main(String[] args) {
        Product p1 = new ChemistryProduct("Cosmetics", "555", "Shimmer and Shine",
                20860.0, 9, 130, true);
        Product p2 = new FoodProduct("Bolshevichka", "777", "Food", 800.0, 0, -1, true);
        Product p3 = new ClothesProduct("Bloose", "333", "Clothes", 1000.0, 2, 46, "Cotton");

        ExpandableArray expandableArray = new ExpandableArray(2);
        expandableArray.add(p1);
        expandableArray.add(p2);
        expandableArray.add(1, p3);
        System.out.println(expandableArray);
        System.out.println(expandableArray.indexOf(p2));
        System.out.println(expandableArray.size());
        System.out.println("Получение элемента по индексу 1:");
        System.out.println(expandableArray.getProduct(1));
        expandableArray.remove(1);
        System.out.println("После удаления:");
        System.out.println(expandableArray);
    }

}
