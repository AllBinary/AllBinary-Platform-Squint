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
;; package org.allbinary.business.installer

(ns Portion (:require-macros [JR]))

(JR/register 'Portion nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :current nil)
  (JR/fdefault this :total nil)
  this)

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :current (JR/invoke @l_hashMap :jm_get_1 "current"))
        (JR/fset this :total (JR/invoke @l_hashMap :jm_get_1 "total")))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'Portion)] (jinit_1 o p_hashMap) o))

    
(defn jm_getCurrent_0 [this]
  (let []
        (JR/fget this :current)))

    
(defn jm_getTotal_0 [this]
  (let []
        (JR/fget this :total)))



