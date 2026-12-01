;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.animation.vector

(ns RectangleFilledAnimation (:require-macros [JR]))

(JR/register 'RectangleFilledAnimation 'Animation '[ColorCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :widthP 0)
  (JR/fdefault this :heightP 0)
  this)

    
(defn jinit_3 [this p_width p_height p_basicColor]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height) l_basicColor (volatile! p_basicColor)]
    (Animation/jinit_0 this) (jinitfields this)
        (JR/fset this :widthP @l_width)
        (JR/fset this :heightP @l_height)
        (JR/invoke this :jm_setBasicColorP_1 @l_basicColor))
  this)

(defn jnew_3 [p_width p_height p_basicColor ]
  (let [o (JR/alloc 'RectangleFilledAnimation)] (jinit_3 o p_width p_height p_basicColor) o))

    
(defn jm_nextFrame_0 [this]
  (let []
        nil))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke (JR/fget this :basicSetColorUtil) :jm_setBasicColorP3_3 @l_graphics (JR/invoke this :jm_getBasicColorP_0) (JR/invoke this :jm_getColor_0))
        (JR/invoke @l_graphics :jm_fillRect_4 @l_x @l_y (JR/fget this :widthP) (JR/fget this :heightP))))
(JR/signature 'RectangleFilledAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

    
(defn jm_setWidth_1 [this p_width]
  (let [ l_width (volatile! p_width)]
        (JR/fset this :widthP @l_width)))
(JR/signature 'RectangleFilledAnimation :jm_setWidth_1 "I" 'jm_setWidth_1)

    
(defn jm_setHeight_1 [this p_height]
  (let [ l_height (volatile! p_height)]
        (JR/fset this :heightP @l_height)))
(JR/signature 'RectangleFilledAnimation :jm_setHeight_1 "I" 'jm_setHeight_1)

    
(defn jm_getBasicColorP_0 [this]
  (let []
        (JR/invoke-super 'Animation this :jm_getBasicColorP_0)))

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor)]
        (JR/invoke-super 'Animation this :jm_setBasicColorP_1 @l_basicColor)))
(JR/signature 'RectangleFilledAnimation :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)



