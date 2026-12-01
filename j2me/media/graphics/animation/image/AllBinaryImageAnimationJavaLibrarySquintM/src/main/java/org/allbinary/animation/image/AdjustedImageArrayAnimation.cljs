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
;; package org.allbinary.animation.image

(ns AdjustedImageArrayAnimation (:require-macros [JR]))

(JR/register 'AdjustedImageArrayAnimation 'ImageArrayAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :dx 0)
  (JR/fdefault this :dy 0)
  this)

    
(defn jinit_4 [this p_imageArray p_dx p_dy p_animationBehavior]
  (let [ l_imageArray (volatile! p_imageArray) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_animationBehavior (volatile! p_animationBehavior)]
        (ImageArrayAnimation/jinit_2 this @l_imageArray @l_animationBehavior) (jinitfields this)
        (JR/invoke this :jm_init_2 @l_dx @l_dy))
  this)

(defn jnew_4 [p_imageArray p_dx p_dy p_animationBehavior ]
  (let [o (JR/alloc 'AdjustedImageArrayAnimation)] (jinit_4 o p_imageArray p_dx p_dy p_animationBehavior) o))

    
(defn jm_init_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/invoke this :jm_setDx_1 @l_dx)
        (JR/invoke this :jm_setDy_1 @l_dy)))
(JR/signature 'AdjustedImageArrayAnimation :jm_init_2 "II" 'jm_init_2)

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke-super 'ImageArrayAnimation this :jm_paintXY_3 @l_graphics (int (JR/unchecked-add @l_x (JR/fget this :dx))) (int (JR/unchecked-add @l_y (JR/fget this :dy))))))
(JR/signature 'AdjustedImageArrayAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

    
(defn jm_setDx_1 [this p_dx]
  (let [ l_dx (volatile! p_dx)]
        (JR/fset this :dx @l_dx)))
(JR/signature 'AdjustedImageArrayAnimation :jm_setDx_1 "I" 'jm_setDx_1)

    
(defn jm_getDx_0 [this]
  (let []
        (JR/fget this :dx)))

    
(defn jm_setDy_1 [this p_dy]
  (let [ l_dy (volatile! p_dy)]
        (JR/fset this :dy @l_dy)))
(JR/signature 'AdjustedImageArrayAnimation :jm_setDy_1 "I" 'jm_setDy_1)

    
(defn jm_getDy_0 [this]
  (let []
        (JR/fget this :dy)))



