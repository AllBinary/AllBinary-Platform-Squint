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

(ns LinesGraphicItem (:require-macros [JR]))

(JR/register 'LinesGraphicItem nil '[GraphicItemInterface])

(def jsv_RECT (atom nil))
(def jsv_ARC (atom nil))
(def jsv_STRING (atom nil))
(def jsv_CHAR (atom nil))
(def jsv_IMAGE (atom nil))
(def jsv_item (atom 0))
(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_RECT [] (JR/ensure-init jclinit-state jclinit) @jsv_RECT)
(defn jstatic_set_RECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RECT v))
(defn jstatic_ARC [] (JR/ensure-init jclinit-state jclinit) @jsv_ARC)
(defn jstatic_set_ARC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ARC v))
(defn jstatic_STRING [] (JR/ensure-init jclinit-state jclinit) @jsv_STRING)
(defn jstatic_set_STRING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STRING v))
(defn jstatic_CHAR [] (JR/ensure-init jclinit-state jclinit) @jsv_CHAR)
(defn jstatic_set_CHAR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CHAR v))
(defn jstatic_IMAGE [] (JR/ensure-init jclinit-state jclinit) @jsv_IMAGE)
(defn jstatic_set_IMAGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_IMAGE v))
(defn jstatic_item [] (JR/ensure-init jclinit-state jclinit) @jsv_item)
(defn jstatic_set_item [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_item v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_RECT "rect")
    (reset! jsv_ARC "arc")
    (reset! jsv_STRING "string")
    (reset! jsv_CHAR "char")
    (reset! jsv_IMAGE "image")
    (reset! jsv_item 0)
    (reset! jsv_NAME "Line Tool")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :gameInputStrings nil)
  (JR/fdefault this :treeNode nil)
  (JR/fdefault this :pointTreeNodeVector nil)
  (JR/fdefault this :currentMousePoint nil)
  (JR/fdefault this :fulcrumPoint nil)
  (JR/fdefault this :active false)
  (JR/fdefault this :theta 0.0)
  (JR/fdefault this :color nil)
  (JR/fdefault this :points nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :gameInputStrings (JR/scall 'GameInputStrings :jm_getInstance_0))
    (JR/fset this :active false)
    (JR/fset this :theta 0.0)
    (JR/fset this :color (JR/jvm-new java.awt.Color (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE) :jm_intValue_0)))
  this)

    
(defn jinit_0 [this]
  (let [ l_e (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :points (Points/jnew_0))
        (try (do
            (JR/invoke this :jm_init_0)
            (JR/fset this :active true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)) :else (throw jt))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LinesGraphicItem)] (jinit_0 o) o))

    
