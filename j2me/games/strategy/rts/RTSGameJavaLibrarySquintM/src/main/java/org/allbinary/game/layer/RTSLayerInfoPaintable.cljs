;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.layer

(ns RTSLayerInfoPaintable (:require-macros [JR]))

(JR/register 'RTSLayerInfoPaintable 'InitUpdatePaintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :initUpdatePaintable nil)
    (JR/fset this :initUpdatePaintable (JR/scall 'NullInitUpdatePaintable :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (InitUpdatePaintable/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayerInfoPaintable)] (jinit_0 o) o))

    
(defn jm_update_0 [this]
  (let []
        (JR/invoke (JR/fget this :initUpdatePaintable) :jm_update_0)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke (JR/fget this :initUpdatePaintable) :jm_paint_1 @l_graphics)))
(JR/signature 'RTSLayerInfoPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_updateRTSLayerInfoInit_1 [this p_hudPaintable]
  (let [ l_hudPaintable (volatile! p_hudPaintable)]
        (JR/fset this :initUpdatePaintable @l_hudPaintable)))
(JR/signature 'RTSLayerInfoPaintable :jm_updateRTSLayerInfoInit_1 "Lorg/allbinary/graphics/paint/InitUpdatePaintable;" 'jm_updateRTSLayerInfoInit_1)

    
(defn jm_updateRTSLayerInfoSelection_1 [this p_hudPaintable]
  (let [ l_hudPaintable (volatile! p_hudPaintable)]
        (JR/invoke @l_hudPaintable :jm_updateSelectionInfo_0)
        (JR/fset this :initUpdatePaintable @l_hudPaintable)))
(JR/signature 'RTSLayerInfoPaintable :jm_updateRTSLayerInfoSelection_1 "Lorg/allbinary/game/layer/SelectionHudPaintable;" 'jm_updateRTSLayerInfoSelection_1)



