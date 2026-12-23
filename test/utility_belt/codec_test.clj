(ns utility-belt.codec-test
  (:require [clojure.test :refer [deftest is testing]]
            [utility-belt.codec :as codec]
            [utility-belt.hashing :as hashing]))

(deftest same-bytes-test
  (testing "not same"
    (is (not (codec/same-bytes? (codec/->bytes "abcdef1234")
                                (codec/->bytes "badef1234")))))
  (testing "same"
    (is (codec/same-bytes? (codec/->bytes "abcdef1234")
                           (codec/->bytes "abcdef1234")))))

(deftest decoding-bytes-test
  (let [bs (codec/->bytes "foobar")]
    (is (= "foobar" (codec/bytes->str bs)))

    (is (= "666f6f626172" (codec/bytes->hex-str bs)))

    (is (= "0cc175b9c0f1b6a831c399e269772661"
           (codec/bytes->hex-str (hashing/md5 "a"))))
    (is (= "ca978112ca1bbdcafac231b39a23dc4da786eff8147c4e72b9807785afee48bb"
           (codec/bytes->hex-str (hashing/sha256 "a"))))))
