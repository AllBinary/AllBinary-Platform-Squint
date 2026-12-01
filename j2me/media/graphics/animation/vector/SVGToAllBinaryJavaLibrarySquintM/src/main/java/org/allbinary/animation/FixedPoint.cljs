;; Generated Code Do Not Modify
;; package org.allbinary.animation

(ns FixedPoint (:require-macros [JR]))

(JR/register 'FixedPoint nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FixedPoint/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ONE 0)
    (JR/fset this :ONE (JR/ishl 1 16))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FixedPoint)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FixedPoint/jstatic_instance)))

    
(defn jm_toFixed_1_oD [this p_val]
  (let [ l_val (volatile! p_val)]
        (JR/d2i (* @l_val 65536.0))))
(JR/signature 'FixedPoint :jm_toFixed_1 "D" 'jm_toFixed_1_oD)

(declare jm_toFixed_1_oD jm_toFixed_1_oF)
(defn jm_toFixed_1 [& jargs]
  (JR/overload "jm_toFixed_1" [["D" jm_toFixed_1_oD]["F" jm_toFixed_1_oF]] (rest jargs) jargs))

    
(defn jm_toFixed_1_oF [this p_val]
  (let [ l_val (volatile! p_val)]
        (JR/d2i (* @l_val 65536.0))))
(JR/signature 'FixedPoint :jm_toFixed_1 "F" 'jm_toFixed_1_oF)

    
(defn jm_mul_2 [this p_a p_b]
  (let [ l_a (volatile! p_a) l_b (volatile! p_b)]
        (JR/i32 (JR/lshr (JR/unchecked-multiply @l_a @l_b) 16))))
(JR/signature 'FixedPoint :jm_mul_2 "II" 'jm_mul_2)

    
(defn jm_div_2 [this p_a p_b]
  (let [ l_a (volatile! p_a) l_b (volatile! p_b)]
        (JR/i32 (JR/ldiv (JR/lshl @l_a 16) @l_b))))
(JR/signature 'FixedPoint :jm_div_2 "II" 'jm_div_2)

    
(defn jm_toInt_1 [this p_fixed]
  (let [ l_fixed (volatile! p_fixed)]
        (JR/ishr @l_fixed 16)))
(JR/signature 'FixedPoint :jm_toInt_1 "I" 'jm_toInt_1)



