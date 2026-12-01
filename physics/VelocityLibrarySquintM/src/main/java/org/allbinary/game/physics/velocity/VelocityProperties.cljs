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
;; package org.allbinary.game.physics.velocity

(ns VelocityProperties (:require-macros [JR]))

(JR/register 'VelocityProperties 'BasicVelocityProperties '[VelocityInterface])

(def jsv_NULL_VELOCITY_PROPERTIES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_VELOCITY_PROPERTIES [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_VELOCITY_PROPERTIES)
(defn jstatic_set_NULL_VELOCITY_PROPERTIES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_VELOCITY_PROPERTIES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_VELOCITY_PROPERTIES (VelocityProperties/jnew_2 0 0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :maxForwardVelocity 0)
  (JR/fdefault this :maxReverseVelocity 0)
  this)

    
(defn jinit_2 [this p_maxForwardVelocity p_maxReverseVelocity]
  (let [ l_maxForwardVelocity (volatile! p_maxForwardVelocity) l_maxReverseVelocity (volatile! p_maxReverseVelocity)]
    (BasicVelocityProperties/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setMaxForwardVelocity_1 @l_maxForwardVelocity)
        (JR/invoke this :jm_setMaxReverseVelocity_1 @l_maxReverseVelocity))
  this)

(defn jnew_2 [p_maxForwardVelocity p_maxReverseVelocity ]
  (let [o (JR/alloc 'VelocityProperties)] (jinit_2 o p_maxForwardVelocity p_maxReverseVelocity) o))

    
(defn jm_getMaxForwardVelocity_0 [this]
  (let []
        (JR/fget this :maxForwardVelocity)))

    
(defn jm_setMaxForwardVelocity_1 [this p_maxForwardVelocity]
  (let [ l_maxForwardVelocity (volatile! p_maxForwardVelocity)]
        (JR/fset this :maxForwardVelocity @l_maxForwardVelocity)))
(JR/signature 'VelocityProperties :jm_setMaxForwardVelocity_1 "I" 'jm_setMaxForwardVelocity_1)

    
(defn jm_getMaxReverseVelocity_0 [this]
  (let []
        (JR/fget this :maxReverseVelocity)))

    
(defn jm_setMaxReverseVelocity_1 [this p_maxReverseVelocity]
  (let [ l_maxReverseVelocity (volatile! p_maxReverseVelocity)]
        (JR/fset this :maxReverseVelocity @l_maxReverseVelocity)))
(JR/signature 'VelocityProperties :jm_setMaxReverseVelocity_1 "I" 'jm_setMaxReverseVelocity_1)

    
(defn jm_limitMaxXYForwardVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxXYVelocity_1 (JR/invoke this :jm_getMaxForwardVelocity_0))))

    
(defn jm_limitMaxXYReverseVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxXYVelocity_1 (JR/invoke this :jm_getMaxReverseVelocity_0))))

    
(defn jm_limitMaxYForwardVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxYVelocity_1 (JR/invoke this :jm_getMaxForwardVelocity_0))))

    
(defn jm_limitMaxYReverseVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxYVelocity_1 (JR/invoke this :jm_getMaxReverseVelocity_0))))

    
(defn jm_limitMaxXForwardVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxXVelocity_1 (JR/invoke this :jm_getMaxForwardVelocity_0))))

    
(defn jm_limitMaxXReverseVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxXVelocity_1 (JR/invoke this :jm_getMaxReverseVelocity_0))))

    
(defn jm_isOverXYMaxForwardVelocity_0 [this]
  (let []
        (JR/invoke this :jm_isOverXYMaxVelocity_1 (JR/invoke this :jm_getMaxForwardVelocity_0))))

    
(defn jm_isOverXYMaxReverseVelocity_0 [this]
  (let []
        (JR/invoke this :jm_isOverXYMaxVelocity_1 (JR/invoke this :jm_getMaxReverseVelocity_0))))

    
(defn jm_limitXYToForwardAndReverseMaxVelocity_0 [this]
  (let []
        (JR/invoke this :jm_limitMaxXYForwardVelocity_0)
        (JR/invoke this :jm_limitMaxXYReverseVelocity_0)))

    
(defn jm_limitMaxXYVelocity_1 [this p_maxVelocity]
  (let [ l_maxVelocity (volatile! p_maxVelocity)]
        (JR/invoke this :jm_limitMaxXVelocity_1 @l_maxVelocity)
        (JR/invoke this :jm_limitMaxYVelocity_1 @l_maxVelocity)))
(JR/signature 'VelocityProperties :jm_limitMaxXYVelocity_1 "I" 'jm_limitMaxXYVelocity_1)

    
(defn jm_limitMaxPositiveYVelocity_1 [this p_maxVelocity]
  (let [ l_maxVelocity (volatile! p_maxVelocity)]
        (if (> (JR/invoke (JR/fget this :velocityYBasicDecimal) :jm_getUnscaled_0) @l_maxVelocity)
            (do
            (JR/invoke (JR/fget this :velocityYBasicDecimal) :jm_setint_1 @l_maxVelocity)))))
