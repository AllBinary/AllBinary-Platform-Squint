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

(ns BasicArrayListCacheableInterfaceFactory (:require-macros [JR]))

(JR/register 'BasicArrayListCacheableInterfaceFactory nil '[CacheableInterfaceFactoryInterface])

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
  (let [o (JR/alloc 'BasicArrayListCacheableInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (BasicArrayListCacheable/jnew_0)))
(JR/signature 'BasicArrayListCacheableInterfaceFactory :jm_getInstance_1 "Ljava/lang/Object;" 'jm_getInstance_1)



