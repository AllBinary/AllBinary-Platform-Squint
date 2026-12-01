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

(ns AdjustedLeftToRightImageAnimation (:require-macros [JR]))

(JR/register 'AdjustedLeftToRightImageAnimation 'LeftToRightImageAnimation '[])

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

    
(defn jinit_5 [this p_image p_sequenceArray p_dx p_dy p_animationBehavior]
  (let [ l_image (volatile! p_image) l_sequenceArray (volatile! p_sequenceArray) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_animationBehavior (volatile! p_animationBehavior)]
        (LeftToRightImageAnimation/jinit_3 this @l_image @l_sequenceArray @l_animationBehavior) (jinitfields this)
        (JR/invoke this :jm_init_2 @l_dx @l_dy))
  this)

(defn jnew_5 [p_image p_sequenceArray p_dx p_dy p_animationBehavior ]
  (let [o (JR/alloc 'AdjustedLeftToRightImageAnimation)] (jinit_5 o p_image p_sequenceArray p_dx p_dy p_animationBehavior) o))

    
(defn jm_init_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/fset this :dx @l_dx)
        (JR/fset this :dy @l_dy)))
(JR/signature 'AdjustedLeftToRightImageAnimation :jm_init_2 "II" 'jm_init_2)

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke-super 'LeftToRightImageAnimation this :jm_paintXY_3 @l_graphics (int (JR/unchecked-add @l_x (JR/fget this :dx))) (int (JR/unchecked-add @l_y (JR/fget this :dy))))))
(JR/signature 'AdjustedLeftToRightImageAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



