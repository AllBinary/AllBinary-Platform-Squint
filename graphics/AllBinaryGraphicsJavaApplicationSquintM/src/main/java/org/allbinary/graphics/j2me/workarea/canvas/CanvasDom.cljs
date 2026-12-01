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
;; package org.allbinary.graphics.j2me.workarea.canvas

(ns CanvasDom (:require-macros [JR]))

(JR/register 'CanvasDom nil '[])

(def jsv_FRAME (atom nil))
(def jsv_ROTATE (atom nil))
(def jsv_SIZE (atom nil))
(def jsv_X (atom nil))
(def jsv_Y (atom nil))
(def jsv_ZOOM (atom nil))
(def jsv_GRID (atom nil))
(def jsv_ENABLED (atom nil))
(def jsv_POSSIBLE (atom nil))
(def jsv_GRAPHICITEMS (atom nil))
(def jsv_REAL_SIZE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_FRAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FRAME)
(defn jstatic_set_FRAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FRAME v))
(defn jstatic_ROTATE [] (JR/ensure-init jclinit-state jclinit) @jsv_ROTATE)
(defn jstatic_set_ROTATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ROTATE v))
(defn jstatic_SIZE [] (JR/ensure-init jclinit-state jclinit) @jsv_SIZE)
(defn jstatic_set_SIZE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SIZE v))
(defn jstatic_X [] (JR/ensure-init jclinit-state jclinit) @jsv_X)
(defn jstatic_set_X [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_X v))
(defn jstatic_Y [] (JR/ensure-init jclinit-state jclinit) @jsv_Y)
(defn jstatic_set_Y [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_Y v))
(defn jstatic_ZOOM [] (JR/ensure-init jclinit-state jclinit) @jsv_ZOOM)
(defn jstatic_set_ZOOM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ZOOM v))
(defn jstatic_GRID [] (JR/ensure-init jclinit-state jclinit) @jsv_GRID)
(defn jstatic_set_GRID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GRID v))
(defn jstatic_ENABLED [] (JR/ensure-init jclinit-state jclinit) @jsv_ENABLED)
(defn jstatic_set_ENABLED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ENABLED v))
(defn jstatic_POSSIBLE [] (JR/ensure-init jclinit-state jclinit) @jsv_POSSIBLE)
(defn jstatic_set_POSSIBLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_POSSIBLE v))
(defn jstatic_GRAPHICITEMS [] (JR/ensure-init jclinit-state jclinit) @jsv_GRAPHICITEMS)
(defn jstatic_set_GRAPHICITEMS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GRAPHICITEMS v))
(defn jstatic_REAL_SIZE [] (JR/ensure-init jclinit-state jclinit) @jsv_REAL_SIZE)
(defn jstatic_set_REAL_SIZE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REAL_SIZE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_FRAME "frame")
    (reset! jsv_ROTATE "rotate")
    (reset! jsv_SIZE "size")
    (reset! jsv_X "X")
    (reset! jsv_Y "Y")
    (reset! jsv_ZOOM "zoom")
    (reset! jsv_GRID "grid")
    (reset! jsv_ENABLED "enabled")
    (reset! jsv_POSSIBLE "possible")
    (reset! jsv_GRAPHICITEMS "graphicItems")
    (reset! jsv_REAL_SIZE "realSize")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :graphicsStrings nil)
  (JR/fdefault this :graphicItemHashMap nil)
  (JR/fdefault this :angle 0.0)
  (JR/fdefault this :dimension nil)
  (JR/fdefault this :grid nil)
    (JR/fset this :graphicsStrings (JR/scall 'GraphicsStrings :jm_getInstance_0))
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_canvasNode]
  (let [ l_canvasNode (volatile! p_canvasNode) l_name (volatile! nil) l_angleNode (volatile! nil) l_angleTextNode (volatile! nil) l_angle (volatile! nil) l_sizeNode (volatile! nil) l_xNode (volatile! nil) l_xTextNode (volatile! nil) l_x (volatile! nil) l_yNode (volatile! nil) l_yTextNode (volatile! nil) l_y (volatile! nil) l_zoomNode (volatile! nil) l_zoomTextNode (volatile! nil) l_gridNode (volatile! nil) l_gridSizeNode (volatile! nil) l_gridXNode (volatile! nil) l_gridXTextNode (volatile! nil) l_gridX (volatile! nil) l_gridYNode (volatile! nil) l_gridYTextNode (volatile! nil) l_gridY (volatile! nil) l_enableNode (volatile! nil) l_enableTextNode (volatile! nil) l_possibleNode (volatile! nil) l_possibleTextNode (volatile! nil) l_graphicItemNodeList (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :grid (Grid/jnew_0))
        (JR/fset (JR/fget this :grid) :grid (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 0 0))
        (JR/fset this :dimension (IntegerDimension/jnew_2 0 0))
        (vreset! l_name (JR/invoke @l_canvasNode :jm_getNodeName_0))
        (if (== (JR/invoke @l_name :jm_compareTo_1 (CanvasDom/jstatic_FRAME)) 0)
            (do
            (JR/fset this :graphicItemHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (vreset! l_angleNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_ROTATE) (JR/invoke @l_canvasNode :jm_getChildNodes_0)))
            (vreset! l_angleTextNode (JR/invoke @l_angleNode :jm_getFirstChild_0))
            (vreset! l_angle (JR/invoke (double (JR/invoke @l_angleTextNode :jm_getNodeValue_0)) :jm_doubleValue_0))
            (JR/invoke this :jm_setAngle_1 @l_angle)
            (vreset! l_sizeNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_SIZE) (JR/invoke @l_canvasNode :jm_getChildNodes_0)))
            (vreset! l_xNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_X) (JR/invoke @l_sizeNode :jm_getChildNodes_0)))
            (vreset! l_xTextNode (JR/invoke @l_xNode :jm_getFirstChild_0))
            (vreset! l_x (JR/invoke (long (JR/invoke @l_xTextNode :jm_getNodeValue_0)) :jm_intValue_0))
            (vreset! l_yNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_Y) (JR/invoke @l_sizeNode :jm_getChildNodes_0)))
            (vreset! l_yTextNode (JR/invoke @l_yNode :jm_getFirstChild_0))
            (vreset! l_y (JR/invoke (long (JR/invoke @l_yTextNode :jm_getNodeValue_0)) :jm_intValue_0))
            (JR/invoke this :jm_setWorkArea_2 @l_x @l_y)
            (vreset! l_zoomNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_ZOOM) (JR/invoke @l_canvasNode :jm_getChildNodes_0)))
            (vreset! l_zoomTextNode (JR/invoke @l_zoomNode :jm_getFirstChild_0))
            (JR/invoke (JR/fget this :grid) :jm_setZoom_1 (JR/invoke (long (JR/invoke @l_zoomTextNode :jm_getNodeValue_0)) :jm_intValue_0))
            (vreset! l_gridNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_GRID) (JR/invoke @l_canvasNode :jm_getChildNodes_0)))
            (vreset! l_gridSizeNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_SIZE) (JR/invoke @l_gridNode :jm_getChildNodes_0)))
            (vreset! l_gridXNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_X) (JR/invoke @l_gridSizeNode :jm_getChildNodes_0)))
            (vreset! l_gridXTextNode (JR/invoke @l_gridXNode :jm_getFirstChild_0))
            (vreset! l_gridX (JR/invoke (long (JR/invoke @l_gridXTextNode :jm_getNodeValue_0)) :jm_intValue_0))
            (vreset! l_gridYNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_Y) (JR/invoke @l_gridSizeNode :jm_getChildNodes_0)))
            (vreset! l_gridYTextNode (JR/invoke @l_gridYNode :jm_getFirstChild_0))
            (vreset! l_gridY (JR/invoke (long (JR/invoke @l_gridYTextNode :jm_getNodeValue_0)) :jm_intValue_0))
            (JR/invoke this :jm_setGrid_2 @l_gridX @l_gridY)
            (vreset! l_enableNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_ENABLED) (JR/invoke @l_gridNode :jm_getChildNodes_0)))
            (vreset! l_enableTextNode (JR/invoke @l_enableNode :jm_getFirstChild_0))
            (JR/invoke (JR/fget this :grid) :jm_showGrid_1 (JR/invoke (JR/invoke @l_enableTextNode :jm_getNodeValue_0) :jm_booleanValue_0))
            (vreset! l_possibleNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (CanvasDom/jstatic_POSSIBLE) (JR/invoke @l_gridNode :jm_getChildNodes_0)))
            (vreset! l_possibleTextNode (JR/invoke @l_possibleNode :jm_getFirstChild_0))
            (JR/fset (JR/fget this :grid) :isGridPossible (JR/invoke (JR/invoke @l_possibleTextNode :jm_getNodeValue_0) :jm_booleanValue_0))
            (vreset! l_graphicItemNodeList (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_getChildrenWithoutTextNodes_2 (CanvasDom/jstatic_GRAPHICITEMS) (JR/invoke @l_canvasNode :jm_getChildNodes_0)))
            (if (some? @l_graphicItemNodeList)
                (do
                (JR/fset this :graphicItemHashMap (JR/invoke (JR/scall 'GraphicItemFactory :jm_getInstance_0) :jm_getInstance_1 @l_graphicItemNodeList)))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Frame Element Not Found but Found: ") (JR/s @l_name)))))))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_graphics_j2me_workarea_canvas_CanvasJPanel_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/graphics/j2me/workarea/canvas/CanvasJPanel;" jinit_1_oLorg_allbinary_graphics_j2me_workarea_canvas_CanvasJPanel_]] (rest jargs) jargs))

(defn jnew_1 [p_canvasNode ]
  (let [o (JR/alloc 'CanvasDom)] (jinit_1 o p_canvasNode) o))

    
(defn jinit_1_oLorg_allbinary_graphics_j2me_workarea_canvas_CanvasJPanel_ [this p_canvasJPanel]
  (let [ l_canvasJPanel (volatile! p_canvasJPanel)]
    nil (jinitfields this)
        (JR/fset this :angle (JR/invoke @l_canvasJPanel :jm_getAngle_0))
        (JR/fset this :graphicItemHashMap (JR/invoke @l_canvasJPanel :jm_getGraphicItemHashMap_0))
        (JR/fset this :dimension (JR/invoke @l_canvasJPanel :jm_getCanvasDimension_0))
        (JR/fset this :grid (Grid/jnew_1 (JR/invoke @l_canvasJPanel :jm_getGrid_0)))
        (JR/fset this :angle (JR/invoke @l_canvasJPanel :jm_getAngle_0)))
  this)

    
(defn jm_getAngle_0 [this]
  (let []
        (JR/fget this :angle)))

    
(defn jm_getGraphicItemHashMap_0 [this]
  (let []
        (JR/fget this :graphicItemHashMap)))

    
(defn jm_setAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        (JR/fset this :angle @l_angle)))
(JR/signature 'CanvasDom :jm_setAngle_1 "D" 'jm_setAngle_1)

    
(defn jm_setWorkArea_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke this :jm_setDimension_1 (IntegerDimension/jnew_2 @l_x @l_y))))
(JR/signature 'CanvasDom :jm_setWorkArea_2 "II" 'jm_setWorkArea_2)

    
(defn jm_setGrid_2 [this p_gridX p_gridY]
  (let [ l_gridX (volatile! p_gridX) l_gridY (volatile! p_gridY)]
        (JR/fset (JR/fget this :grid) :grid (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 @l_gridX @l_gridY))))
(JR/signature 'CanvasDom :jm_setGrid_2 "II" 'jm_setGrid_2)

    
(defn jm_getPointNode_2 [this p_point p_pointName]
  (let [ l_point (volatile! p_point) l_pointName (volatile! p_pointName) l_document (volatile! nil) l_pointNode (volatile! nil) l_xNode (volatile! nil) l_xTextNode (volatile! nil) l_yNode (volatile! nil) l_yTextNode (volatile! nil)]
        (vreset! l_document (JR/scall 'WorkAreaJPanel :jm_getDocument_0))
        (vreset! l_pointNode (JR/invoke @l_document :jm_createElement_1 @l_pointName))
        (vreset! l_xNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_X)))
        (vreset! l_xTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/s (JR/invoke @l_point :jm_getX_0))))
        (JR/invoke @l_xNode :jm_appendChild_1 @l_xTextNode)
        (vreset! l_yNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_Y)))
        (vreset! l_yTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/s (JR/invoke @l_point :jm_getY_0))))
        (JR/invoke @l_yNode :jm_appendChild_1 @l_yTextNode)
        (JR/invoke @l_pointNode :jm_appendChild_1 @l_xNode)
        (JR/invoke @l_pointNode :jm_appendChild_1 @l_yNode)
        @l_pointNode))
