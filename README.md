Repro for [ASYNC-249](https://clojure.atlassian.net/browse/ASYNC-249).

```
clj

(binding [*compile-path* "target"] (compile 'a))
(load "/b")
```
