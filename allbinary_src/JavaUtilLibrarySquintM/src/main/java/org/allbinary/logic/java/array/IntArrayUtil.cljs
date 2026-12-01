;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.java.array

(ns IntArrayUtil (:require-macros [JR]))

(JR/register 'IntArrayUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'IntArrayUtil)] (jinit_0 o) o))

    
(defn jm_toString_1_oAI [p_array]
  (let [this nil l_array (volatile! p_array) l_stringBuffer (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_array)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/aget* @l_array @l_index))
            (if (< @l_index (JR/alen @l_array))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 ", ")))))
        (JR/to-string-of @l_stringBuffer)))

(declare jm_toString_1_oAI jm_toString_1_oAAI jm_toString_1_oAAAI)
(defn jm_toString_1 [& jargs]
  (JR/overload "jm_toString_1" [["[I" jm_toString_1_oAI]["[[I" jm_toString_1_oAAI]["[[[I" jm_toString_1_oAAAI]] jargs jargs))

    
(defn jm_toString_1_oAAI [p_array]
  (let [this nil l_array (volatile! p_array) l_stringBuffer (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_array)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 "{")
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 (JR/alen (JR/aget* @l_array @l_index))) (do (JR/vinc l_index2 1 :int false))
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/i32 (JR/aget* (JR/aget* @l_array @l_index) @l_index2)))
                (if (< @l_index2 (int (JR/unchecked-subtract (JR/alen (JR/aget* @l_array @l_index)) 1)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 ", ")))))
            (JR/invoke @l_stringBuffer :jm_append_1 "}")
            (if (< @l_index (int (JR/unchecked-subtract (JR/alen @l_array) 1)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 ", \n")))))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_toString_1_oAAAI [p_array]
  (let [this nil l_array (volatile! p_array) l_stringBuffer (volatile! nil) l_index3 (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_array)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 "{")
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 (JR/alen (JR/aget* @l_array @l_index))) (do (JR/vinc l_index2 1 :int false))
                (JR/invoke @l_stringBuffer :jm_append_1 "{")
                (do (vreset! l_index3 0)
                    (JR/jfor false false (< @l_index3 (JR/alen (JR/aget* (JR/aget* @l_array @l_index) @l_index2))) (do (JR/vinc l_index3 1 :int false))
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/i32 (JR/aget* (JR/aget* (JR/aget* @l_array @l_index) @l_index2) @l_index3)))
                    (if (< @l_index3 (int (JR/unchecked-subtract (JR/alen (JR/aget* (JR/aget* @l_array @l_index) @l_index2)) 1)))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 ", ")))))
                (JR/invoke @l_stringBuffer :jm_append_1 "}")
                (if (< @l_index2 (int (JR/unchecked-subtract (JR/alen (JR/aget* @l_array @l_index)) 1)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 ", ")))))
            (JR/invoke @l_stringBuffer :jm_append_1 "}")
            (if (< @l_index (int (JR/unchecked-subtract (JR/alen @l_array) 1)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 ", \n")))))
        (JR/to-string-of @l_stringBuffer)))



