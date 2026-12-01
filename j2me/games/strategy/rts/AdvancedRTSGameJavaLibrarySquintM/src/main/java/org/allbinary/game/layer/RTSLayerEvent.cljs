;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot  
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer

(ns RTSLayerEvent (:require-macros [JR]))

(JR/register 'RTSLayerEvent 'AllBinaryEventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rtsLayer nil)
    (JR/fset this :rtsLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
  this)

    
(defn jinit_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (AllBinaryEventObject/jinit_1 this @l_rtsLayer) (jinitfields this))
  this)

(defn jnew_1 [p_rtsLayer ]
  (let [o (JR/alloc 'RTSLayerEvent)] (jinit_1 o p_rtsLayer) o))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "RTSLayerEvent: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 "RTSLayer: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getRtsLayer_0)))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getRtsLayer_0 [this]
  (let []
        (JR/fget this :rtsLayer)))

    
(defn jm_setRtsLayer_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/fset this :rtsLayer @l_rtsLayer)))
(JR/signature 'RTSLayerEvent :jm_setRtsLayer_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setRtsLayer_1)



