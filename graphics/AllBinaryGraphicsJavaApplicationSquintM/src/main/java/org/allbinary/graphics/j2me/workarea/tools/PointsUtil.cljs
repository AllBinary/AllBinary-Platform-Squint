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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns PointsUtil (:require-macros [JR]))

(JR/register 'PointsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PointsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PointsUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PointsUtil/jstatic_instance)))

    
(defn jm_doTransforms_3 [this p_pointVector p_angle p_fulcrumPoint]
  (let [ l_pointVector (volatile! p_pointVector) l_angle (volatile! p_angle) l_fulcrumPoint (volatile! p_fulcrumPoint)]
        (JR/invoke (JR/scall 'VectorRotationGenerator :jm_getInstance_0) :jm_getListAtAngle_4 (JR/invoke @l_fulcrumPoint :jm_getX_0) (JR/invoke @l_fulcrumPoint :jm_getY_0) @l_pointVector (JR/invoke (JR/scall 'AngleFactory :jm_getInstance_0) :jm_getAt_1 (JR/invoke @l_angle :jm_intValue_0)))))
(JR/signature 'PointsUtil :jm_doTransforms_3 "Lorg/allbinary/util/BasicArrayList;Ljava/lang/Double;Lorg/allbinary/graphics/GPoint;" 'jm_doTransforms_3)



