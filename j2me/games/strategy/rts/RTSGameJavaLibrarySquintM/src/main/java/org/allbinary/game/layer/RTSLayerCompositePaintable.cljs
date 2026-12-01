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

(ns RTSLayerCompositePaintable (:require-macros [JR]))

(JR/register 'RTSLayerCompositePaintable 'Paintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :upgradeCost nil)
  (JR/fdefault this :downGradeCost nil)
  (JR/fdefault this :UPGRADE nil)
  (JR/fdefault this :DOWNGRADE nil)
  (JR/fdefault this :upgradableRTSLayerHudPaintable nil)
    (JR/fset this :upgradeCost (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :downGradeCost (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :UPGRADE "Up: $")
    (JR/fset this :DOWNGRADE "Down: $-")
  this)

    
(defn jinit_1 [this p_upgradableRTSLayerHudPaintable]
  (let [ l_upgradableRTSLayerHudPaintable (volatile! p_upgradableRTSLayerHudPaintable)]
    (Paintable/jinit_0 this) (jinitfields this)
        (JR/fset this :upgradableRTSLayerHudPaintable @l_upgradableRTSLayerHudPaintable))
  this)

(defn jnew_1 [p_upgradableRTSLayerHudPaintable ]
  (let [o (JR/alloc 'RTSLayerCompositePaintable)] (jinit_1 o p_upgradableRTSLayerHudPaintable) o))

    
(defn jm_update_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (if (JR/invoke @l_rtsLayer :jm_isUpgradeable_0)
            (do
            (JR/invoke this :jm_setUpgradeCost_1 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :UPGRADE)) :jm_appendint_1 (JR/i32 (JR/invoke @l_rtsLayer :jm_getUpgradeCost_0))))))
            (do
            (JR/invoke this :jm_setUpgradeCost_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
        (if (JR/invoke @l_rtsLayer :jm_isDowngradeable_0)
            (do
            (JR/invoke this :jm_setDownGradeCost_1 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :DOWNGRADE)) :jm_appendint_1 (JR/invoke @l_rtsLayer :jm_getDowngradeCost_0)))))
            (do
            (JR/invoke this :jm_setDownGradeCost_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))))
(JR/signature 'RTSLayerCompositePaintable :jm_update_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_update_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_drawString_4 (JR/invoke this :jm_getDownGradeCost_0) (JR/fget (JR/fget this :upgradableRTSLayerHudPaintable) :textX) (JR/fget (JR/fget this :upgradableRTSLayerHudPaintable) :costY1) 0)
        (JR/invoke @l_graphics :jm_drawString_4 (JR/invoke this :jm_getUpgradeCost_0) (JR/fget (JR/fget this :upgradableRTSLayerHudPaintable) :textX) (JR/fget (JR/fget this :upgradableRTSLayerHudPaintable) :costY) 0)))
(JR/signature 'RTSLayerCompositePaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_setUpgradeCost_1 [this p_upgradeCost]
  (let [ l_upgradeCost (volatile! p_upgradeCost)]
        (JR/fset this :upgradeCost @l_upgradeCost)))
(JR/signature 'RTSLayerCompositePaintable :jm_setUpgradeCost_1 "Ljava/lang/String;" 'jm_setUpgradeCost_1)

    
(defn jm_getUpgradeCost_0 [this]
  (let []
        (JR/fget this :upgradeCost)))

    
(defn jm_setDownGradeCost_1 [this p_downGradeCost]
  (let [ l_downGradeCost (volatile! p_downGradeCost)]
        (JR/fset this :downGradeCost @l_downGradeCost)))
(JR/signature 'RTSLayerCompositePaintable :jm_setDownGradeCost_1 "Ljava/lang/String;" 'jm_setDownGradeCost_1)

    
(defn jm_getDownGradeCost_0 [this]
  (let []
        (JR/fget this :downGradeCost)))



