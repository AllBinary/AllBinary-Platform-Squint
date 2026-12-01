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
;; package org.allbinary.logic.visual.transform

(ns TransformInfoCustomUriTransformer (:require-macros [JR]))

(JR/register 'TransformInfoCustomUriTransformer 'BasicTransformer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_transformInfoObjectConfigInterface (volatile! nil)]
        (BasicTransformer/jinit_2 this @l_abeClientInformation @l_transformInfoInterface) (jinitfields this)
        (vreset! l_transformInfoObjectConfigInterface (JR/invoke (JR/scall 'TransformInfoObjectConfigAndManipulatorFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_transformInfoInterface))
        (JR/invoke this :jm_setURIResolver_1 (CustomUriResolver/jnew_2 (JR/invoke @l_transformInfoObjectConfigInterface :jm_getImportUriPath_0) (JR/invoke this :jm_getURIResolver_0))))
  this)

(defn jnew_2 [p_abeClientInformation p_transformInfoInterface ]
  (let [o (JR/alloc 'TransformInfoCustomUriTransformer)] (jinit_2 o p_abeClientInformation p_transformInfoInterface) o))



