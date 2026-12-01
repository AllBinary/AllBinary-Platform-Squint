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

(ns RTSLayerHudPaintable (:require-macros [JR]))

(JR/register 'RTSLayerHudPaintable 'SelectionHudPaintable '[UpdateMyFontInterface])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RTSLayerHudPaintable/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :weaponProperties nil)
  (JR/fdefault this :rtsLayer nil)
  (JR/fdefault this :costY 0)
  (JR/fdefault this :costY1 0)
  (JR/fdefault this :fontHeight 0)
    (JR/fset this :weaponProperties (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getArrayInstance_0))
    (JR/fset this :rtsLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSLayerHudPaintable/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (SelectionHudPaintable/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayerHudPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_updateMeasurement_1 @l_graphics)
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :fontHeight (JR/invoke @l_font :jm_getHeight_0))
        (JR/fset this :costY1 (JR/add (JR/fget this :y) (JR/imul (int (JR/unchecked-add (JR/alen (JR/fget this :weaponProperties)) 1)) (JR/fget this :fontHeight))))
        (if (not (JR/scall 'AndroidUtil :jm_isAndroid_0))
            (do
            (JR/fset this :costY (JR/fget this :costY1)))
            (do
            (JR/fset this :costY (JR/add (JR/fget this :y) (JR/imul (int (JR/unchecked-add (JR/alen (JR/fget this :weaponProperties)) 2)) (JR/fget this :fontHeight))))))))
(JR/signature 'RTSLayerHudPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_updateSelectionInfo_0 [this]
  (let [ l_partInterface (volatile! nil)]
        (JR/invoke this :jm_setName_1 (JR/invoke (JR/invoke this :jm_getRtsLayer_0) :jm_getName_0))
        (vreset! l_partInterface (JR/aget* (JR/invoke (JR/invoke this :jm_getRtsLayer_0) :jm_getPartInterfaceArray_0) 0))
        (JR/fset this :weaponProperties (JR/invoke (JR/invoke @l_partInterface :jm_getWeaponProperties_0) :jm_toStringArray_0))
        (JR/fset this :myFontProcessor (JR/fget this :updateMyFontProcessor))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_paint_1 @l_graphics)
        (vreset! l_size (JR/alen (JR/fget this :weaponProperties)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_graphics :jm_drawString_4 (JR/aget* (JR/fget this :weaponProperties) @l_index) (JR/fget this :textX) (JR/add (JR/fget this :y) (JR/imul (int (JR/unchecked-add @l_index 1)) (JR/fget this :fontHeight))) 0)))))
(JR/signature 'RTSLayerHudPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_setRtsLayer_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/fset this :rtsLayer @l_rtsLayer)))
(JR/signature 'RTSLayerHudPaintable :jm_setRtsLayer_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_setRtsLayer_1)

    
(defn jm_getRtsLayer_0 [this]
  (let []
        (JR/fget this :rtsLayer)))



