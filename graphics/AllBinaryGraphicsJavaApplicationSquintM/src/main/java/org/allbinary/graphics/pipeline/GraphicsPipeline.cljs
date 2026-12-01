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
;; package org.allbinary.graphics.pipeline

(ns GraphicsPipeline (:require-macros [JR]))

(JR/register 'GraphicsPipeline 'BasicGraphicsPipeline '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        (BasicGraphicsPipeline/jinit_1 this @l_points) (jinitfields this))
  this)

(defn jnew_1 [p_points ]
  (let [o (JR/alloc 'GraphicsPipeline)] (jinit_1 o p_points) o))

    
(defn jm_rotateTheta_1 [this p_aTheta]
  (let [ l_aTheta (volatile! p_aTheta) l_newVector (volatile! nil) l_size (volatile! nil) l_secondPoint (volatile! nil) l_secondX (volatile! nil) l_secondY (volatile! nil) l_point (volatile! nil) l_index (volatile! nil)]
        (vreset! l_newVector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke (JR/fget this :pointBasicArrayList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_secondPoint (JR/invoke (JR/fget this :pointBasicArrayList) :jm_get_1 @l_index))
            (vreset! l_secondX (- (* (double (JR/c2i (JR/invoke @l_secondPoint :jm_getX_0))) (java.lang.Math/cos (double @l_aTheta))) (* (double (JR/c2i (JR/invoke @l_secondPoint :jm_getY_0))) (java.lang.Math/sin (double @l_aTheta)))))
            (vreset! l_secondY (JR/add (* (double (JR/c2i (JR/invoke @l_secondPoint :jm_getX_0))) (java.lang.Math/sin (double @l_aTheta))) (* (double (JR/c2i (JR/invoke @l_secondPoint :jm_getY_0))) (java.lang.Math/cos (double @l_aTheta)))))
            (vreset! l_point (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/d2i @l_secondX) (JR/d2i @l_secondY)))
            (JR/invoke @l_newVector :jm_add_1 @l_point)))
        (JR/fset this :pointBasicArrayList @l_newVector)))
(JR/signature 'GraphicsPipeline :jm_rotateTheta_1 "D" 'jm_rotateTheta_1)



