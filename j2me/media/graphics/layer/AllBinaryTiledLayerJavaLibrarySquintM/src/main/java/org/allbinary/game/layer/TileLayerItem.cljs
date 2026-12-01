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
;; package org.allbinary.game.layer

(ns TileLayerItem (:require-macros [JR]))

(JR/register 'TileLayerItem 'ABCustomItem '[ABCustomItemInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :tiledLayer nil)
  this)

    
(defn jinit_6 [this p_label p_tiledLayer p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_label (volatile! p_label) l_tiledLayer (volatile! p_tiledLayer) l_layout (volatile! p_layout) l_altText (volatile! p_altText) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (ABCustomItem/jinit_3 this @l_label @l_backgroundBasicColor @l_foregroundBasicColor) (jinitfields this)
        (JR/fset this :tiledLayer @l_tiledLayer))
  this)

(defn jnew_6 [p_label p_tiledLayer p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'TileLayerItem)] (jinit_6 o p_label p_tiledLayer p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_setOwner_1 [this p_owner]
  (let [ l_owner (volatile! p_owner)]
        nil))
(JR/signature 'TileLayerItem :jm_setOwner_1 "Ljavax/microedition/lcdui/Screen;" 'jm_setOwner_1)

    
(defn jm_getMinimumWidth_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayer) :jm_getWidth_0)))

    
(defn jm_getMinimumHeight_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayer) :jm_getHeight_0)))

    
(defn jm_getMinContentHeight_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayer) :jm_getHeight_0)))

    
(defn jm_getMinContentWidth_0 [this]
  (let []
        (JR/invoke (JR/fget this :tiledLayer) :jm_getWidth_0)))

    
(defn jm_getPrefContentHeight_1 [this p_width]
  (let [ l_width (volatile! p_width)]
        (JR/invoke (JR/fget this :tiledLayer) :jm_getHeight_0)))
(JR/signature 'TileLayerItem :jm_getPrefContentHeight_1 "I" 'jm_getPrefContentHeight_1)

    
(defn jm_getPrefContentWidth_1 [this p_height]
  (let [ l_height (volatile! p_height)]
        (JR/invoke (JR/fget this :tiledLayer) :jm_getWidth_0)))
(JR/signature 'TileLayerItem :jm_getPrefContentWidth_1 "I" 'jm_getPrefContentWidth_1)

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke (JR/fget this :tiledLayer) :jm_setPosition_3 @l_x @l_y (JR/invoke (JR/fget this :tiledLayer) :jm_getZP_0))
        (JR/invoke (JR/fget this :tiledLayer) :jm_paint_1 @l_graphics)))
(JR/signature 'TileLayerItem :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

    
(defn jm_paintUnselected_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'TileLayerItem :jm_paintUnselected_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintUnselected_3)

    
(defn jm_getLabel_0 [this]
  (let []
        (JR/invoke-super 'ABCustomItem this :jm_getLabel_0)))



