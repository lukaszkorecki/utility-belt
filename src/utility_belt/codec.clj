(ns utility-belt.codec
  (:import
   [java.nio.charset Charset StandardCharsets]
   [java.util HexFormat]))

(set! *warn-on-reflection* true)
(def default-charset (.toString StandardCharsets/UTF_8))

(defn ->bytes
  "Ensure data is bytes"
  ^bytes
  ([data]
   (->bytes data default-charset))
  ([data ^String encoding]
   {:pre [(or (bytes? data) (string? data))
          (Charset/isSupported encoding)]}
   (cond
     (bytes? data) data
     (string? data) (.getBytes ^String data encoding))))

(defn bytes->str
  ^String
  ([^bytes d]
   (bytes->str d default-charset))
  ([^bytes d ^String charset]
   (String. d charset)))

(defn same-bytes?
  "= doesn't work with bytes but (= seq seq) compares 1-1"
  [^bytes a ^bytes b]
  (= (seq a) (seq b)))

(def hex-formatter ^HexFormat (HexFormat/of))

(defn bytes->hex-str [^bytes bs]
  (HexFormat/.formatHex hex-formatter bs))
