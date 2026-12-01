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
;; package org.allbinary.game.layer.item

(ns RTSLayerTextAnimation (:require-macros [JR]))

(JR/register 'RTSLayerTextAnimation 'Animation '[UpdateMyFontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :image nil)
  (JR/fdefault this :text nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :fontHeight 0)
    (JR/fset this :myFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :fontHeight 0)
  this)

    
(defn jinit_2 [this p_text p_image]
  (let [ l_text (volatile! p_text) l_image (volatile! p_image)]
    (Animation/jinit_0 this) (jinitfields this)
        (JR/fset this :text @l_text)
        (JR/fset this :image @l_image))
  this)

(defn jnew_2 [p_text p_image ]
  (let [o (JR/alloc 'RTSLayerTextAnimation)] (jinit_2 o p_text p_image) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :fontHeight (JR/invoke @l_font :jm_getHeight_0))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'RTSLayerTextAnimation :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_adjustedCostY (volatile! nil)]
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
        (JR/invoke-super 'Animation this :jm_paintXY_3 @l_graphics @l_x @l_y)
        (vreset! l_adjustedCostY (int (JR/unchecked-subtract (JR/invoke (JR/fget this :image) :jm_getHeight_0) (JR/fget this :fontHeight))))
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :text) @l_x (int (JR/unchecked-add @l_y @l_adjustedCostY)) 0)))
(JR/signature 'RTSLayerTextAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



