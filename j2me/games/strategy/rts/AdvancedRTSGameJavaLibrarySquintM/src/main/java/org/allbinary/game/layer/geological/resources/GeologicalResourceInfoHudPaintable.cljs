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
;; package org.allbinary.game.layer.geological.resources

(ns GeologicalResourceInfoHudPaintable (:require-macros [JR]))

(JR/register 'GeologicalResourceInfoHudPaintable 'WaypointInfoHudPaintable '[])

(def jsv_RESOURCES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_RESOURCES [] (JR/ensure-init jclinit-state jclinit) @jsv_RESOURCES)
(defn jstatic_set_RESOURCES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RESOURCES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_RESOURCES "Resources: ")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :keyvalueDrawString nil)
  (JR/fdefault this :fontHeight 0)
    (JR/fset this :fontHeight 0)
  this)

    
(defn jinit_0 [this]
  (let []
    (WaypointInfoHudPaintable/jinit_0 this) (jinitfields this)
        (JR/fset this :keyvalueDrawString (KeyValueDrawCharArray/jnew_2 (GeologicalResourceInfoHudPaintable/jstatic_RESOURCES) (JR/fget this :textX))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GeologicalResourceInfoHudPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (JR/invoke-super 'WaypointInfoHudPaintable this :jm_updateMeasurement_1 @l_graphics)
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :fontHeight (JR/imul 2 (JR/invoke @l_font :jm_getHeight_0)))))
(JR/signature 'GeologicalResourceInfoHudPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_updateSelectionInfo_0 [this]
  (let [ l_rtsLayer (volatile! nil) l_list (volatile! nil) l_total (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_index (volatile! nil)]
        (JR/invoke-super 'WaypointInfoHudPaintable this :jm_updateSelectionInfo_0)
        (vreset! l_rtsLayer (JR/fget this :rtsLayerP))
        (vreset! l_list (JR/invoke (JR/fget @l_rtsLayer :geographicMapCellPositionAreaBase) :jm_getOccupyingGeographicMapCellPositionList_0))
        (vreset! l_total 0)
        (do (vreset! l_index (JR/invoke @l_list :jm_size_0))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_geographicMapCellPosition (JR/invoke @l_list :jm_get_1 @l_index))
            (vreset! l_total (int (JR/unchecked-add @l_total (JR/invoke (JR/invoke @l_geographicMapCellPosition :jm_getGeologicalResource_0) :jm_getTotal_0))))))
        (JR/invoke (JR/fget this :keyvalueDrawString) :jm_update_2 (JR/invoke (JR/invoke this :jm_getPrimitiveLongUtil_0) :jm_getCharArray_1 @l_total) (JR/invoke (JR/invoke this :jm_getPrimitiveLongUtil_0) :jm_getCurrentTotalDigits_0))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'WaypointInfoHudPaintable this :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :keyvalueDrawString) :jm_paint_2 @l_graphics (JR/add (JR/fget this :y) (JR/fget this :fontHeight)))))
(JR/signature 'GeologicalResourceInfoHudPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



