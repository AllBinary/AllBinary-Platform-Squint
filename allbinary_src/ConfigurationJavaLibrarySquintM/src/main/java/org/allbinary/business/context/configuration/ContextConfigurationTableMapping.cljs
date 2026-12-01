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
;; package org.allbinary.business.context.configuration

(ns ContextConfigurationTableMapping (:require-macros [JR]))

(JR/register 'ContextConfigurationTableMapping nil '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :contextConfigurationInterface nil)
  this)

    
(defn jinit_1 [this p_contextConfigurationInterface]
  (let [ l_contextConfigurationInterface (volatile! p_contextConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :contextConfigurationInterface @l_contextConfigurationInterface))
  this)

(defn jnew_1 [p_contextConfigurationInterface ]
  (let [o (JR/alloc 'ContextConfigurationTableMapping)] (jinit_1 o p_contextConfigurationInterface) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        @l_hashMap))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget (JR/scall 'ContextConfigurationData :jm_getInstance_0) :NAME)))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        @l_vector))



