package fr.rmrtechs.kata.queue.timeneededtobuytickets;

import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {

        Queue<Integer> queue = new ArrayDeque<>();
        int time = 0;

        for (int i = 0; i < tickets.length; i++) {
            queue.add(i);
        }

        while (!queue.isEmpty() && tickets[k] != 0) {
            int current = queue.peek();
            if(tickets[current] > 0) {
                tickets[current]--;
                time++;
                queue.add(queue.poll());
            } else {
                queue.poll();
            }
        }

        return time;
    }

    // Au lieu de simuler la file seconde par seconde, on calcule directement
    // combien de tickets chaque personne peut acheter avant que la personne k termine.
    //
    // La personne k a besoin de tickets[k] tours pour terminer.
    // - Les personnes avant ou à la position k peuvent acheter au maximum tickets[k] tickets.
    // - Les personnes après k ont un tour de moins, car k termine avant qu'elles
    //   puissent effectuer leur dernier tour.
    //
    // Pour chaque personne, on prend donc le minimum entre le nombre de tickets
    // qu'elle souhaite acheter et le nombre de tours qu'elle peut effectuer avant k.
    public int perfTimeRequiredToBuy(int[] tickets, int k) {
        int time = 0;

        for (int i = 0; i < tickets.length; i++) {
            time += Math.min(tickets[i], tickets[k] - (i > k ? 1 : 0));
        }

        return time;
    }
}
