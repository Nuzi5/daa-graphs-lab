import java.util.ArrayDeque;                                   // быстрая реализация очереди
import java.util.ArrayList;                                    // динамический список, для списков смежности
import java.util.Deque;                                        // интерфейс очереди: offer() в конец, poll() из начала
import java.util.List;                                         // интерфейс списка

class Solution {                                              

    public boolean canFinish(int numCourses, int[][] prerequisites) {   // глав метод, отвечаем на можно ли пройти все курсы?

        List<List<Integer>> graph = new ArrayList<>();         // список смежности-- graph.get(b) это курсы, которые открывает b
        for (int i = 0; i < numCourses; i++) {                 // для каждого курса
            graph.add(new ArrayList<>());                      // создаем пустой список тех кого он открывает
        }

        int[] inDegree = new int[numCourses];                  // inDegree[a] = сколько у курса a еще не пройдено курсов которые нужно пройти перед ним

        for (int[] p : prerequisites) {                        // каждая пара p = [a, b] значит -- чтобы взять a, сначала пройди b
            int a = p[0];                                      // курс
            int b = p[1];                                      // его обязательный курс который нужно пройти
            graph.get(b).add(a);                               // ребро b -> a  (b открывает a)
            inDegree[a]++;                                     // у курса a стало на один обязательный курс больше
        }

        Deque<Integer> queue = new ArrayDeque<>();             // очередь курсов, которые можно брать прямо сейчас
        for (int i = 0; i < numCourses; i++) {                 // ищем курсы без обязательных пред курсов
            if (inDegree[i] == 0) {                            // ни одного такого значит можно брать сразу
                queue.offer(i);                                // кладем в очередь
            }
        }

        int taken = 0;                                         // количество сколько курсов мы смогли пройти

        while (!queue.isEmpty()) {                             // пока есть доступные курсы
            int course = queue.poll();                         // берем курс из начала очереди
            taken++;                                           // проходим его
            for (int next : graph.get(course)) {               // смотрим все курсы, для которых он был обязательным пред курсом
                inDegree[next]--;                              // у них стало на один непройденный обяз курс меньше
                if (inDegree[next] == 0) {                     // если таких обяз курсов больше не осталось
                    queue.offer(next);                         // этот курс теперь доступен значит кладем в очередь
                }
            }
        }

        return taken == numCourses;                            // прошли все значит true; кто-то застрял в цикле значит false
    }
}
