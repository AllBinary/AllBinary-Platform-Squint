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
;; package org.allbinary.business.category.store.theme

(ns ThemeComparator (:require-macros [JR]))

(JR/register 'ThemeComparator nil '[java.util.Comparator])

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
  (let [o (JR/alloc 'ThemeComparator)] (jinit_0 o) o))

    
(defn jm_compare_2 [this p_anyType p_object2]
  (let [ l_anyType (volatile! p_anyType) l_object2 (volatile! p_object2) l_string (volatile! nil) l_string2 (volatile! nil)]
        (vreset! l_string @l_anyType)
        (vreset! l_string2 @l_object2)
        (JR/invoke @l_string :jm_compareTo_1 @l_string2)))
(JR/signature 'ThemeComparator :jm_compare_2 "Ljava/lang/Object;Ljava/lang/Object;" 'jm_compare_2)