(defn jinit_1 [this p_linesNode]
  (let [ l_linesNode (volatile! p_linesNode) l_lineNodes (volatile! nil) l_numberOfLines (volatile! nil) l_lineNode (volatile! nil) l_pointNodes (volatile! nil) l_pointOneNode (volatile! nil) l_pointTwoNode (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :points (Points/jnew_0))
        (JR/invoke this :jm_init_0)
        (JR/fset this :active false)
        (vreset! l_lineNodes (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_getWithoutTextNodes_1 (JR/invoke @l_linesNode :jm_getChildNodes_0)))
        (vreset! l_numberOfLines (JR/invoke @l_lineNodes :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_numberOfLines) (do (JR/vinc l_index 1 :int false))
            (vreset! l_lineNode (JR/invoke @l_lineNodes :jm_get_1 @l_index))
            (vreset! l_pointNodes (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_getWithoutTextNodes_1 (JR/invoke @l_lineNode :jm_getChildNodes_0)))
            (vreset! l_pointOneNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (JR/fget (JR/scall 'PointsDomUtil :jm_getInstance_0) :POINTONE) @l_pointNodes))
            (JR/invoke this :jm_addPoint_1 (JR/invoke @l_pointOneNode :jm_getChildNodes_0))
            (if (== @l_index (int (JR/unchecked-subtract @l_numberOfLines 1)))
                (do
                (vreset! l_pointTwoNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (JR/fget (JR/scall 'PointsDomUtil :jm_getInstance_0) :POINTTWO) @l_pointNodes))
                (JR/invoke this :jm_addPoint_1 (JR/invoke @l_pointTwoNode :jm_getChildNodes_0))))))
        (if (== @l_numberOfLines 0)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Lines node does not contain a line")))))
  this)

(defn jnew_1 [p_linesNode ]
  (let [o (JR/alloc 'LinesGraphicItem)] (jinit_1 o p_linesNode) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :treeNode (JR/jvm-new javax.swing.tree.DefaultMutableTreeNode (str (JR/s (JR/fget (JR/scall 'PointsDomUtil :jm_getInstance_0) :LINES)) (JR/s (LinesGraphicItem/jstatic_item)))))
        (JR/ginc (fn [] (LinesGraphicItem/jstatic_item)) (fn [v] (LinesGraphicItem/jstatic_set_item v)) 1 :int false)
        (JR/invoke (JR/fget this :points) :jm_init_0)
        (JR/fset this :pointTreeNodeVector (BasicArrayListD/jnew_0))
        (JR/fset this :fulcrumPoint (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 0 0))))

    
(defn jm_translate_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y) l_basicGraphicsPipeline (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 (str (JR/s "Translating: ") (JR/s (JR/invoke (JR/fget this :points) :jm_getPoints_0))))
        (vreset! l_basicGraphicsPipeline (BasicGraphicsPipeline/jnew_1 (JR/invoke (JR/fget this :points) :jm_getPoints_0)))
        (JR/invoke @l_basicGraphicsPipeline :jm_translate_2 @l_x @l_y)
        (JR/fset this :points (Points/jnew_0))
        (JR/invoke (JR/fget this :points) :jm_addPoints_1 (JR/invoke @l_basicGraphicsPipeline :jm_getMatrix_0))))
(JR/signature 'LinesGraphicItem :jm_translate_2 "II" 'jm_translate_2)

    
(defn jm_setRotate_1 [this p_theta]
  (let [ l_theta (volatile! p_theta)]
        (JR/jwhile false false (> @l_theta (* 2.0 java.lang.Math/PI))
            (vreset! l_theta (- @l_theta (* 2.0 java.lang.Math/PI))))
        (JR/jwhile false false (< @l_theta 0.0)
            (vreset! l_theta (JR/add @l_theta (* 2.0 java.lang.Math/PI))))
        (JR/fset this :theta @l_theta)))
(JR/signature 'LinesGraphicItem :jm_setRotate_1 "D" 'jm_setRotate_1)

    
(defn jm_addRotate_1 [this p_theta]
  (let [ l_theta (volatile! p_theta)]
        (JR/invoke this :jm_setRotate_1 (JR/add (JR/fget this :theta) @l_theta))))
(JR/signature 'LinesGraphicItem :jm_addRotate_1 "D" 'jm_addRotate_1)

    
(defn jm_setAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        (JR/invoke this :jm_setRotate_1 (java.lang.Math/toRadians (double @l_angle)))))
(JR/signature 'LinesGraphicItem :jm_setAngle_1 "D" 'jm_setAngle_1)

    
(defn jm_addAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        (JR/invoke this :jm_setRotate_1 (JR/add (JR/fget this :theta) (java.lang.Math/toRadians (double @l_angle))))))
(JR/signature 'LinesGraphicItem :jm_addAngle_1 "D" 'jm_addAngle_1)

    
(defn jm_getTreeNode_0 [this]
  (let []
        (JR/fget this :treeNode)))

    
(defn jm_getName_0 [this]
  (let []
        (LinesGraphicItem/jstatic_NAME)))

    
(defn jm_getStaticName_0 []
  (let [this nil]
        (LinesGraphicItem/jstatic_NAME)))

    
(defn jm_addPoint_1_oLorg_w3c_dom_NodeList_ [this p_pointNodes]
  (JR/locking this (let [ l_pointNodes (volatile! p_pointNodes) l_list (volatile! nil) l_xNode (volatile! nil) l_xTextNode (volatile! nil) l_xInteger (volatile! nil) l_yNode (volatile! nil) l_yTextNode (volatile! nil) l_yInteger (volatile! nil) l_point (volatile! nil)]
        (vreset! l_list (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_getWithoutTextNodes_1 @l_pointNodes))
        (vreset! l_xNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :X) @l_list))
        (vreset! l_xTextNode (JR/invoke @l_xNode :jm_getFirstChild_0))
        (vreset! l_xInteger (long (JR/invoke @l_xTextNode :jm_getNodeValue_0)))
        (vreset! l_yNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :Y) @l_list))
        (vreset! l_yTextNode (JR/invoke @l_yNode :jm_getFirstChild_0))
        (vreset! l_yInteger (long (JR/invoke @l_yTextNode :jm_getNodeValue_0)))
        (vreset! l_point (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_xInteger :jm_intValue_0) (JR/invoke @l_yInteger :jm_intValue_0)))
        (JR/invoke this :jm_addPoint_1 @l_point))))
