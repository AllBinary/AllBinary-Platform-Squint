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

(ns AllBinaryAdjustedAndroidImageRotationAnimation (:require-macros [JR]))

(JR/register 'AllBinaryAdjustedAndroidImageRotationAnimation 'AllBinaryFlickerAndroidImageRotationAnimation '[])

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

    
(defn jinit_7 [this p_originalImage p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior]
  (let [ l_originalImage (volatile! p_originalImage) l_image (volatile! p_image) l_angleInfo (volatile! p_angleInfo) l_totalAngle (volatile! p_totalAngle) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_animationBehavior (volatile! p_animationBehavior)]
        (AllBinaryFlickerAndroidImageRotationAnimation/jinit_5 this @l_originalImage @l_image @l_angleInfo @l_totalAngle @l_animationBehavior) (jinitfields this)
        (JR/invoke this :jm_init_2 @l_dx @l_dy))
  this)

(defn jnew_7 [p_originalImage p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior ]
  (let [o (JR/alloc 'AllBinaryAdjustedAndroidImageRotationAnimation)] (jinit_7 o p_originalImage p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior) o))

    
(defn jm_init_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/fset this :dx @l_dx)
        (JR/fset this :dy @l_dy)))
(JR/signature 'AllBinaryAdjustedAndroidImageRotationAnimation :jm_init_2 "II" 'jm_init_2)

    
(defn jm_setDx_1 [this p_dx]
  (let [ l_dx (volatile! p_dx)]
        (JR/fset this :dx @l_dx)))
(JR/signature 'AllBinaryAdjustedAndroidImageRotationAnimation :jm_setDx_1 "I" 'jm_setDx_1)

    
(defn jm_getDx_0 [this]
  (let []
        (JR/fget this :dx)))

    
(defn jm_setDy_1 [this p_dy]
  (let [ l_dy (volatile! p_dy)]
        (JR/fset this :dy @l_dy)))
(JR/signature 'AllBinaryAdjustedAndroidImageRotationAnimation :jm_setDy_1 "I" 'jm_setDy_1)

    
(defn jm_getDy_0 [this]
  (let []
        (JR/fget this :dy)))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke-super 'AllBinaryFlickerAndroidImageRotationAnimation this :jm_paintXY_3 @l_graphics (int (JR/unchecked-add @l_x (JR/fget this :dx))) (int (JR/unchecked-add @l_y (JR/fget this :dy))))))
(JR/signature 'AllBinaryAdjustedAndroidImageRotationAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



