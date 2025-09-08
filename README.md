Repro for [ASYNC-249](https://clojure.atlassian.net/browse/ASYNC-249).

```
rm -rf classes/*

clj

(compile 'a)
(load "/b")
```
