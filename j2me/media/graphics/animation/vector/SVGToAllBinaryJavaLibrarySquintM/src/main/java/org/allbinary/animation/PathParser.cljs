;; Generated Code Do Not Modify
;; package org.allbinary.animation

(ns PathParser (:require-macros [JR]))

(JR/register 'PathParser nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PathParser)] (jinit_0 o) o))

    
(defn jm_tokenize_1 [p_d]
  (let [this nil l_d (volatile! p_d) l_tokens (volatile! nil) l_sb (volatile! nil) l_c (volatile! nil) l_i (volatile! nil) l_res (volatile! nil)]
        (vreset! l_tokens (BasicArrayListD/jnew_0))
        (vreset! l_sb (JR/jvm-new java.lang.StringBuffer))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i (JR/slength @l_d)) (do (JR/vinc l_i 1 :int false))
            (vreset! l_c (JR/char-at @l_d @l_i))
            (if (or (or (or (or (== (JR/c2i @l_c) (JR/c2i \space)) (== (JR/c2i @l_c) (JR/c2i \,))) (== (JR/c2i @l_c) (JR/c2i \tab))) (== (JR/c2i @l_c) (JR/c2i \newline))) (== (JR/c2i @l_c) (JR/c2i \return)))
                (do
                (if (> (JR/invoke @l_sb :jm_length_0) 0)
                    (do
                    (JR/invoke @l_tokens :jm_add_1 (JR/to-string-of @l_sb))
                    (JR/invoke @l_sb :jm_setLength_1 0))))
                (if (or (or (or (or (or (or (or (or (or (== (JR/c2i @l_c) (JR/c2i \M)) (== (JR/c2i @l_c) (JR/c2i \m))) (== (JR/c2i @l_c) (JR/c2i \L))) (== (JR/c2i @l_c) (JR/c2i \l))) (== (JR/c2i @l_c) (JR/c2i \V))) (== (JR/c2i @l_c) (JR/c2i \v))) (== (JR/c2i @l_c) (JR/c2i \C))) (== (JR/c2i @l_c) (JR/c2i \c))) (== (JR/c2i @l_c) (JR/c2i \Z))) (== (JR/c2i @l_c) (JR/c2i \z)))
                (do
                (if (> (JR/invoke @l_sb :jm_length_0) 0)
                    (do
                    (JR/invoke @l_tokens :jm_add_1 (JR/to-string-of @l_sb))
                    (JR/invoke @l_sb :jm_setLength_1 0)))
                (JR/invoke @l_tokens :jm_add_1 (JR/cs @l_c)))
                (do
                (JR/invoke @l_sb :jm_append_1 @l_c))))))
        (if (> (JR/invoke @l_sb :jm_length_0) 0)
            (do
            (JR/invoke @l_tokens :jm_add_1 (JR/to-string-of @l_sb))))
        (vreset! l_res (JR/anew "String" 1 (JR/invoke @l_tokens :jm_size_0)))
        (JR/invoke @l_tokens :jm_toArrayType_1 @l_res)
        @l_res))

    