(JR/signature 'VelocityProperties :jm_limitMaxPositiveYVelocity_1 "I" 'jm_limitMaxPositiveYVelocity_1)

    
(defn jm_limitMaxNegativeYVelocity_1 [this p_maxVelocity]
  (let [ l_maxVelocity (volatile! p_maxVelocity)]
        (if (< (JR/invoke (JR/fget this :velocityYBasicDecimal) :jm_getUnscaled_0) (int (JR/unchecked-negate (JR/c2i @l_maxVelocity))))
            (do
            (JR/invoke (JR/fget this :velocityYBasicDecimal) :jm_setint_1 (int (JR/unchecked-negate (JR/c2i @l_maxVelocity))))))))
(JR/signature 'VelocityProperties :jm_limitMaxNegativeYVelocity_1 "I" 'jm_limitMaxNegativeYVelocity_1)

    
(defn jm_limitMaxYVelocity_1 [this p_maxVelocity]
  (let [ l_maxVelocity (volatile! p_maxVelocity)]
        (JR/invoke this :jm_limitMaxPositiveYVelocity_1 @l_maxVelocity)
        (JR/invoke this :jm_limitMaxNegativeYVelocity_1 @l_maxVelocity)))
(JR/signature 'VelocityProperties :jm_limitMaxYVelocity_1 "I" 'jm_limitMaxYVelocity_1)

    
(defn jm_limitMaxXVelocity_1 [this p_maxVelocity]
  (let [ l_maxVelocity (volatile! p_maxVelocity)]
        (if (> (JR/invoke (JR/fget this :velocityXBasicDecimal) :jm_getUnscaled_0) @l_maxVelocity)
            (do
            (JR/invoke (JR/fget this :velocityXBasicDecimal) :jm_setint_1 @l_maxVelocity)))
        (if (< (JR/invoke (JR/fget this :velocityXBasicDecimal) :jm_getUnscaled_0) (int (JR/unchecked-negate (JR/c2i @l_maxVelocity))))
            (do
            (JR/invoke (JR/fget this :velocityXBasicDecimal) :jm_setint_1 (int (JR/unchecked-negate (JR/c2i @l_maxVelocity))))))))
(JR/signature 'VelocityProperties :jm_limitMaxXVelocity_1 "I" 'jm_limitMaxXVelocity_1)

    
(defn jm_isOverXYMaxVelocity_1 [this p_maxVelocity]
  (let [ l_maxVelocity (volatile! p_maxVelocity)](JR/method
        (if (> (JR/invoke (JR/fget this :velocityXBasicDecimal) :jm_getUnscaled_0) @l_maxVelocity)
            (do
            (JR/jreturn true)))
        (if (< (JR/invoke (JR/fget this :velocityXBasicDecimal) :jm_getUnscaled_0) (int (JR/unchecked-negate (JR/c2i @l_maxVelocity))))
            (do
            (JR/jreturn true)))
        (if (> (JR/invoke (JR/fget this :velocityYBasicDecimal) :jm_getUnscaled_0) @l_maxVelocity)
            (do
            (JR/jreturn true)))
        (if (< (JR/invoke (JR/fget this :velocityYBasicDecimal) :jm_getUnscaled_0) (int (JR/unchecked-negate (JR/c2i @l_maxVelocity))))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'VelocityProperties :jm_isOverXYMaxVelocity_1 "I" 'jm_isOverXYMaxVelocity_1)

    
(defn jm_setVelocityi_3 [this p_magnitude p_angle p_otherAngle]
  (let [ l_magnitude (volatile! p_magnitude) l_angle (volatile! p_angle) l_otherAngle (volatile! p_otherAngle)]
        (JR/invoke-super 'BasicVelocityProperties this :jm_setVelocityi_3 @l_magnitude @l_angle @l_otherAngle)
        (JR/invoke this :jm_limitXYToForwardAndReverseMaxVelocity_0)))
(JR/signature 'VelocityProperties :jm_setVelocityi_3 "JII" 'jm_setVelocityi_3)

    
(defn jm_addVelocityi_3 [this p_magnitude p_angle p_otherAngle]
  (let [ l_magnitude (volatile! p_magnitude) l_angle (volatile! p_angle) l_otherAngle (volatile! p_otherAngle)]
        (JR/invoke-super 'BasicVelocityProperties this :jm_addVelocityi_3 @l_magnitude @l_angle @l_otherAngle)
        (JR/invoke this :jm_limitXYToForwardAndReverseMaxVelocity_0)))
(JR/signature 'VelocityProperties :jm_addVelocityi_3 "JII" 'jm_addVelocityi_3)



