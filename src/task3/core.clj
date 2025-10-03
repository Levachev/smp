(ns task3.core)


(defn custom-map [f collection]
  (reduce #(conj %1 (f %2)) [] collection))

(defn custom-filter [pred collection]
  (apply list (reduce #(if (pred %2)
                         (conj %1 %2)
                         %1) [] collection)))

(defn -main []
  (println (custom-filter even? '(1 2 3 4)))
  (println (custom-filter odd? '(1 2 3 4)))
  (println (custom-filter pos? '(-1 0 1 -2 3 -4 6)))


  (println (custom-map inc '(1 2 3)))
  (println (custom-map (fn [n] (* n 3)) '(1 2 3)))
  (println (custom-map char '(97 98 99)))
  (println (custom-map int '(\a \b \c))))