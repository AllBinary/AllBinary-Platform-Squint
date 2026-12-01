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
;; package org.allbinary.logic.string

(ns SpecialCharacterUtil (:require-macros [JR]))

(JR/register 'SpecialCharacterUtil nil '[])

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
  (let [o (JR/alloc 'SpecialCharacterUtil)] (jinit_0 o) o))

    
(defn jm_getHashMap_0 []
  (let [this nil l_commonSeps (volatile! nil) l_commonPhoneStrings (volatile! nil) l_stringUtil (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 "!" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "@" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonPhoneStrings :POUND) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "$" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "%" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "^" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonSeps :AMPERSAND) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonPhoneStrings :STAR) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonSeps :PARENTHESIS_OPEN) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonSeps :PARENTHESIS_CLOSE) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonSeps :DASH) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonSeps :UNDERSCORE) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'MathData :jm_getInstance_0) :PLUS) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget @l_commonSeps :EQUALS) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "\\" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "|" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "," (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "<" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 ">" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "?" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR) (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "~" (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 "`" (JR/fget @l_stringUtil :EMPTY_STRING))
        @l_hashMap))



