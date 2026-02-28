public class LiveLock {
    private static final Object resource1 = new Object(); //молоток
    private static final Object resource2 = new Object(); //гвозди
    private static boolean hasResource1_1 = false;
    private static boolean hasResource1_2 = false;
    private static boolean hasResource2_1 = false;
    private static boolean hasResource2_2 = false;

    public static void main(String[] args) {
        Thread worker1 = new Thread(() -> {
            while (!hasResource1_1 || !hasResource1_2) {
                if (!hasResource1_1 && !hasResource2_1) {
                    synchronized (resource1) {
                        hasResource1_1 = true;
                        System.out.println("Рабочий 1: взял молоток");
                    }
                }
                else if (!hasResource1_2&& !hasResource2_2) {
                    synchronized (resource2) {
                        hasResource1_2 = true;
                        System.out.println("Рабочий 1: взял гвозди");
                    }
                }

                else if (!hasResource1_1 && hasResource2_1) {
                    System.out.println("Рабочий 1: просит молоток у Рабочего 2");
                    synchronized (resource2) {
                        hasResource1_2 = false;
                        System.out.println("Рабочий 1: отдал гвозди Рабочему 2");
                    }
                }
                else if (!hasResource1_2 && hasResource2_2) {
                    System.out.println("Рабочий 1: просит гвозди у Рабочего 2");
                    synchronized (resource1) {
                        hasResource1_1 = false;
                        System.out.println("Рабочий 1: отдал молоток Рабочему 2");
                    }
                }
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
            System.out.println("Рабочий 1: получил оба ресурса!");
            hasResource1_1 = false;
            hasResource1_2 = false;
        });

        Thread worker2 = new Thread(() -> {
            while (!hasResource2_1 || !hasResource2_2) {
                if (!hasResource2_2&&!hasResource1_2) {
                    synchronized (resource2) {
                        hasResource2_2 = true;
                        System.out.println("Рабочий 2: взял гвозди");
                    }
                }
                else if (!hasResource2_1&&!hasResource1_1) {
                    synchronized (resource1) {
                        hasResource2_1 = true;
                        System.out.println("Рабочий 2: взял молоток");
                    }
                }


                else if (!hasResource2_1 && hasResource1_1) {
                    System.out.println("Рабочий 2: просит молоток у Рабочего 1");
                    synchronized (resource2) {
                        hasResource2_2 = false;
                        System.out.println("Рабочий 2: отдал гвозди Рабочему 1");
                    }

                }
                else if (!hasResource2_2 && hasResource1_2) {
                    System.out.println("Рабочий 2: просит молоток у Рабочего 1");
                    synchronized (resource1) {
                        hasResource2_1 = false;
                        System.out.println("Рабочий 2: отдал молоток Рабочему 1");
                    }

                }
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
            System.out.println("Рабочий 2: получил оба ресурса!");
            hasResource2_1 = false;
            hasResource2_2 = false;
        });

        worker1.start();
        worker2.start();
    }
}