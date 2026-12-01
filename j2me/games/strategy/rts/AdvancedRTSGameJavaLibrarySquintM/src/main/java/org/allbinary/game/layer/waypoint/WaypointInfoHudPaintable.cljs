;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.waypoint

(ns WaypointInfoHudPaintable (:require-macros [JR]))

(JR/register 'WaypointInfoHudPaintable 'SelectionHudPaintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :keyvalueDrawString nil)
  (JR/fdefault this :rtsLayerP nil)
  (JR/fdefault this :textLine2Y 0)
    (JR/fset this :rtsLayerP (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
  this)

    
(defn jinit_0 [this]
  (let []
    (SelectionHudPaintable/jinit_0 this) (jinitfields this)
        (JR/fset this :keyvalueDrawString (KeyValueDrawString/jnew_2 "Owner: " (JR/fget this :textX))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WaypointInfoHudPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_updateMeasurement_1 @l_graphics)
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :textLine2Y (JR/add (JR/fget this :y) (JR/invoke @l_font :jm_getHeight_0)))))
(JR/signature 'WaypointInfoHudPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_updateSelectionInfo_0 [this]
  (let [ l_rtsLayer (volatile! nil)]
        (vreset! l_rtsLayer (JR/fget this :rtsLayerP))
        (JR/invoke this :jm_setName_1 (JR/invoke @l_rtsLayer :jm_getName_0))
        (JR/invoke this :jm_setAnimationInterface_1 (JR/invoke @l_rtsLayer :jm_getVerticleBuildAnimationInterface_0))
        (JR/invoke (JR/fget this :keyvalueDrawString) :jm_update_1 (JR/invoke (JR/invoke @l_rtsLayer :jm_getParentLayer_0) :jm_getName_0))))

    
(defn jm_setRtsLayer_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/fset this :rtsLayerP @l_rtsLayer)))
(JR/signature 'WaypointInfoHudPaintable :jm_setRtsLayer_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_setRtsLayer_1)

    
(defn jm_getRtsLayer_0 [this]
  (let []
        (JR/fget this :rtsLayerP)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :keyvalueDrawString) :jm_paint_2 @l_graphics (JR/fget this :textLine2Y))
        (JR/invoke (JR/invoke this :jm_getAnimationInterface_0) :jm_paintXY_3 @l_graphics (JR/fget this :imageX) (JR/fget this :y))))
(JR/signature 'WaypointInfoHudPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



