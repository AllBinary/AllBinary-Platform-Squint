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
;; package org.allbinary.media.image.comparison.motion

(ns MotionRectangle (:require-macros [JR]))

(JR/register 'MotionRectangle nil '[java.lang.Cloneable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rectangle nil)
  (JR/fdefault this :pixelDeltaVector nil)
  this)

    
(defn jinit_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
    nil (jinitfields this)
        (JR/invoke this :jm_setRectangle_1 @l_rectangle)
        (JR/invoke this :jm_setPixelDeltaVector_1 (BasicArrayListD/jnew_0)))
  this)

(defn jnew_1 [p_rectangle ]
  (let [o (JR/alloc 'MotionRectangle)] (jinit_1 o p_rectangle) o))

    
(defn jm_getRectangle_0 [this]
  (let []
        (JR/fget this :rectangle)))

    
(defn jm_setRectangle_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (JR/fset this :rectangle @l_rectangle)))
(JR/signature 'MotionRectangle :jm_setRectangle_1 "Ljava/awt/Rectangle;" 'jm_setRectangle_1)

    
(defn jm_getPixelDeltaVector_0 [this]
  (let []
        (JR/fget this :pixelDeltaVector)))

    
(defn jm_setPixelDeltaVector_1 [this p_pixelDeltaVector]
  (let [ l_pixelDeltaVector (volatile! p_pixelDeltaVector)]
        (JR/fset this :pixelDeltaVector @l_pixelDeltaVector)))
(JR/signature 'MotionRectangle :jm_setPixelDeltaVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setPixelDeltaVector_1)

    
(defn jm_clone_0 [this]
  (let [ l_motionRectangle (volatile! nil)]
        (vreset! l_motionRectangle (MotionRectangle/jnew_1 (JR/invoke (JR/invoke this :jm_getRectangle_0) :jm_clone_0)))
        (JR/invoke @l_motionRectangle :jm_setPixelDeltaVector_1 (JR/invoke (JR/invoke this :jm_getPixelDeltaVector_0) :jm_clone_0))
        @l_motionRectangle))



