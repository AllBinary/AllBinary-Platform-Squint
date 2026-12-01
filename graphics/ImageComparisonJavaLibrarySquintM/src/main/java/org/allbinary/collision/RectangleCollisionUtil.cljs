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
;; package org.allbinary.collision

(ns RectangleCollisionUtil (:require-macros [JR]))

(JR/register 'RectangleCollisionUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RectangleCollisionUtil)] (jinit_0 o) o))

    
(defn jm_isCollision_2_oLjava_awt_Rectangle_Lorg_allbinary_graphics_GPoint_ [p_rectangle p_point]
  (let [this nil l_rectangle (volatile! p_rectangle) l_point (volatile! p_point)]
        (if (or (or (or (> (JR/invoke @l_point :jm_getX_0) (int (JR/unchecked-add (JR/fget @l_rectangle :x) (JR/invoke @l_rectangle :jm_getWidth_0)))) (> (JR/invoke @l_point :jm_getY_0) (int (JR/unchecked-add (JR/fget @l_rectangle :y) (JR/invoke @l_rectangle :jm_getHeight_0))))) (< (JR/invoke @l_point :jm_getX_0) (JR/fget @l_rectangle :x))) (< (JR/invoke @l_point :jm_getY_0) (JR/fget @l_rectangle :y)))
            (do
            false)
            (do
            true))))

(declare jm_isCollision_2_oLjava_awt_Rectangle_Lorg_allbinary_graphics_GPoint_ jm_isCollision_2_oLjava_awt_Rectangle_Ljava_awt_Rectangle_)
(defn jm_isCollision_2 [& jargs]
  (JR/overload "jm_isCollision_2" [["Ljava/awt/Rectangle;Lorg/allbinary/graphics/GPoint;" jm_isCollision_2_oLjava_awt_Rectangle_Lorg_allbinary_graphics_GPoint_]["Ljava/awt/Rectangle;Ljava/awt/Rectangle;" jm_isCollision_2_oLjava_awt_Rectangle_Ljava_awt_Rectangle_]] jargs jargs))

    
(defn jm_isCollision_2_oLjava_awt_Rectangle_Ljava_awt_Rectangle_ [p_rectangle1 p_rectangle2]
  (let [this nil l_rectangle1 (volatile! p_rectangle1) l_rectangle2 (volatile! p_rectangle2)]
        (RectangleCollisionUtil/jm_isCollision_8 (JR/fget @l_rectangle1 :x) (JR/fget @l_rectangle1 :y) (int (JR/unchecked-add (JR/fget @l_rectangle1 :x) (JR/fget @l_rectangle1 :width))) (int (JR/unchecked-add (JR/fget @l_rectangle1 :y) (JR/fget @l_rectangle1 :height))) (JR/fget @l_rectangle2 :x) (JR/fget @l_rectangle2 :y) (int (JR/unchecked-add (JR/fget @l_rectangle2 :x) (JR/fget @l_rectangle2 :width))) (int (JR/unchecked-add (JR/fget @l_rectangle2 :y) (JR/fget @l_rectangle2 :height))))))

    
(defn jm_isCollision_8 [p_rectX1 p_rectY1 p_rectX2 p_rectY2 p_rect2X1 p_rect2Y1 p_rect2X2 p_rect2Y2]
  (let [this nil l_rectX1 (volatile! p_rectX1) l_rectY1 (volatile! p_rectY1) l_rectX2 (volatile! p_rectX2) l_rectY2 (volatile! p_rectY2) l_rect2X1 (volatile! p_rect2X1) l_rect2Y1 (volatile! p_rect2Y1) l_rect2X2 (volatile! p_rect2X2) l_rect2Y2 (volatile! p_rect2Y2)]
        (if (or (or (or (>= @l_rect2X1 @l_rectX2) (>= @l_rect2Y1 @l_rectY2)) (<= @l_rect2X2 @l_rectX1)) (<= @l_rect2Y2 @l_rectY1))
            (do
            false)
            (do
            true))))



