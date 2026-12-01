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

(ns TransformInfoHttpComposite (:require-macros [JR]))

(JR/register 'TransformInfoHttpComposite nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :transformInfoInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/fset this :transformInfoInterface @l_transformInfoInterface))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'TransformInfoHttpComposite)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/fget this :transformInfoInterface)))

    
(defn jm_getWeblisketSession_0 [this]
  (let []
        (WeblisketSession/jnew_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/invoke this :jm_getPageContext_0))))

    
(defn jm_getPageContext_0 [this]
  (let []
        (JR/invoke (JR/fget this :transformInfoInterface) :jm_getPageContext_0)))

    
(defn jm_getPropertiesHashMap_0 [this]
  (let []
        (JR/invoke (JR/fget this :transformInfoInterface) :jm_getPropertiesHashMap_0)))



