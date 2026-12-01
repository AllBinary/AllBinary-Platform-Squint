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
;; package org.platform

(ns ThreedObjResources (:require-macros [JR]))

(JR/register 'ThreedObjResources nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ThreedObjResources/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :hashtable nil)
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ThreedObjResources)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ThreedObjResources/jstatic_instance)))

    
(defn jm_get_1 [this p_resourceName]
  (let [ l_resourceName (volatile! p_resourceName) l_resourceName2 (volatile! nil)](JR/method
        (vreset! l_resourceName2 (JR/invoke (JR/fget this :hashtable) :jm_get_1 @l_resourceName))
        (if (some? @l_resourceName2)
            (do
            (JR/jreturn @l_resourceName2)))
        @l_resourceName)))
(JR/signature 'ThreedObjResources :jm_get_1 "Ljava/lang/String;" 'jm_get_1)