(JR/signature 'CanvasDom :jm_getPointNode_2 "Lorg/allbinary/graphics/GPoint;Ljava/lang/String;" 'jm_getPointNode_2)

    
(defn jm_toDom_0 [this]
  (let [ l_document (volatile! nil) l_frameNode (volatile! nil) l_angleNode (volatile! nil) l_angleTextNode (volatile! nil) l_sizeNode (volatile! nil) l_zoomNode (volatile! nil) l_zoomTextNode (volatile! nil) l_gridNode (volatile! nil) l_gridSizeNode (volatile! nil) l_enableNode (volatile! nil) l_enableTextNode (volatile! nil) l_possibleNode (volatile! nil) l_possibleTextNode (volatile! nil) l_realSizeNode (volatile! nil) l_vectorCenterGenerator (volatile! nil) l_widthNode (volatile! nil) l_widthTextNode (volatile! nil) l_heightNode (volatile! nil) l_heightTextNode (volatile! nil) l_graphicItemNode (volatile! nil) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_document (JR/scall 'WorkAreaJPanel :jm_getDocument_0))
        (vreset! l_frameNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_FRAME)))
        (vreset! l_angleNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_ROTATE)))
        (vreset! l_angleTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (double (JR/invoke this :jm_getAngle_0)))))
        (JR/invoke @l_angleNode :jm_appendChild_1 @l_angleTextNode)
        (vreset! l_sizeNode (JR/invoke this :jm_getPointNode_2 (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke (JR/invoke this :jm_getDimension_0) :jm_getWidth_0) (JR/invoke (JR/invoke this :jm_getDimension_0) :jm_getHeight_0)) (CanvasDom/jstatic_SIZE)))
        (vreset! l_zoomNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_ZOOM)))
        (vreset! l_zoomTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (long (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_getZoom_0)))))
        (JR/invoke @l_zoomNode :jm_appendChild_1 @l_zoomTextNode)
        (vreset! l_gridNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_GRID)))
        (vreset! l_gridSizeNode (JR/invoke this :jm_getPointNode_2 (JR/fget (JR/invoke this :jm_getGrid_0) :grid) (CanvasDom/jstatic_SIZE)))
        (JR/invoke @l_gridNode :jm_appendChild_1 @l_gridSizeNode)
        (vreset! l_enableNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_ENABLED)))
        (vreset! l_enableTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_isGridOn_0))))
        (JR/invoke @l_enableNode :jm_appendChild_1 @l_enableTextNode)
        (JR/invoke @l_gridNode :jm_appendChild_1 @l_enableNode)
        (vreset! l_possibleNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_POSSIBLE)))
        (vreset! l_possibleTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_isGridPossible_0))))
        (JR/invoke @l_possibleNode :jm_appendChild_1 @l_possibleTextNode)
        (JR/invoke @l_gridNode :jm_appendChild_1 @l_possibleNode)
        (vreset! l_realSizeNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_REAL_SIZE)))
        (vreset! l_vectorCenterGenerator (VectorCenterGenerator/jnew_0))
        (JR/invoke @l_vectorCenterGenerator :jm_calculate_1 (JR/invoke this :jm_getGraphicItemHashMap_0))
        (vreset! l_widthNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/fget this :graphicsStrings) :WIDTH)))
        (vreset! l_widthTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/s (JR/invoke @l_vectorCenterGenerator :jm_getWidth_0))))
        (JR/invoke @l_widthNode :jm_appendChild_1 @l_widthTextNode)
        (JR/invoke @l_realSizeNode :jm_appendChild_1 @l_widthNode)
        (vreset! l_heightNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/fget this :graphicsStrings) :HEIGHT)))
        (vreset! l_heightTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/s (JR/invoke @l_vectorCenterGenerator :jm_getHeight_0))))
        (JR/invoke @l_heightNode :jm_appendChild_1 @l_heightTextNode)
        (JR/invoke @l_realSizeNode :jm_appendChild_1 @l_heightNode)
        (JR/invoke @l_frameNode :jm_appendChild_1 @l_angleNode)
        (JR/invoke @l_frameNode :jm_appendChild_1 @l_sizeNode)
        (JR/invoke @l_frameNode :jm_appendChild_1 @l_zoomNode)
        (JR/invoke @l_frameNode :jm_appendChild_1 @l_gridNode)
        (JR/invoke @l_frameNode :jm_appendChild_1 @l_realSizeNode)
        (vreset! l_graphicItemNode (JR/invoke @l_document :jm_createElement_1 (CanvasDom/jstatic_GRAPHICITEMS)))
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke (JR/fget this :graphicItemHashMap) :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (if (JR/eq (JR/invoke @l_item :jm_getName_0) (JR/scall 'LinesGraphicItem :jm_getStaticName_0))
                (do
                (if (JR/invoke @l_item :jm_isValid_0)
                    (do
                    (JR/invoke @l_graphicItemNode :jm_appendChild_1 (JR/invoke @l_item :jm_toDom_1 this))))))))
        (JR/invoke @l_frameNode :jm_appendChild_1 @l_graphicItemNode)
        @l_frameNode))

    
(defn jm_getDimension_0 [this]
  (let []
        (JR/fget this :dimension)))

    
(defn jm_setDimension_1 [this p_dimension]
  (let [ l_dimension (volatile! p_dimension)]
        (JR/fset this :dimension @l_dimension)))
(JR/signature 'CanvasDom :jm_setDimension_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/IntegerDimension;" 'jm_setDimension_1)

    
(defn jm_getGrid_0 [this]
  (let []
        (JR/fget this :grid)))



