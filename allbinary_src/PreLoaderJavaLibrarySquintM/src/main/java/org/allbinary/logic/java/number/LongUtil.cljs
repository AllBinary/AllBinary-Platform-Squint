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
;; package org.allbinary.logic.java.number

(ns LongUtil (:require-macros [JR]))

(JR/register 'LongUtil nil '[])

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
  (let [o (JR/alloc 'LongUtil)] (jinit_0 o) o))

    
(defn jm_fillIn_1 [p_end]
  (let [this nil l_end (volatile! p_end) l_frameStringBuffer (volatile! nil) l_commonPhoneStrings (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_frameStringBuffer (StringMaker/jnew_0))
        (if (< (JR/invoke @l_frameStringBuffer :jm_length_0) (JR/sget 'LongData "MAX_LONG_LENGTH"))
            (do
            (vreset! l_commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
            (vreset! l_size (int (JR/unchecked-subtract (JR/sget 'LongData "MAX_LONG_LENGTH") (JR/invoke @l_frameStringBuffer :jm_length_0))))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_frameStringBuffer :jm_append_1 (JR/fget @l_commonPhoneStrings :ZERO))))))
        (JR/invoke @l_frameStringBuffer :jm_append_1 @l_end)
        (JR/to-string-of @l_frameStringBuffer)))



