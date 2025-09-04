(ns a)

(defmacro m []
  (require 'b)
  nil)

(defn f []
  (m))