(JR/signature 'LinesGraphicItem :jm_addPoint_1 "Lorg/w3c/dom/NodeList;" 'jm_addPoint_1_oLorg_w3c_dom_NodeList_)

(declare jm_addPoint_1_oLorg_w3c_dom_NodeList_ jm_addPoint_1_oLorg_allbinary_graphics_GPoint_)
(defn jm_addPoint_1 [& jargs]
  (JR/overload "jm_addPoint_1" [["Lorg/w3c/dom/NodeList;" jm_addPoint_1_oLorg_w3c_dom_NodeList_]["Lorg/allbinary/graphics/GPoint;" jm_addPoint_1_oLorg_allbinary_graphics_GPoint_]] (rest jargs) jargs))

    
(defn jm_addPoint_1_oLorg_allbinary_graphics_GPoint_ [this p_point]
  (JR/locking this (let [ l_point (volatile! p_point)]
        (JR/invoke (JR/invoke (JR/fget this :points) :jm_getPoints_0) :jm_add_1 @l_point)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_point) this "addPoint")
        (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_add_1 (JR/jvm-new javax.swing.tree.DefaultMutableTreeNode (JR/to-string-of @l_point)))
        (JR/invoke (JR/fget this :treeNode) :jm_add_1 (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_size_0) 1)))))))
(JR/signature 'LinesGraphicItem :jm_addPoint_1 "Lorg/allbinary/graphics/GPoint;" 'jm_addPoint_1_oLorg_allbinary_graphics_GPoint_)

    
(defn jm_removePoint_0 [this]
  (JR/locking this (let [ l_point (volatile! nil) l_lastPoint (volatile! nil) l_index (volatile! nil)]
        (vreset! l_point nil)
        (if (> (JR/invoke (JR/fget this :points) :jm_getSize_0) 0)
            (do
            (vreset! l_lastPoint (int (JR/unchecked-subtract (JR/invoke (JR/fget this :points) :jm_getSize_0) 1)))
            (vreset! l_point (JR/invoke (JR/invoke (JR/fget this :points) :jm_getPoints_0) :jm_removeAt_1 @l_lastPoint))
            (vreset! l_index (int (JR/unchecked-subtract (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_size_0) 1)))
            (if (> @l_index 0)
                (do
                (JR/invoke (JR/fget this :treeNode) :jm_remove_1 (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_get_1 @l_index))
                (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_remove_1 @l_index)))))
        @l_point)))

    
(defn jm_isActive_0 [this]
  (let []
        (JR/fget this :active)))

    
(defn jm_deactivate_0 [this]
  (let []
        (JR/fset this :active false)))

    
(defn jm_activate_0 [this]
  (let []
        (JR/fset this :active true)))

    
(defn jm_duplicatePoints_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_point (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_point (JR/invoke @l_list :jm_get_1 @l_index))
            (if (some? @l_point)
                (do
                (JR/invoke (JR/invoke (JR/fget this :points) :jm_getPoints_0) :jm_add_1 (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_point :jm_getY_0)))
                (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_add_1 (JR/jvm-new javax.swing.tree.DefaultMutableTreeNode (JR/to-string-of @l_point)))
                (JR/invoke (JR/fget this :treeNode) :jm_add_1 (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_get_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :pointTreeNodeVector) :jm_size_0) 1))))))))))
