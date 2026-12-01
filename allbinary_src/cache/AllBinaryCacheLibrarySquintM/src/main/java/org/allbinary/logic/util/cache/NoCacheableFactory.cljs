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
;; package org.allbinary.logic.util.cache

(ns NoCacheableFactory (:require-macros [JR]))

(JR/register 'NoCacheableFactory nil '[CacheableInterfaceFactoryInterface])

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
  (let [o (JR/alloc 'NoCacheableFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "This Factory Does Not"))))
(JR/signature 'NoCacheableFactory :jm_getInstance_1 "Ljava/lang/Object;" 'jm_getInstance_1)



