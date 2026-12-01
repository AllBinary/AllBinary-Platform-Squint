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
;; package org.allbinary.logic.java.anyType

(ns MethodUtil (:require-macros [JR]))

(JR/register 'MethodUtil nil '[])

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
  (let [o (JR/alloc 'MethodUtil)] (jinit_0 o) o))

    
(defn jm_viewAll_2 [p_myClass p_lineBreak]
  (let [this nil l_myClass (volatile! p_myClass) l_lineBreak (volatile! p_lineBreak) l_stringBuffer (volatile! nil) l_method (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_method (JR/invoke @l_myClass :jm_getMethods_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Methods: ")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_method)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke (JR/aget* @l_method @l_index) :jm_getReturnType_0) :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/aget* @l_method @l_index) :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "(")
            (JR/scall 'ParamsUtil :jm_viewParams_1 (JR/invoke (JR/aget* @l_method @l_index) :jm_getParameterTypes_0))
            (JR/invoke @l_stringBuffer :jm_append_1 ")")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)))
        (JR/to-string-of @l_stringBuffer)))