(JR/signature 'LinesGraphicItem :jm_duplicatePoints_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_duplicatePoints_1)

    
(defn jm_duplicate_0 [this]
  (let [ l_linesGraphicItem (volatile! nil)]
        (vreset! l_linesGraphicItem (LinesGraphicItem/jnew_0))
        (JR/invoke @l_linesGraphicItem :jm_duplicatePoints_1 (JR/invoke (JR/fget this :points) :jm_getPoints_0))
        (JR/invoke @l_linesGraphicItem :jm_deactivate_0)
        @l_linesGraphicItem))

    
(defn jm_getAngle_0 [this]
  (let []
        (java.lang.Math/toDegrees (double (JR/fget this :theta)))))

    
(defn jm_setFulcrumPoint_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/fset this :fulcrumPoint @l_point)))
(JR/signature 'LinesGraphicItem :jm_setFulcrumPoint_1 "Lorg/allbinary/graphics/GPoint;" 'jm_setFulcrumPoint_1)

    
(defn jm_paint_5 [this p_g p_canvasAngle p_dimension p_x p_y]
  (let [ l_g (volatile! p_g) l_canvasAngle (volatile! p_canvasAngle) l_dimension (volatile! p_dimension) l_x (volatile! p_x) l_y (volatile! p_y) l_graphics (volatile! nil) l_tempPointVector (volatile! nil) l_size (volatile! nil) l_firstPoint (volatile! nil) l_secondPoint (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_graphics @l_g)
            (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke this :jm_getColor_0))
            (JR/invoke @l_graphics :jm_setStroke_1 (JR/jvm-new java.awt.BasicStroke @l_x))
            (if (and (JR/invoke this :jm_isActive_0) (some? (JR/fget this :currentMousePoint)))
                (do
                (JR/invoke (JR/invoke (JR/fget this :points) :jm_getPoints_0) :jm_add_1 (JR/fget this :currentMousePoint))))
            (vreset! l_tempPointVector (JR/invoke (JR/scall 'PointsUtil :jm_getInstance_0) :jm_doTransforms_3 (JR/invoke (JR/fget this :points) :jm_getPoints_0) @l_canvasAngle (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_dimension :jm_getWidth_0) (JR/invoke @l_dimension :jm_getHeight_0))))
            (if (and (JR/invoke this :jm_isActive_0) (some? (JR/fget this :currentMousePoint)))
                (do
                (JR/fset this :currentMousePoint (JR/invoke (JR/invoke (JR/fget this :points) :jm_getPoints_0) :jm_removeAt_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :points) :jm_getSize_0) 1))))))
            (vreset! l_size (JR/invoke @l_tempPointVector :jm_size_0))
            (vreset! l_firstPoint nil)
            (if (> @l_size 0)
                (do
                (vreset! l_firstPoint (JR/invoke @l_tempPointVector :jm_get_1 0))))
            (do (vreset! l_index 1)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_secondPoint (JR/invoke @l_tempPointVector :jm_get_1 @l_index))
                (JR/invoke @l_graphics :jm_drawLine_4 (int (JR/unchecked-subtract (JR/imul (JR/invoke @l_firstPoint :jm_getX_0) @l_x) (JR/idiv @l_x 4))) (int (JR/unchecked-subtract (JR/imul (JR/invoke @l_firstPoint :jm_getY_0) @l_y) (JR/idiv @l_y 4))) (int (JR/unchecked-subtract (JR/imul (JR/invoke @l_secondPoint :jm_getX_0) @l_x) (JR/idiv @l_x 4))) (int (JR/unchecked-subtract (JR/imul (JR/invoke @l_secondPoint :jm_getY_0) @l_y) (JR/idiv @l_y 4))))
                (vreset! l_firstPoint @l_secondPoint))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "mouseMoved" @l_e)) :else (throw jt)))))))
(JR/signature 'LinesGraphicItem :jm_paint_5 "Ljava/awt/Graphics;Ljava/lang/Double;Lorg/allbinary/graphics/j2me/workarea/canvas/IntegerDimension;II" 'jm_paint_5)

    
(defn jm_toDom_1 [this p_canvasDom]
  (let [ l_canvasDom (volatile! p_canvasDom)]
        (JR/invoke (JR/scall 'PointsDomUtil :jm_getInstance_0) :jm_toDom_2 @l_canvasDom (JR/invoke (JR/fget this :points) :jm_getPoints_0))))
(JR/signature 'LinesGraphicItem :jm_toDom_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/CanvasDom;" 'jm_toDom_1)

    
(defn jm_isValid_0 [this]
  (let []
        (JR/invoke (JR/fget this :points) :jm_isValid_0)))

    
(defn jm_getPointsInterface_0 [this]
  (let []
        (JR/fget this :points)))

    
(defn jm_setPointsInterface_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        (JR/fset this :points @l_points)))
(JR/signature 'LinesGraphicItem :jm_setPointsInterface_1 "Lorg/allbinary/graphics/j2me/workarea/tools/Points;" 'jm_setPointsInterface_1)

    
(defn jm_getColor_0 [this]
  (let []
        (JR/fget this :color)))

    
(defn jm_setColor_1 [this p_color]
  (let [ l_color (volatile! p_color)]
        (JR/fset this :color @l_color)))
(JR/signature 'LinesGraphicItem :jm_setColor_1 "Ljava/awt/Color;" 'jm_setColor_1)

    
(defn jm_mouseClicked_3 [this p_mouseEvent p_x p_y]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_x (volatile! p_x) l_y (volatile! p_y) l_mousePoint (volatile! nil) l_point (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_mousePoint (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/fget (JR/invoke @l_mouseEvent :jm_getPoint_0) :x) (JR/fget (JR/invoke @l_mouseEvent :jm_getPoint_0) :y)))
            (if (JR/eq (bit-and (JR/invoke @l_mouseEvent :jm_getModifiers_0) (JR/fget @l_mouseEvent :BUTTON1_MASK)) (JR/fget @l_mouseEvent :BUTTON1_MASK))
                (do
                (vreset! l_point (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/idiv (JR/invoke @l_mousePoint :jm_getX_0) @l_x) (JR/idiv (JR/invoke @l_mousePoint :jm_getY_0) @l_y)))
                (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 (str (JR/s "Line Point Added: ") (JR/s (JR/to-string-of @l_point))))
                (JR/invoke this :jm_addPoint_1 @l_point))
                (if (JR/eq (bit-and (JR/invoke @l_mouseEvent :jm_getModifiers_0) (JR/fget @l_mouseEvent :BUTTON3_MASK)) (JR/fget @l_mouseEvent :BUTTON3_MASK))
                (do
                (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Line Point Removed")
                (JR/invoke this :jm_removePoint_0))))
            (JR/fset this :currentMousePoint @l_mousePoint))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "mouseMoved" @l_e)) :else (throw jt)))))))