(defn jm_parsePath_4 [p_d p_outX p_outY p_maxPoints]
  (let [this nil l_d (volatile! p_d) l_outX (volatile! p_outX) l_outY (volatile! p_outY) l_maxPoints (volatile! p_maxPoints) l_tokens (volatile! nil) l_count (volatile! nil) l_fixedPoint (volatile! nil) l_curX (volatile! nil) l_curY (volatile! nil) l_startX (volatile! nil) l_startY (volatile! nil) l_idx (volatile! nil) l_tok (volatile! nil) l_cmd (volatile! nil) l_x1 (volatile! nil) l_y1 (volatile! nil) l_x2 (volatile! nil) l_y2 (volatile! nil) l_x3 (volatile! nil) l_y3 (volatile! nil) l_y (volatile! nil) l_x (volatile! nil)]
        (vreset! l_tokens (PathParser/jm_tokenize_1 @l_d))
        (vreset! l_count (JR/afrom "INT" 1 [0]))
        (vreset! l_fixedPoint (JR/scall 'FixedPoint :jm_getInstance_0))
        (vreset! l_curX 0)
        (vreset! l_curY 0)
        (vreset! l_startX 0)
        (vreset! l_startY 0)
        (vreset! l_idx 0)
        (JR/jwhile false false (< @l_idx (JR/alen @l_tokens))
            (vreset! l_tok (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))
            (vreset! l_cmd (JR/char-at @l_tok 0))
            (if (or (== (JR/c2i @l_cmd) (JR/c2i \M)) (== (JR/c2i @l_cmd) (JR/c2i \m)))
                (do
                (vreset! l_x (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_y (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (if (== (JR/c2i @l_cmd) (JR/c2i \m))
                    (do
                    (vreset! l_x (int (JR/unchecked-add @l_x @l_curX)))
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_curY)))))
                (vreset! l_curX @l_x)
                (vreset! l_curY @l_y)
                (vreset! l_startX @l_x)
                (vreset! l_startY @l_y)
                (JR/aset* @l_outX (JR/aget* @l_count 0) @l_curX)
                (JR/aset* @l_outY (JR/aget* @l_count 0) @l_curY)
                (JR/ainc @l_count 0 1 :int false))
                (if (or (== (JR/c2i @l_cmd) (JR/c2i \L)) (== (JR/c2i @l_cmd) (JR/c2i \l)))
                (do
                (vreset! l_x (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_y (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (if (== (JR/c2i @l_cmd) (JR/c2i \l))
                    (do
                    (vreset! l_x (int (JR/unchecked-add @l_x @l_curX)))
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_curY)))))
                (vreset! l_curX @l_x)
                (vreset! l_curY @l_y)
                (JR/aset* @l_outX (JR/aget* @l_count 0) @l_curX)
                (JR/aset* @l_outY (JR/aget* @l_count 0) @l_curY)
                (JR/ainc @l_count 0 1 :int false))
                (if (or (== (JR/c2i @l_cmd) (JR/c2i \V)) (== (JR/c2i @l_cmd) (JR/c2i \v)))
                (do
                (vreset! l_y (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (if (== (JR/c2i @l_cmd) (JR/c2i \v))
                    (do
                    (vreset! l_y (int (JR/unchecked-add @l_y @l_curY)))))
                (vreset! l_curY @l_y)
                (JR/aset* @l_outX (JR/aget* @l_count 0) @l_curX)
                (JR/aset* @l_outY (JR/aget* @l_count 0) @l_curY)
                (JR/ainc @l_count 0 1 :int false))
                (if (or (== (JR/c2i @l_cmd) (JR/c2i \C)) (== (JR/c2i @l_cmd) (JR/c2i \c)))
                (do
                (vreset! l_x1 (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_y1 (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_x2 (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_y2 (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_x3 (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (vreset! l_y3 (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                (if (== (JR/c2i @l_cmd) (JR/c2i \c))
                    (do
                    (vreset! l_x1 (int (JR/unchecked-add @l_x1 @l_curX)))
                    (vreset! l_y1 (int (JR/unchecked-add @l_y1 @l_curY)))
                    (vreset! l_x2 (int (JR/unchecked-add @l_x2 @l_curX)))
                    (vreset! l_y2 (int (JR/unchecked-add @l_y2 @l_curY)))
                    (vreset! l_x3 (int (JR/unchecked-add @l_x3 @l_curX)))
                    (vreset! l_y3 (int (JR/unchecked-add @l_y3 @l_curY)))))
                (JR/invoke (JR/scall 'PGUtil :jm_getInstance_0) :jm_flattenCubicBezier_12 @l_curX @l_curY @l_x1 @l_y1 @l_x2 @l_y2 @l_x3 @l_y3 @l_outX @l_outY @l_count @l_maxPoints)
                (vreset! l_curX @l_x3)
                (vreset! l_curY @l_y3))
                (if (or (== (JR/c2i @l_cmd) (JR/c2i \Z)) (== (JR/c2i @l_cmd) (JR/c2i \z)))
                (do
                (vreset! l_curX @l_startX)
                (vreset! l_curY @l_startY)
                (JR/aset* @l_outX (JR/aget* @l_count 0) @l_curX)
                (JR/aset* @l_outY (JR/aget* @l_count 0) @l_curY)
                (JR/ainc @l_count 0 1 :int false)))))))
            (JR/jwhile false false (and (< @l_idx (JR/alen @l_tokens)) (not (PathParser/jm_isCommand_1 (JR/aget* @l_tokens @l_idx))))
                (if (or (or (or (== (JR/c2i @l_cmd) (JR/c2i \M)) (== (JR/c2i @l_cmd) (JR/c2i \m))) (== (JR/c2i @l_cmd) (JR/c2i \L))) (== (JR/c2i @l_cmd) (JR/c2i \l)))
                    (do
                    (vreset! l_x (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                    (vreset! l_y (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                    (if (or (== (JR/c2i @l_cmd) (JR/c2i \m)) (== (JR/c2i @l_cmd) (JR/c2i \l)))
                        (do
                        (vreset! l_x (int (JR/unchecked-add @l_x @l_curX)))
                        (vreset! l_y (int (JR/unchecked-add @l_y @l_curY)))))
                    (vreset! l_curX @l_x)
                    (vreset! l_curY @l_y)
                    (JR/aset* @l_outX (JR/aget* @l_count 0) @l_curX)
                    (JR/aset* @l_outY (JR/aget* @l_count 0) @l_curY)
                    (JR/ainc @l_count 0 1 :int false))
                    (if (or (== (JR/c2i @l_cmd) (JR/c2i \V)) (== (JR/c2i @l_cmd) (JR/c2i \v)))
                    (do
                    (vreset! l_y (JR/invoke @l_fixedPoint :jm_toFixed_1 (java.lang.Double/parseDouble (JR/aget* @l_tokens (JR/vinc l_idx 1 :int true)))))
                    (if (== (JR/c2i @l_cmd) (JR/c2i \v))
                        (do
                        (vreset! l_y (int (JR/unchecked-add @l_y @l_curY)))))
                    (vreset! l_curY @l_y)
                    (JR/aset* @l_outX (JR/aget* @l_count 0) @l_curX)
                    (JR/aset* @l_outY (JR/aget* @l_count 0) @l_curY)
                    (JR/ainc @l_count 0 1 :int false))))))
        (JR/i32 (JR/aget* @l_count 0))))

    
(defn jm_isCommand_1 [p_tok]
  (let [this nil l_tok (volatile! p_tok) l_c (volatile! nil)]
        (vreset! l_c (JR/char-at @l_tok 0))
        (>= (JR/invoke "MmLlVvCcZz" :jm_indexOf_1 @l_c) 0)))



