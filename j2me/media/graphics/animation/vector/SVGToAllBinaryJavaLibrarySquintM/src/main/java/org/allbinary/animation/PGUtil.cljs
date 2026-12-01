;; Generated Code Do Not Modify
;; package org.allbinary.animation

(ns PGUtil (:require-macros [JR]))

(JR/register 'PGUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PGUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PGUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PGUtil/jstatic_instance)))

    
(defn jm_flattenCubicBezier_12 [this p_x0 p_y0 p_x1 p_y1 p_x2 p_y2 p_x3 p_y3 p_outX p_outY p_count p_maxPoints]
  (let [ l_x0 (volatile! p_x0) l_y0 (volatile! p_y0) l_x1 (volatile! p_x1) l_y1 (volatile! p_y1) l_x2 (volatile! p_x2) l_y2 (volatile! p_y2) l_x3 (volatile! p_x3) l_y3 (volatile! p_y3) l_outX (volatile! p_outX) l_outY (volatile! p_outY) l_count (volatile! p_count) l_maxPoints (volatile! p_maxPoints) l_fixedPoint (volatile! nil) l_steps (volatile! nil) l_t (volatile! nil) l_mt (volatile! nil) l_mt3 (volatile! nil) l_mt2t3 (volatile! nil) l_mtt23 (volatile! nil) l_t3 (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_i (volatile! nil)]
        (vreset! l_fixedPoint (JR/scall 'FixedPoint :jm_getInstance_0))
        (vreset! l_steps 10)
        (do (vreset! l_i 1)
            (JR/jfor false false (<= @l_i @l_steps) (do (JR/vinc l_i 1 :int false))
            (vreset! l_t (JR/invoke @l_fixedPoint :jm_div_2 (JR/invoke @l_fixedPoint :jm_toFixed_1 (double (JR/c2i @l_i))) (JR/invoke @l_fixedPoint :jm_toFixed_1 @l_steps)))
            (vreset! l_mt (int (JR/unchecked-subtract (JR/fget @l_fixedPoint :ONE) @l_t)))
            (vreset! l_mt3 (JR/invoke @l_fixedPoint :jm_mul_2 (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt @l_mt) @l_mt))
            (vreset! l_mt2t3 (JR/imul 3 (JR/invoke @l_fixedPoint :jm_mul_2 (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt @l_mt) @l_t)))
            (vreset! l_mtt23 (JR/imul 3 (JR/invoke @l_fixedPoint :jm_mul_2 (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt @l_t) @l_t)))
            (vreset! l_t3 (JR/invoke @l_fixedPoint :jm_mul_2 (JR/invoke @l_fixedPoint :jm_mul_2 @l_t @l_t) @l_t))
            (vreset! l_x (int (JR/unchecked-add (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt3 @l_x0) (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt2t3 @l_x1))) (JR/invoke @l_fixedPoint :jm_mul_2 @l_mtt23 @l_x2))) (JR/invoke @l_fixedPoint :jm_mul_2 @l_t3 @l_x3))))
            (vreset! l_y (int (JR/unchecked-add (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt3 @l_y0) (JR/invoke @l_fixedPoint :jm_mul_2 @l_mt2t3 @l_y1))) (JR/invoke @l_fixedPoint :jm_mul_2 @l_mtt23 @l_y2))) (JR/invoke @l_fixedPoint :jm_mul_2 @l_t3 @l_y3))))
            (if (< (JR/aget* @l_count 0) @l_maxPoints)
                (do
                (JR/aset* @l_outX (JR/aget* @l_count 0) @l_x)
                (JR/aset* @l_outY (JR/aget* @l_count 0) @l_y)
                (JR/ainc @l_count 0 1 :int false)))))))
(JR/signature 'PGUtil :jm_flattenCubicBezier_12 "IIIIIIII[I[I[II" 'jm_flattenCubicBezier_12)



