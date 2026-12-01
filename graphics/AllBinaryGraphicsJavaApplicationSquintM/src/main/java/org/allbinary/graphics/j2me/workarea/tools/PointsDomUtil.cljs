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

(ns PointsDomUtil (:require-macros [JR]))

(JR/register 'PointsDomUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PointsDomUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :LINES nil)
  (JR/fdefault this :POINTONE nil)
  (JR/fdefault this :POINTTWO nil)
  (JR/fdefault this :ROTATEDPOINTONE nil)
  (JR/fdefault this :ROTATEDPOINTTWO nil)
  (JR/fdefault this :LINE nil)
    (JR/fset this :LINES "lines")
    (JR/fset this :POINTONE "pointOne")
    (JR/fset this :POINTTWO "pointTwo")
    (JR/fset this :ROTATEDPOINTONE "rotatedPointOne")
    (JR/fset this :ROTATEDPOINTTWO "rotatedPointTwo")
    (JR/fset this :LINE "line")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PointsDomUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PointsDomUtil/jstatic_instance)))

    
(defn jm_toDom_2 [this p_canvasDom p_pointVector]
  (let [ l_canvasDom (volatile! p_canvasDom) l_pointVector (volatile! p_pointVector) l_tempPointVector (volatile! nil) l_document (volatile! nil) l_linesNode (volatile! nil) l_size2 (volatile! nil) l_size (volatile! nil) l_firstPoint (volatile! nil) l_rotatedFirstPoint (volatile! nil) l_index (volatile! nil) l_lineNode (volatile! nil) l_rotatedSecondPoint (volatile! nil) l_secondPoint (volatile! nil) l_pointOneNode (volatile! nil) l_pointTwoNode (volatile! nil) l_rotatedPointOneNode (volatile! nil) l_rotatedPointTwoNode (volatile! nil)]
        (vreset! l_tempPointVector (JR/invoke (JR/scall 'PointsUtil :jm_getInstance_0) :jm_doTransforms_3 @l_pointVector (double (JR/invoke @l_canvasDom :jm_getAngle_0)) (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke (JR/invoke @l_canvasDom :jm_getDimension_0) :jm_getWidth_0) (JR/invoke (JR/invoke @l_canvasDom :jm_getDimension_0) :jm_getHeight_0))))
        (vreset! l_document (JR/scall 'WorkAreaJPanel :jm_getDocument_0))
        (vreset! l_linesNode (JR/invoke @l_document :jm_createElement_1 (JR/fget this :LINES)))
        (vreset! l_size2 (JR/invoke @l_tempPointVector :jm_size_0))
        (vreset! l_size (JR/invoke @l_pointVector :jm_size_0))
        (vreset! l_firstPoint nil)
        (vreset! l_rotatedFirstPoint nil)
        (vreset! l_index 0)
        (if (and (< @l_index @l_size) (< @l_index @l_size2))
            (do
            (vreset! l_rotatedFirstPoint (JR/invoke @l_tempPointVector :jm_get_1 @l_index))
            (vreset! l_firstPoint (JR/invoke @l_pointVector :jm_get_1 @l_index))
            (JR/vinc l_index 1 :int false)))
        (JR/jwhile false false (and (< @l_index @l_size) (< @l_index @l_size2))
            (vreset! l_lineNode (JR/invoke @l_document :jm_createElement_1 (JR/fget this :LINE)))
            (vreset! l_rotatedSecondPoint (JR/invoke @l_tempPointVector :jm_get_1 @l_index))
            (vreset! l_secondPoint (JR/invoke @l_pointVector :jm_get_1 @l_index))
            (vreset! l_pointOneNode (JR/invoke this :jm_getPointNode_2 @l_firstPoint (JR/fget this :POINTONE)))
            (vreset! l_pointTwoNode (JR/invoke this :jm_getPointNode_2 @l_secondPoint (JR/fget this :POINTTWO)))
            (vreset! l_rotatedPointOneNode (JR/invoke this :jm_getPointNode_2 @l_rotatedFirstPoint (JR/fget this :ROTATEDPOINTONE)))
            (vreset! l_rotatedPointTwoNode (JR/invoke this :jm_getPointNode_2 @l_rotatedSecondPoint (JR/fget this :ROTATEDPOINTTWO)))
            (JR/invoke @l_lineNode :jm_appendChild_1 @l_pointOneNode)
            (JR/invoke @l_lineNode :jm_appendChild_1 @l_pointTwoNode)
            (JR/invoke @l_lineNode :jm_appendChild_1 @l_rotatedPointOneNode)
            (JR/invoke @l_lineNode :jm_appendChild_1 @l_rotatedPointTwoNode)
            (vreset! l_firstPoint @l_secondPoint)
            (vreset! l_rotatedFirstPoint @l_rotatedSecondPoint)
            (JR/invoke @l_linesNode :jm_appendChild_1 @l_lineNode)
            (JR/vinc l_index 1 :int false))
        @l_linesNode))
(JR/signature 'PointsDomUtil :jm_toDom_2 "Lorg/allbinary/graphics/j2me/workarea/canvas/CanvasDom;Lorg/allbinary/util/BasicArrayList;" 'jm_toDom_2)

    
(defn jm_getPointNode_2 [this p_point p_pointName]
  (let [ l_point (volatile! p_point) l_pointName (volatile! p_pointName) l_document (volatile! nil) l_pointNode (volatile! nil) l_xNode (volatile! nil) l_xTextNode (volatile! nil) l_yNode (volatile! nil) l_yTextNode (volatile! nil)]
        (vreset! l_document (JR/scall 'WorkAreaJPanel :jm_getDocument_0))
        (vreset! l_pointNode (JR/invoke @l_document :jm_createElement_1 @l_pointName))
        (vreset! l_xNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :X)))
        (vreset! l_xTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/s (JR/invoke @l_point :jm_getX_0))))
        (JR/invoke @l_xNode :jm_appendChild_1 @l_xTextNode)
        (vreset! l_yNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :Y)))
        (vreset! l_yTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/s (JR/invoke @l_point :jm_getY_0))))
        (JR/invoke @l_yNode :jm_appendChild_1 @l_yTextNode)
        (JR/invoke @l_pointNode :jm_appendChild_1 @l_xNode)
        (JR/invoke @l_pointNode :jm_appendChild_1 @l_yNode)
        @l_pointNode))
(JR/signature 'PointsDomUtil :jm_getPointNode_2 "Lorg/allbinary/graphics/GPoint;Ljava/lang/String;" 'jm_getPointNode_2)



