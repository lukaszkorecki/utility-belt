(ns utility-belt.hashing
  (:require [utility-belt.codec :as codec])
 (:import
   [java.security MessageDigest]))


(defn sha256 ^bytes [thing]
  (let [digest (MessageDigest/getInstance "SHA-256")]
    (MessageDigest/.update digest ^bytes (codec/->bytes thing))
    (MessageDigest/.digest digest)))

(defn md5 ^bytes [thing]
  (let [digest (MessageDigest/getInstance "MD5")]
    (MessageDigest/.update digest ^bytes (codec/->bytes thing))
    (MessageDigest/.digest digest)))