(JR/signature 'LinesGraphicItem :jm_mouseClicked_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseClicked_3)

    
(defn jm_mouseEntered_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent)]
        nil))
(JR/signature 'LinesGraphicItem :jm_mouseEntered_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseEntered_1)

    
(defn jm_mouseExited_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent)]
        nil))
(JR/signature 'LinesGraphicItem :jm_mouseExited_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseExited_1)

    
(defn jm_mousePressed_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        nil))
(JR/signature 'LinesGraphicItem :jm_mousePressed_3 "Ljava/awt/event/MouseEvent;II" 'jm_mousePressed_3)

    
(defn jm_mouseReleased_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        nil))
(JR/signature 'LinesGraphicItem :jm_mouseReleased_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseReleased_3)

    
(defn jm_mouseDragged_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        nil))
(JR/signature 'LinesGraphicItem :jm_mouseDragged_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseDragged_3)

    
(defn jm_mouseMoved_3 [this p_mouseEvent p_x p_y]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_x (volatile! p_x) l_y (volatile! p_y) l_mousePoint (volatile! nil) l_point (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_mousePoint (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/fget (JR/invoke @l_mouseEvent :jm_getPoint_0) :x) (JR/fget (JR/invoke @l_mouseEvent :jm_getPoint_0) :y)))
            (vreset! l_point (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/idiv (JR/invoke @l_mousePoint :jm_getX_0) @l_x) (JR/idiv (JR/invoke @l_mousePoint :jm_getY_0) @l_y)))
            (JR/fset this :currentMousePoint @l_point))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "mouseMoved" @l_e)) :else (throw jt)))))))
(JR/signature 'LinesGraphicItem :jm_mouseMoved_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseMoved_3)

    
(defn jm_keyPressed_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent) l_keyCode (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_keyCode (JR/invoke @l_keyEvent :jm_getKeyCode_0))
            (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_ESCAPE))
                (do
                (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Deactivated")
                (JR/invoke this :jm_deactivate_0))
                (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_UP))
                (do
                (JR/invoke this :jm_translate_2 0 (int (JR/unchecked-negate (JR/c2i 1)))))
                (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_DOWN))
                (do
                (JR/invoke this :jm_translate_2 0 1))
                (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_LEFT))
                (do
                (JR/invoke this :jm_translate_2 (int (JR/unchecked-negate (JR/c2i 1))) 0))
                (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_RIGHT))
                (do
                (JR/invoke this :jm_translate_2 1 0))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :gameInputStrings) :KEY_PRESSED) @l_e)) :else (throw jt)))))))
(JR/signature 'LinesGraphicItem :jm_keyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_keyPressed_1)

    
(defn jm_keyReleased_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'LinesGraphicItem :jm_keyReleased_1 "Ljava/awt/event/KeyEvent;" 'jm_keyReleased_1)

    
(defn jm_keyTyped_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'LinesGraphicItem :jm_keyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_keyTyped_1)



