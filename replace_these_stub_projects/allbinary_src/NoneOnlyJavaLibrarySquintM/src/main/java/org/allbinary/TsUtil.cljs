;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary

;;None - Do not use
(ns TsUtil (:require-macros [JR]))

(JR/register 'TsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TsUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TsUtil/jstatic_instance)))

    
(defn jm_hashCode_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke @l_anyType :jm_hashCode_0)))
(JR/signature 'TsUtil :jm_hashCode_1 "Ljava/lang/Object;" 'jm_hashCode_1)

    
(defn jm_waitFor_2 [this p_any p_timeoutMillis]
  (let [ l_any (volatile! p_any) l_timeoutMillis (volatile! p_timeoutMillis) l_anyType (volatile! nil)]
        (vreset! l_anyType @l_any)
        (JR/invoke @l_anyType :jm_wait_1 @l_timeoutMillis)))
(JR/signature 'TsUtil :jm_waitFor_2 "Ljava/lang/Object;J" 'jm_waitFor_2)

    
(defn jm_getRecord_2 [this p_anyType p_recordId]
  (let [ l_anyType (volatile! p_anyType) l_recordId (volatile! p_recordId)]
        (JR/anew "BYTE" 1 0)))
(JR/signature 'TsUtil :jm_getRecord_2 "Ljava/lang/Object;I" 'jm_getRecord_2)

    
(defn jm_compareTo_2 [this p_a p_b]
  (let [ l_a (volatile! p_a) l_b (volatile! p_b)]
        (JR/invoke @l_a :jm_compareTo_1 @l_b)))
(JR/signature 'TsUtil :jm_compareTo_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_compareTo_2)

    
(defn jm_equalIgnoreCase_2 [this p_a p_b]
  (let [ l_a (volatile! p_a) l_b (volatile! p_b)]
        (JR/invoke @l_a :jm_equalsIgnoreCase_1 @l_b)))
(JR/signature 'TsUtil :jm_equalIgnoreCase_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_equalIgnoreCase_2)

    
(defn jm_equalsNotstring_2 [this p_anyType p_object2]
  (let [ l_anyType (volatile! p_anyType) l_object2 (volatile! p_object2)]
        (JR/invoke @l_anyType :jm_equals_1 @l_object2)))
(JR/signature 'TsUtil :jm_equalsNotstring_2 "Ljava/lang/Object;Ljava/lang/Object;" 'jm_equalsNotstring_2)

    
(defn jm_toNumberFromChar_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/c2i @l_value)))
(JR/signature 'TsUtil :jm_toNumberFromChar_1 "C" 'jm_toNumberFromChar_1)

    
(defn jm_toNumber_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        @l_value))
(JR/signature 'TsUtil :jm_toNumber_1 "I" 'jm_toNumber_1)

    
(defn jm_getByteArray_1 [this p_string]
  (let [ l_string (volatile! p_string)]
        (JR/invoke @l_string :jm_getBytes_0)))
(JR/signature 'TsUtil :jm_getByteArray_1 "Ljava/lang/String;" 'jm_getByteArray_1)

    
(defn jm_isItemListener_1 [this p_owner]
  (let [ l_owner (volatile! p_owner)]
        false))
(JR/signature 'TsUtil :jm_isItemListener_1 "Ljava/lang/Object;" 'jm_isItemListener_1)

    
(defn jm_printAvailableMethods_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        nil))
(JR/signature 'TsUtil :jm_printAvailableMethods_1 "Ljava/lang/Object;" 'jm_printAvailableMethods_1)

    
(defn jm_gc_0 [this]
  (let []
        (java.lang.System/gc)))



