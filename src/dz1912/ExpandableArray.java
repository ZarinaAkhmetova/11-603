package dz1912;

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

/**
 * Класс "расширяемый массив"
 */
public class ExpandableArray {
    /**
     * внутренний обычный массив
     */
    private Product[] arr;
    /**
     * реальное количество элементов
     */
    private int count = 0;

    /**
     * конструктор
     * @param capacity начальный размер массива
     */
    public ExpandableArray(int capacity) {
        arr = new Product[capacity];
    }

    /**
     * метод выделяет больше памяти, если нужно
     */
    private void extendIfNecessary() {
        if (count == arr.length) {
            Product[] mas = new Product[arr.length * 2];
            for (int i = 0; i < count; ++i) {
                mas[i] = arr[i];
            }
            arr = mas;
        }
    }

    /**
     * метод добавляет элемент в конец
     * @param product добавляемый элемент
     */
    public void add(Product product) {
        extendIfNecessary();
        arr[count] = product;
        ++count;
    }

    /**
     * метод вставляет элемент
     * @param position индекс позиции, куда вставлять
     * @param product вставляемый элемент
     */
    public void add(int position, Product product) {
        extendIfNecessary();
        for(int i = count; i > position; --i) {
            arr[i] = arr[i-1];
        }
        arr[position] = product;
        ++count;
    }

    /**
     * Метод предоставляет элемент из массива по индексу
     * @param index индекс
     * @return элемент, стоящий в массиве по указанному индексу
     */
    public Product getProduct(int index) {
        if (index >= 0 && index < count) {
            return arr[index];
        } else {
            return null;
        }
    }

    /**
     * Метод удаляет элемент, стоящий по указанному индексу
     * @param index индекс
     * @return элемент, который был удалён
     */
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

    /**
     * Метод возвращает реальный размер массива
     * @return реальное количество элементов
     */
    public int size() {
        return count;
    }

    /**
     * Метод определяет, пуст ли массиы
     * @return true, если в массиве нет элементов, и false в противном случае
     */
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Метод возвращает индекс, по которому стоит указанный элемент (первое его вхождение)
     * @param product искомый элемент
     * @return индекс элемента; -1, если элемента в массиве нет
     */
    public int indexOf(Product product) {
        for(int i = 0; i < count; ++i) {
            if (arr[i].equals(product)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Метод формирует строковое представление объекта
     * @return строка с описанием объекта
     */
    @Override
    public String toString() {
        String s = "ExpandableArray\n";
        for(int i = 0; i < count; ++i) {
            s += arr[i] + "\n";
        }
        return s;
    }

    /**
     * Метод main (точка входа в программу)
     * @param args аргументы командной строки
     */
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
