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

(ns MotionRectanglesResultsFrameCacheable (:require-macros [JR]))

(JR/register 'MotionRectanglesResultsFrameCacheable nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :motionRectangles nil)
  (JR/fdefault this :frame nil)
  this)

    
(defn jinit_2 [this p_motionRectangles p_frame]
  (let [ l_motionRectangles (volatile! p_motionRectangles) l_frame (volatile! p_frame)]
    nil (jinitfields this)
        (JR/fset this :frame @l_frame)
        (JR/invoke this :jm_setMotionRectangles_1 @l_motionRectangles))
  this)

(defn jnew_2 [p_motionRectangles p_frame ]
  (let [o (JR/alloc 'MotionRectanglesResultsFrameCacheable)] (jinit_2 o p_motionRectangles p_frame) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :frame)))

    
(defn jm_getMotionRectangles_0 [this]
  (let []
        (JR/fget this :motionRectangles)))

    
(defn jm_setMotionRectangles_1 [this p_motionRectangles]
  (let [ l_motionRectangles (volatile! p_motionRectangles)]
        (JR/fset this :motionRectangles @l_motionRectangles)))
(JR/signature 'MotionRectanglesResultsFrameCacheable :jm_setMotionRectangles_1 "Lorg/allbinary/media/image/comparison/motion/MotionRectangles;" 'jm_setMotionRectangles_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name this))
        (JR/invoke @l_stringBuffer :jm_append_1 " Frame: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getKey_0)))
        (JR/to-string-of @l_stringBuffer)))



