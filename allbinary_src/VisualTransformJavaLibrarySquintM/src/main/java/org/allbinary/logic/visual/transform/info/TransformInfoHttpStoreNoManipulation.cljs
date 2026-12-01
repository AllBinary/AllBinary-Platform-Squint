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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoHttpStoreNoManipulation (:require-macros [JR]))

(JR/register 'TransformInfoHttpStoreNoManipulation 'TransformInfoHttpStore '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfoHttpStore/jinit_2 this @l_propertiesHashMap @l_pageContext) (jinitfields this))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'TransformInfoHttpStoreNoManipulation)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_setObjectConfigFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke this :jm_setObjectConfigFileName_1 @l_value)
        (JR/invoke this :jm_setObjectConfigInterface_1 (JR/invoke (JR/scall 'TransformInfoObjectConfigNoManipulationFactory :jm_getInstance_0) :jm_getInstance_2 this (JR/invoke this :jm_getObjectConfigFilePath_0)))))
(JR/signature 'TransformInfoHttpStoreNoManipulation :jm_setObjectConfigFile_1 "Ljava/lang/String;" 'jm_setObjectConfigFile_1)

    
(defn jm_setObjectConfig_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "Should not set from config"))))
(JR/signature 'TransformInfoHttpStoreNoManipulation :jm_setObjectConfig_1 "Ljava/lang/String;" 'jm_setObjectConfig_1)



