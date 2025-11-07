public class Test {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(5);
        System.out.println(cache.getFirst());//Проверка первого элемента до его существования
        System.out.println(cache.getLast());//Проверка посл эл до его существования
        cache.add("First");
        cache.add("Second");
        // System.out.println(cache.getState());
        cache.add("Third");
        cache.add("Fourth");
        cache.add("Fifth");
        System.out.println(cache.getState());//Просмотр кеша
        cache.add("Sixth");
        System.out.println(cache.getState());//Тест удаления самого старого элемента при превышении n
        cache.remove("Second");
        System.out.println(cache.getState());//Проверка удаления элемента вручную
        System.out.println(cache.exists("Third"));
        System.out.println(cache.exists("Second"));//Проверка существует ли элемент
        System.out.println(cache.getFirst());//Тест уже существующего
        System.out.println(cache.getLast());//То же, что написано выше, но уже с последним
        System.out.println(cache.getItemByIndex(-1));
        System.out.println(cache.getItemByIndex(3));
        System.out.println(cache.getItemByIndex(4));
        cache.add("Seventh");
        System.out.println(cache.getItemByIndex(4));//Тесты по получению элемента по индексу




    


    }
}
