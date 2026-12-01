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
;; package org.allbinary.logic.visual.transform.info.objectConfig.generator

(ns TransformInfoObjectConfigGenerator (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfigGenerator nil '[TransformInfoObjectConfigGeneratorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectConfigGenerator)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_input]
  (let [ l_input (volatile! p_input)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'TransformInfoObjectConfigGenerator :jm_process_1 "Ljava/lang/String;" 'jm_process_1)



