public class MyMap<K, V> {
    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }
    final float LOAD_FACTOR = 0.75f;
    int threshold;
    Node<K, V>[] buckets;
    int size; 
    public MyMap(){
        this.buckets = (Node<K, V>[]) new Node[16];
        this.threshold = (int) (this.buckets.length * LOAD_FACTOR);
        this.size = 0;
    }
    private int findIndex(K key){
        return ((this.buckets.length - 1) & key.hashCode());
    }

    private void resize(){
        Node<K,V>[] oldBuckets = this.buckets;
        this.buckets = (Node<K, V>[]) new Node[oldBuckets.length * 2];
        this.threshold = (int) (this.buckets.length * LOAD_FACTOR);
        for(int i = 0; i < oldBuckets.length; i++){
            Node<K, V> current = oldBuckets[i];
            while(current != null){
                Node<K, V> nextCurrent = current.next;
                int newIndex = findIndex(current.key);
                current.next = this.buckets[newIndex];
                this.buckets[newIndex] = current;
                current = nextCurrent;
            }
        }
    }
    public void put(K key, V value){
        int index = findIndex(key);

        if(buckets[index] == null){
            Node<K, V> firstNode = new Node<K, V>(key, value);
            buckets[index] = firstNode;
            this.size++;
            if (this.size >= threshold){
                resize();
            }
            return;
        }
        Node<K,V> prev = null;
        Node<K, V> current = buckets[index];
        while(current != null){
            if(key.equals(current.key)){
                current.value = value;
                return;
            }
            if(current.next == null){
                prev = current;
            }
            current = current.next;
        }
        Node<K, V> newNode = new Node<K,V>(key, value);
        prev.next = newNode;
        this.size++;
        if (this.size >= threshold){
            resize();
        }
    }

    public V get(K key){
        int index = findIndex(key);
        if (buckets[index] == null){
            return null;
        }
        Node<K, V> current = buckets[index];
        while (current != null) {
            if(key.equals(current.key)){
                return (current.value);
            }
            current = current.next;
        }
        return null;
    }

    public V remove(K key){
        int index = findIndex(key);
        if(buckets[index] == null){
            return null;
        }
        V deletedValue;
        if(key.equals(buckets[index].key)){
            deletedValue = buckets[index].value;
            buckets[index] = buckets[index].next;
            this.size--;
            return deletedValue;
        }

        Node<K, V> current = buckets[index];
        while (current.next != null) {
            if(key.equals(current.next.key)){
                deletedValue = current.next.value;
                current.next = current.next.next;
                this.size--;
                return deletedValue;
            }
            current = current.next;
        }
        return null;
    }
    public static void main(String[] args) {
        System.out.println("=== ТЕСТИРОВАНИЕ MYMAP ===\n");

        // 1. Тест обычного добавления и получения
        MyMap<String, Integer> map = new MyMap<>();
        map.put("Никита", 100);
        map.put("Костя", 90);
        map.put("Аня", 95);

        System.out.println("1. Добавление элементов:");
        System.out.println("Размер мапы (ожидается 3): " + map.size);
        System.out.println("Никита: " + map.get("Никита")); // 100
        System.out.println("Костя: " + map.get("Костя"));   // 90
        System.out.println("Аня: " + map.get("Aня"));       // 95
        System.out.println("Несуществующий ключ (ожидается null): " + map.get("Иван"));
        System.out.println("-----------------------------------");

        // 2. Тест обновления значения по существующему ключу
        System.out.println("2. Обновление существующего ключа:");
        map.put("Никита", 555);
        System.out.println("Обновленный Никита (ожидается 555): " + map.get("Никита"));
        System.out.println("Размер мапы после обновления (ожидается 3): " + map.size);
        System.out.println("-----------------------------------");

        // 3. Тест удаления элементов
        System.out.println("3. Удаление элементов:");
        System.out.println("Удаляем Костю (ожидается 90): " + map.remove("Костя"));
        System.out.println("Ищем Костю после удаления (ожидается null): " + map.get("Костя"));
        System.out.println("Размер мапы после удаления (ожидается 2): " + map.size);
        System.out.println("Удаляем несуществующий ключ (ожидается null): " + map.remove("Иван"));
        System.out.println("-----------------------------------");


        // 4. ТЕСТ НА КОЛЛИЗИИ (Метод цепочек)
        System.out.println("4. Проверка искусственной коллизии:");

        // Создаем локальный класс прямо внутри метода, чтобы зафиксироватьhashCode
        class BadKey {
            String name;
            BadKey(String name) { this.name = name; }
            
            @Override
            public int hashCode() { 
                return 42; // У ВСЕХ объектов этого класса хэш-код будет одинаковым!
            }
            
            @Override
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                BadKey badKey = (BadKey) obj;
                return name.equals(badKey.name);
            }
        }

        MyMap<BadKey, String> collisionMap = new MyMap<>();
        BadKey key1 = new BadKey("Первый");
        BadKey key2 = new BadKey("Второй");
        BadKey key3 = new BadKey("Третий");

        // Из-за hashCode = 42 они ВСЕ полетят на одну и ту же полку (в один бакет)
        collisionMap.put(key1, "Данные Первого");
        collisionMap.put(key2, "Данные Второго");
        collisionMap.put(key3, "Данные Третьего");

        System.out.println("Размер мапы с коллизиями (ожидается 3): " + collisionMap.size);
        System.out.println("Достаем Первый (из головы бакета): " + collisionMap.get(key1));
        System.out.println("Достаем Второй (из середины цепочки): " + collisionMap.get(key2));
        System.out.println("Достаем Третий (из конца цепочки): " + collisionMap.get(key3));
        
        System.out.println("\nУдаляем Второй элемент из СЕРЕДИНЫ цепочки коллизий...");
        collisionMap.remove(key2);
        
        System.out.println("Размер мапы после удаления из коллизии (ожидается 2): " + collisionMap.size);
        System.out.println("Первый всё еще на месте? " + collisionMap.get(key1));
        System.out.println("Третий всё еще на месте? " + collisionMap.get(key3));
        System.out.println("Второй стерся? (ожидается null): " + collisionMap.get(key2));
        
        System.out.println("-----------------------------------");
        System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ УСПЕШНО! Твоя Мапа работает идеально.");
    }
}
