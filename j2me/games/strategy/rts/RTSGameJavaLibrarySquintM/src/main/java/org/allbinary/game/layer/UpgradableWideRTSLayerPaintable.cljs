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

(ns UpgradableWideRTSLayerPaintable (:require-macros [JR]))

(JR/register 'UpgradableWideRTSLayerPaintable 'RTSLayerCompositePaintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :cost nil)
    (JR/fset this :cost (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
  this)

    
(defn jinit_1 [this p_upgradableRTSLayerHudPaintable]
  (let [ l_upgradableRTSLayerHudPaintable (volatile! p_upgradableRTSLayerHudPaintable)]
        (RTSLayerCompositePaintable/jinit_1 this @l_upgradableRTSLayerHudPaintable) (jinitfields this))
  this)

(defn jnew_1 [p_upgradableRTSLayerHudPaintable ]
  (let [o (JR/alloc 'UpgradableWideRTSLayerPaintable)] (jinit_1 o p_upgradableRTSLayerHudPaintable) o))

    
(defn jm_update_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke-super 'RTSLayerCompositePaintable this :jm_update_1 @l_rtsLayer)
        (JR/invoke this :jm_setCost_1 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke this :jm_getUpgradeCost_0)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/invoke this :jm_getDownGradeCost_0))))))
(JR/signature 'UpgradableWideRTSLayerPaintable :jm_update_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_update_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_drawString_4 (JR/invoke this :jm_getCost_0) (JR/fget (JR/fget this :upgradableRTSLayerHudPaintable) :textX) (JR/fget (JR/fget this :upgradableRTSLayerHudPaintable) :costY) 0)))
(JR/signature 'UpgradableWideRTSLayerPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_setCost_1 [this p_cost]
  (let [ l_cost (volatile! p_cost)]
        (JR/fset this :cost @l_cost)))
(JR/signature 'UpgradableWideRTSLayerPaintable :jm_setCost_1 "Ljava/lang/String;" 'jm_setCost_1)

    
(defn jm_getCost_0 [this]
  (let []
        (JR/fget this :cost)))



