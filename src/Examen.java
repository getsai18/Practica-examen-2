import java.util.Scanner;

import queue.ArrayQueue;
import singleList.Job;
import singleList.SingleLinkedList;
import stack.ArrayStack;

public class Examen {
    ArrayQueue<Job> pendientes = new ArrayQueue<>();
    ArrayStack<Job> procesando = new ArrayStack<>();
    SingleLinkedList bitacora = new SingleLinkedList();

    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new Examen().run();
    }

    void run() {
        while (true) {
            System.out.print(">> ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) continue;
            String[] parts = input.split("\\s+");
            String command = parts[0].toUpperCase();

            switch (command) {
                case "ADD":
                    if (parts.length < 2) System.out.println("Falta ID de trabajo");
                    else pendientes.offer(new Job(parts[1]));
                    break;

                case "PROCESS":
                    if (parts.length < 2 || !parts[1].matches("\\d+")) {
                        System.out.println("Número inválido");
                        break;
                    }
                    process(Integer.parseInt(parts[1]));
                    break;

                case "COMMIT":
                    commit();
                    break;

                case "ROLLBACK":
                    if (parts.length < 2 || !parts[1].matches("\\d+")) {
                        System.out.println("Número inválido");
                        break;
                    }
                    rollback(Integer.parseInt(parts[1]));
                    break;

                case "PRINT":
                    print();
                    break;

                case "END":
                    print();
                    System.out.println("=== FIN DEL PROGRAMA ===");
                    return;

                default:
                    System.out.println("Comando inválido.");
            }
        }
    }

    void process(int n) {
        for (int i = 0; i < n; i++) {
            Job job = pendientes.poll();
            if (job == null) break;
            procesando.push(job);
        }
    }

    void commit() {
        Job job;
        while ((job = procesando.pop()) != null) {
            bitacora.add(job);
        }
    }

    void rollback(int m) {
        for (int i = 0; i < m; i++) {
            Job job = bitacora.removeLast();
            if (job == null) break;
            pendientes.offer(job);
        }
    }

    void print() {
        System.out.println("=== ESTADO ACTUAL ===");
        System.out.print("QUEUE (pendientes): ");
        pendientes.print();
        System.out.print("STACK (procesando): ");
        procesando.print();
        System.out.print("BITÁCORA (confirmados): ");
        bitacora.print();
        System.out.println("=======================");
    }
}
