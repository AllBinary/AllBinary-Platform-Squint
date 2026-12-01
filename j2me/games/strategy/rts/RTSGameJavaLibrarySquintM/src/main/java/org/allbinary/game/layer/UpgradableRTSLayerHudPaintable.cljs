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

(ns UpgradableRTSLayerHudPaintable (:require-macros [JR]))

(JR/register 'UpgradableRTSLayerHudPaintable 'SelectionHudPaintable '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (UpgradableRTSLayerHudPaintable/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :PERCENT nil)
  (JR/fdefault this :rtsLayer nil)
  (JR/fdefault this :costY 0)
  (JR/fdefault this :costY1 0)
  (JR/fdefault this :percentCompleteX2 0)
  (JR/fdefault this :rtsLayerCompositePaintableLateInit nil)
  (JR/fdefault this :charHeight 0)
  (JR/fdefault this :charWidth 0)
  (JR/fdefault this :percentComplete 0)
  (JR/fdefault this :percentCompleteX 0)
  (JR/fdefault this :percentCompleteArray nil)
  (JR/fdefault this :currentTotalDigits 0)
    (JR/fset this :PERCENT "%")
    (JR/fset this :rtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
    (JR/fset this :percentCompleteArray (JR/invoke (JR/scall 'CharArrayFactory :jm_getInstance_0) :jm_getZeroCharArray_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UpgradableRTSLayerHudPaintable/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (SelectionHudPaintable/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UpgradableRTSLayerHudPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_updateMeasurement_1 @l_graphics)
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :charHeight (JR/invoke @l_font :jm_getHeight_0))
        (JR/fset this :charWidth (JR/scall 'MyFontProcessor :jm_defaultCharWidth_1 @l_font))))
(JR/signature 'UpgradableRTSLayerHudPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_update_0 [this]
  (let [ l_commonButtons (volatile! nil) l_displayInfoSingleton (volatile! nil)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_update_0)
        (vreset! l_commonButtons (JR/scall 'CommonButtons :jm_getInstance_0))
        (JR/fset this :costY (JR/add (JR/fget this :y) (JR/fget @l_commonButtons :STANDARD_BUTTON_SIZE)))
        (JR/fset this :costY1 (- (JR/add (JR/fget this :y) (JR/fget @l_commonButtons :STANDARD_BUTTON_SIZE)) (JR/fget this :charHeight)))
        (JR/fset this :percentCompleteX2 (- (JR/add (JR/fget this :imageX) (JR/fget @l_commonButtons :STANDARD_BUTTON_SIZE)) (JR/fget this :charWidth)))
        (vreset! l_displayInfoSingleton (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (if (> (JR/invoke @l_displayInfoSingleton :jm_getLastWidth_0) 320)
            (do
            (JR/fset this :rtsLayerCompositePaintableLateInit (UpgradableWideRTSLayerPaintable/jnew_1 this)))
            (do
            (JR/fset this :rtsLayerCompositePaintableLateInit (RTSLayerCompositePaintable/jnew_1 this))))))

    
(defn jm_updateSelectionInfo_0 [this]
  (let [ l_rtsLayer (volatile! nil)]
        (vreset! l_rtsLayer (JR/invoke this :jm_getRtsLayer_0))
        (JR/invoke (JR/fget this :rtsLayerCompositePaintableLateInit) :jm_update_1 @l_rtsLayer)
        (JR/invoke this :jm_setAnimationInterface_1 (JR/invoke @l_rtsLayer :jm_getVerticleBuildAnimationInterface_0))
        (JR/invoke this :jm_setName_1 (JR/invoke @l_rtsLayer :jm_getName_0))))

    
(defn jm_updateInfo_0 [this]
  (let [ l_rtsLayer (volatile! nil)]
        (vreset! l_rtsLayer (JR/invoke this :jm_getRtsLayer_0))
        (JR/fset this :percentComplete (JR/invoke @l_rtsLayer :jm_getPercentComplete_0))
        (if (< (JR/fget this :percentComplete) 10)
            (do
            (JR/fset this :percentCompleteX 32))
            (if (< (JR/fget this :percentComplete) 100)
            (do
            (JR/fset this :percentCompleteX 24))
            (do
            (JR/fset this :percentCompleteX 16))))
        (JR/fset this :percentCompleteArray (JR/invoke (JR/invoke this :jm_getPrimitiveLongUtil_0) :jm_getCharArray_1 (JR/fget this :percentComplete)))
        (JR/fset this :currentTotalDigits (JR/invoke (JR/invoke this :jm_getPrimitiveLongUtil_0) :jm_getCurrentTotalDigits_0))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :rtsLayerCompositePaintableLateInit) :jm_paint_1 @l_graphics)
        (JR/invoke @l_graphics :jm_drawChars_6 (JR/fget this :percentCompleteArray) 0 (JR/fget this :currentTotalDigits) (JR/add (JR/fget this :imageX) (JR/fget this :percentCompleteX)) (JR/fget this :costY) 0)
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :PERCENT) (JR/fget this :percentCompleteX2) (JR/fget this :costY) 0)
        (JR/invoke (JR/invoke this :jm_getAnimationInterface_0) :jm_paintXY_3 @l_graphics (JR/fget this :imageX) (JR/fget this :y))))
(JR/signature 'UpgradableRTSLayerHudPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_setRtsLayer_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/fset this :rtsLayer @l_rtsLayer)))
(JR/signature 'UpgradableRTSLayerHudPaintable :jm_setRtsLayer_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_setRtsLayer_1)

    
(defn jm_getRtsLayer_0 [this]
  (let []
        (JR/fget this :rtsLayer)))



