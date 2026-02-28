


public class DeadLock {
    private static final Object resource_1 = new Object();
    private static final Object resource_2 = new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (resource_1) {
                System.out.println("Первый поток:симуляция работы с первым ресурсом\n...");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Первый поток: ожидание пока не освободится второй ресурс");
                synchronized (resource_2) {
                    System.out.println("[!!!] Первый поток: симуляция работы со вторым ресурсом [!!!]");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (resource_2) {
                System.out.println("Второй поток: симуляция работы со вторым ресурсом\n...");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Второй поток: ожидание пока не освободится первый ресурс");
                synchronized (resource_1) {
                    System.out.println("[!!!] Второй поток: симуляция работы с первым ресурсом [!!!]");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}