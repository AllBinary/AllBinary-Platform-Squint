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

(ns CanvasJPanel (:require-macros [JR]))

(JR/register 'CanvasJPanel 'javax.swing.JPanel '[java.awt.event.MouseListener java.awt.event.MouseMotionListener java.awt.event.KeyListener MyGraphicItemEventListener])

(def jsv_frame (atom 0))
(def jsv_gridColor (atom nil))
(def jsv_backgroundColor (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_frame [] (JR/ensure-init jclinit-state jclinit) @jsv_frame)
(defn jstatic_set_frame [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_frame v))
(defn jstatic_gridColor [] (JR/ensure-init jclinit-state jclinit) @jsv_gridColor)
(defn jstatic_set_gridColor [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_gridColor v))
(defn jstatic_backgroundColor [] (JR/ensure-init jclinit-state jclinit) @jsv_backgroundColor)
(defn jstatic_set_backgroundColor [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_backgroundColor v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_frame 0)
    (reset! jsv_gridColor (JR/jvm-new java.awt.Color (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE) :jm_intValue_0)))
    (reset! jsv_backgroundColor (JR/jvm-new java.awt.Color (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :CLEAR_COLOR) :jm_intValue_0)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :guiLog nil)
  (JR/fdefault this :gameInputStrings nil)
  (JR/fdefault this :selectedTool nil)
  (JR/fdefault this :graphicItemHashMap nil)
  (JR/fdefault this :canvasDimension nil)
  (JR/fdefault this :angle 0.0)
  (JR/fdefault this :canvasTreeNode nil)
  (JR/fdefault this :frameLabel nil)
  (JR/fdefault this :workAreaJTreeJPanel nil)
  (JR/fdefault this :grid nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :guiLog (JR/scall 'GuiLog :jm_getInstance_0))
    (JR/fset this :gameInputStrings (JR/scall 'GameInputStrings :jm_getInstance_0))
    (JR/fset this :selectedTool nil)
    (JR/fset this :angle 0.0)
  this)

    
(defn jinit_4 [this p_workAreaJTreeJPanel p_dimension p_x p_y]
  (let [ l_workAreaJTreeJPanel (volatile! p_workAreaJTreeJPanel) l_dimension (volatile! p_dimension) l_x (volatile! p_x) l_y (volatile! p_y) l_e (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/fset this :grid (Grid/jnew_0))
        (try (do
            (JR/fset this :workAreaJTreeJPanel @l_workAreaJTreeJPanel)
            (JR/invoke this :jm_initComponents_0)
            (JR/invoke this :jm_initMyComponents_0)
            (JR/invoke this :jm_setSize_1 @l_dimension)
            (JR/invoke this :jm_setCanvasSize_2 @l_x @l_y))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "GRAPHICSCREATION"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 "Constructor Error" this "contructor" @l_e)))) :else (throw jt))))))
  this)

(defn jnew_4 [p_workAreaJTreeJPanel p_dimension p_x p_y ]
  (let [o (JR/alloc 'CanvasJPanel)] (jinit_4 o p_workAreaJTreeJPanel p_dimension p_x p_y) o))

    
(defn jinit_3 [this p_workAreaJTreeJPanel p_dimension p_canvasDom]
  (let [ l_workAreaJTreeJPanel (volatile! p_workAreaJTreeJPanel) l_dimension (volatile! p_dimension) l_canvasDom (volatile! p_canvasDom) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_graphicItemTreeNode (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/fset this :grid (Grid/jnew_1 (JR/invoke @l_canvasDom :jm_getGrid_0)))
        (try (do
            (JR/fset this :workAreaJTreeJPanel @l_workAreaJTreeJPanel)
            (JR/invoke this :jm_initComponents_0)
            (JR/invoke this :jm_initMyComponents_0)
            (JR/invoke this :jm_setSize_1 @l_dimension)
            (JR/invoke this :jm_setCanvasSize_2 (JR/invoke (JR/invoke @l_canvasDom :jm_getDimension_0) :jm_getWidth_0) (JR/invoke (JR/invoke @l_canvasDom :jm_getDimension_0) :jm_getHeight_0))
            (JR/fset this :graphicItemHashMap (JR/invoke @l_canvasDom :jm_getGraphicItemHashMap_0))
            (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/fget this :graphicItemHashMap) :jm_keySet_0) :jm_toArray_0))
            (vreset! l_size (JR/alen @l_graphicItemArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_graphicItemTreeNode (JR/aget* @l_graphicItemArray @l_index))
                (JR/invoke (JR/fget this :canvasTreeNode) :jm_add_1 @l_graphicItemTreeNode)))
            (JR/invoke this :jm_repaint_0)
            (JR/invoke this :jm_setAngle_1 (JR/invoke @l_canvasDom :jm_getAngle_0))
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_updateTree_0)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_expand_0)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "GRAPHICSCREATION"))
                (do
                (JR/invoke (JR/fget this :guiLog) :jm_put_4 "Constructor Error" this "contructor" @l_e)))) :else (throw jt))))))
  this)

(defn jnew_3 [p_workAreaJTreeJPanel p_dimension p_canvasDom ]
  (let [o (JR/alloc 'CanvasJPanel)] (jinit_3 o p_workAreaJTreeJPanel p_dimension p_canvasDom) o))

    
(defn jm_initMyComponents_0 [this]
  (let []
        (JR/fset this :frameLabel (CanvasTreeLabel/jnew_1 (str (JR/s "FrameLabel") (JR/s (JR/to-string-of (long (CanvasJPanel/jstatic_frame)))))))
        (JR/fset this :canvasTreeNode (JR/jvm-new javax.swing.tree.DefaultMutableTreeNode (JR/fget this :frameLabel)))
        (JR/ginc (fn [] (CanvasJPanel/jstatic_frame)) (fn [v] (CanvasJPanel/jstatic_set_frame v)) 1 :int false)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_add_1 (JR/invoke this :jm_getTreeNode_0))
        (JR/fset this :graphicItemHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/fset (JR/fget this :grid) :grid (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 0 0))
        (JR/invoke this :jm_setCanvasDimension_1 (IntegerDimension/jnew_2 0 0))
        (JR/fset this :selectedTool nil)
        (JR/invoke this :jm_addKeyListener_1 this)
        (JR/invoke this :jm_addMouseListener_1 this)
        (JR/invoke this :jm_addMouseMotionListener_1 this)
        (JR/scall 'MyGraphicItemEventService :jm_addListener_1 this)))

    
(defn jm_getTreeNode_0 [this]
  (let []
        (JR/fget this :canvasTreeNode)))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))))

    
(defn jm_setCanvasSize_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/fset (JR/fget this :grid) :isGridPossible true)
        (if (<= @l_x 0)
            (do
            (JR/fset (JR/fget this :grid) :isGridPossible false)
            (JR/jthrow (GraphicsException/jnew_3 (str (JR/s "X Size Error: ") (JR/s @l_x)) this "setWorkAreaSize"))))
        (if (<= @l_y 0)
            (do
            (JR/fset (JR/fget this :grid) :isGridPossible false)
            (JR/jthrow (GraphicsException/jnew_3 (str (JR/s "Y Size Error: ") (JR/s @l_y)) this "setWorkAreaSize"))))
        (if (> @l_x (JR/invoke this :jm_getWidth_0))
            (do
            (JR/fset (JR/fget this :grid) :isGridPossible false)))
        (if (> @l_y (JR/invoke this :jm_getHeight_0))
            (do
            (JR/fset (JR/fget this :grid) :isGridPossible false)))
        (JR/invoke this :jm_setCanvasDimension_1 (IntegerDimension/jnew_2 @l_x @l_y))
        (JR/fset (JR/fget this :grid) :isChanged true)))
(JR/signature 'CanvasJPanel :jm_setCanvasSize_2 "II" 'jm_setCanvasSize_2)

    
(defn jm_setGrid_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/invoke this :jm_setGrid_2 (JR/invoke @l_point :jm_getX_0) (JR/invoke @l_point :jm_getY_0))))
(JR/signature 'CanvasJPanel :jm_setGrid_1 "Lorg/allbinary/graphics/GPoint;" 'jm_setGrid_1)

    
(defn jm_setGrid_2 [this p_xSize p_ySize]
  (let [ l_xSize (volatile! p_xSize) l_ySize (volatile! p_ySize) l_e (volatile! nil)]
        (try (do
            (if (or (>= @l_xSize (JR/idiv (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getWidth_0) 2)) (< @l_xSize 1))
                (do
                (JR/jthrow (GraphicsException/jnew_3 (str (JR/s (str (JR/s (str (JR/s "X Size Error: ") (JR/s @l_xSize))) (JR/s " WorkArea X: "))) (JR/s (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getWidth_0))) this "setGrid"))))
            (if (or (>= @l_ySize (JR/idiv (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getHeight_0) 2)) (< @l_ySize 1))
                (do
                (JR/jthrow (GraphicsException/jnew_3 (str (JR/s (str (JR/s (str (JR/s "Y Size Error") (JR/s @l_ySize))) (JR/s " WorkArea Y: "))) (JR/s (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getHeight_0))) this "setGrid"))))
            (JR/fset (JR/fget this :grid) :grid (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 @l_xSize @l_ySize))
            (JR/fset (JR/fget this :grid) :isChanged true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))
(JR/signature 'CanvasJPanel :jm_setGrid_2 "II" 'jm_setGrid_2)

    
(defn jm_setDefaultGrid_0 [this]
  (let [ l_xPixelsPerWorkAreaPixel (volatile! nil) l_yPixelsPerWorkAreaPixel (volatile! nil)]
        (vreset! l_xPixelsPerWorkAreaPixel (JR/div (JR/invoke this :jm_getWidth_0) (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getWidth_0)))
        (vreset! l_yPixelsPerWorkAreaPixel (JR/div (JR/invoke this :jm_getHeight_0) (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getHeight_0)))
        (JR/invoke this :jm_setGrid_2 1 1)
        (JR/fset (JR/fget this :grid) :isChanged true)))

    
(defn jm_getAngle_0 [this]
  (let []
        (JR/fget this :angle)))

    
(defn jm_setAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        (JR/fset this :angle @l_angle)))
(JR/signature 'CanvasJPanel :jm_setAngle_1 "D" 'jm_setAngle_1)

    
(defn jm_addAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        (JR/invoke this :jm_setAngle_1 (JR/add (JR/fget this :angle) @l_angle))))
(JR/signature 'CanvasJPanel :jm_addAngle_1 "D" 'jm_addAngle_1)

    
(defn jm_explodeAll_0 [this]
  (let [ l_newPoints (volatile! nil) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_graphicItemNode (volatile! nil) l_graphicItem (volatile! nil) l_newGraphicItem (volatile! nil) l_pointOne (volatile! nil) l_pointTwo (volatile! nil) l_index (volatile! nil) l_size2 (volatile! nil)]
        (vreset! l_newPoints (BasicArrayListD/jnew_0))
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_graphicItemNode (JR/aget* @l_graphicItemArray @l_index))
            (vreset! l_graphicItem (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 @l_graphicItemNode))
            (if (JR/eq (JR/invoke @l_graphicItem :jm_getName_0) (JR/scall 'LinesGraphicItem :jm_getStaticName_0))
                (do
                (JR/jwhile false false (> (JR/invoke (JR/invoke @l_graphicItem :jm_getPointsInterface_0) :jm_getSize_0) 2)
                    (vreset! l_newGraphicItem (JR/invoke (JR/invoke (JR/scall 'GraphicItemFactory :jm_getInstance_0) :jm_getInstance_1 (JR/invoke @l_graphicItem :jm_getName_0)) :jm_getInstance_1 this))
                    (vreset! l_pointOne (JR/scall 'GPoint :jm_getInstance_1 (JR/invoke @l_graphicItem :jm_removePoint_0)))
                    (vreset! l_pointTwo (JR/scall 'GPoint :jm_getInstance_1 (JR/invoke @l_graphicItem :jm_removePoint_0)))
                    (if (and (some? @l_pointOne) (some? @l_pointTwo))
                        (do
                        (JR/invoke @l_newGraphicItem :jm_addPoint_1 @l_pointOne)
                        (JR/invoke @l_newGraphicItem :jm_addPoint_1 @l_pointTwo)))
                    (JR/invoke @l_newPoints :jm_add_1 @l_newGraphicItem))))))
        (vreset! l_size2 (JR/invoke @l_newPoints :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (vreset! l_newGraphicItem (JR/invoke @l_newPoints :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :canvasTreeNode) :jm_add_1 (JR/invoke @l_newGraphicItem :jm_getTreeNode_0))
            (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_put_2 (JR/invoke @l_newGraphicItem :jm_getTreeNode_0) @l_newGraphicItem)))
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_updateTree_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_expand_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)))

    
(defn jm_explode_2 [this p_howMuch p_explosionType]
  (let [ l_howMuch (volatile! p_howMuch) l_explosionType (volatile! p_explosionType) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_basicArrayList (volatile! nil) l_newPoints (volatile! nil) l_angleDelta (volatile! nil) l_index (volatile! nil)]
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (vreset! l_basicArrayList (JR/invoke (JR/scall 'VectorExplosionGenerator :jm_getInstance_0) :jm_createList_3 (JR/invoke (JR/invoke @l_item :jm_getPointsInterface_0) :jm_getPoints_0) @l_howMuch (JR/fget (JR/scall 'VectorExplosionGenerator :jm_getInstance_0) :RANDOM)))
            (vreset! l_newPoints (Points/jnew_0))
            (JR/invoke @l_newPoints :jm_addPoints_1 @l_basicArrayList)
            (JR/invoke @l_item :jm_setPointsInterface_1 @l_newPoints)
            (vreset! l_angleDelta (JR/invoke (JR/scall 'RandomRotationFactory :jm_getInstance_0) :jm_getNextRandomAngle_1 @l_howMuch))
            (JR/invoke @l_item :jm_setAngle_1 @l_angleDelta)))
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_explode_2 "II" 'jm_explode_2)

    
(defn jm_mirror_0 [this]
  (let [ l_width (volatile! nil) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_basicArrayList (volatile! nil) l_newPoints (volatile! nil) l_index (volatile! nil)]
        (vreset! l_width (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getWidth_0))
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (vreset! l_basicArrayList (JR/invoke (JR/scall 'VectorMirrorGenerator :jm_getInstance_0) :jm_getInstance_2 (JR/invoke (JR/invoke @l_item :jm_getPointsInterface_0) :jm_getPoints_0) @l_width))
            (vreset! l_newPoints (Points/jnew_0))
            (JR/invoke @l_newPoints :jm_addPoints_1 @l_basicArrayList)
            (JR/invoke @l_item :jm_setPointsInterface_1 @l_newPoints)))
        (JR/invoke this :jm_repaint_0)))

    
(defn jm_center_0 [this]
  (let []
        (JR/invoke (VectorCenterGenerator/jnew_0) :jm_transform_1 (JR/invoke this :jm_getGraphicItemHashMap_0))
        (JR/invoke this :jm_repaint_0)))

    
(defn jm_setNewTool_0 [this]
  (let [ l_newNode (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Tool Selected")
            (JR/fset this :selectedTool (JR/invoke (JR/invoke (JR/scall 'ToolFactory :jm_getInstance_0) :jm_getSelectedToolFactory_0) :jm_getInstance_1 this))
            (vreset! l_newNode (JR/invoke (JR/fget this :selectedTool) :jm_getTreeNode_0))
            (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_put_2 @l_newNode (JR/fget this :selectedTool))
            (JR/invoke (JR/fget this :canvasTreeNode) :jm_add_1 @l_newNode)
            (if (nil? (JR/invoke this :jm_getSelectedTool_0))
                (do
                (JR/jthrow (GraphicsException/jnew_3 "No Tool Selected" this "setSelectedTool")))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))

    
(defn jm_duplicateGraphicItem_1 [this p_graphicItem]
  (let [ l_graphicItem (volatile! p_graphicItem) l_graphicItemClone (volatile! nil)]
        (vreset! l_graphicItemClone (JR/invoke @l_graphicItem :jm_duplicate_0))
        (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_put_2 (JR/invoke @l_graphicItemClone :jm_getTreeNode_0) @l_graphicItemClone)
        (JR/invoke (JR/fget this :canvasTreeNode) :jm_add_1 (JR/invoke @l_graphicItemClone :jm_getTreeNode_0))))
(JR/signature 'CanvasJPanel :jm_duplicateGraphicItem_1 "Lorg/allbinary/graphics/j2me/workarea/tools/GraphicItemInterface;" 'jm_duplicateGraphicItem_1)

    
(defn jm_duplicateGraphicItemHashMap_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_mutableTreeNodeArray (volatile! nil) l_size (volatile! nil) l_treeNode (volatile! nil) l_graphicItem (volatile! nil) l_index (volatile! nil)]
        (vreset! l_mutableTreeNodeArray (JR/invoke (JR/invoke @l_hashMap :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_mutableTreeNodeArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_treeNode (JR/aget* @l_mutableTreeNodeArray @l_index))
            (vreset! l_graphicItem (JR/invoke @l_hashMap :jm_get_1 @l_treeNode))
            (JR/invoke this :jm_duplicateGraphicItem_1 @l_graphicItem)))))
(JR/signature 'CanvasJPanel :jm_duplicateGraphicItemHashMap_1 "Ljava/util/HashMap;" 'jm_duplicateGraphicItemHashMap_1)

    
(defn jm_getGraphicItemHashMap_0 [this]
  (let []
        (JR/fget this :graphicItemHashMap)))

    
(defn jm_getXPixelsPerWorkAreaPixel_0 [this]
  (let [ l_x (volatile! nil)]
        (vreset! l_x (JR/div (* (JR/invoke (JR/fget (JR/invoke this :jm_getGrid_0) :grid) :jm_getX_0) (- (JR/invoke this :jm_getWidth_0) 10)) (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getWidth_0)))
        (if (== (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_getZoom_0) 1)
            (do
            1)
            (do
            @l_x))))

    
(defn jm_getYPixelsPerWorkAreaPixel_0 [this]
  (let [ l_y (volatile! nil)]
        (vreset! l_y (JR/div (* (JR/invoke (JR/fget (JR/invoke this :jm_getGrid_0) :grid) :jm_getY_0) (- (JR/invoke this :jm_getHeight_0) 10)) (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getHeight_0)))
        (if (== (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_getZoom_0) 1)
            (do
            1)
            (do
            @l_y))))

    
(defn jm_getSelectedTool_0 [this]
  (let []
        (JR/fget this :selectedTool)))

    
(defn jm_drawItems_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_angleDouble (volatile! nil) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_angleDouble (double (JR/fget this :angle)))
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (JR/invoke @l_item :jm_paint_5 @l_graphics @l_angleDouble (JR/invoke this :jm_getCanvasDimension_0) (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0))))))
(JR/signature 'CanvasJPanel :jm_drawItems_1 "Ljava/awt/Graphics;" 'jm_drawItems_1)

    
(defn jm_drawGrid_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_xAdjust (volatile! nil) l_yAdjust (volatile! nil) l_xLeft (volatile! nil) l_yUpper (volatile! nil) l_xRight (volatile! nil) l_yLower (volatile! nil) l_value (volatile! nil)]
        (vreset! l_xAdjust (JR/div (rem (JR/invoke this :jm_getWidth_0) (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0)) 2))
        (vreset! l_yAdjust (JR/div (rem (JR/invoke this :jm_getHeight_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0)) 2))
        (vreset! l_xLeft @l_xAdjust)
        (vreset! l_yUpper @l_yAdjust)
        (vreset! l_xRight (- (JR/invoke this :jm_getWidth_0) @l_xAdjust))
        (vreset! l_yLower (- (JR/invoke this :jm_getHeight_0) @l_yAdjust))
        (JR/invoke @l_graphics :jm_setColor_1 (CanvasJPanel/jstatic_gridColor))
        (do (vreset! l_value @l_yAdjust)
            (JR/jfor false false (<= @l_value (- (JR/invoke this :jm_getHeight_0) @l_yAdjust)) (do (vreset! l_value (int (JR/unchecked-add @l_value (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0)))))
            (JR/invoke @l_graphics :jm_drawLine_4 @l_xLeft @l_value @l_xRight @l_value)))
        (do (vreset! l_value @l_xAdjust)
            (JR/jfor false false (<= @l_value (- (JR/invoke this :jm_getWidth_0) @l_xAdjust)) (do (vreset! l_value (int (JR/unchecked-add @l_value (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0)))))
            (JR/invoke @l_graphics :jm_drawLine_4 @l_value @l_yUpper @l_value @l_yLower)))))
(JR/signature 'CanvasJPanel :jm_drawGrid_1 "Ljava/awt/Graphics;" 'jm_drawGrid_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_e (volatile! nil)]
        (try (do
            (if (JR/fget (JR/invoke this :jm_getGrid_0) :isChanged)
                (do
                (JR/invoke @l_graphics :jm_setColor_1 (CanvasJPanel/jstatic_backgroundColor))
                (JR/invoke @l_graphics :jm_fillRect_4 0 0 (JR/invoke this :jm_getWidth_0) (JR/invoke this :jm_getHeight_0))
                (if (and (and (> (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_getZoom_0) 2) (JR/fget (JR/invoke this :jm_getGrid_0) :isGridOn)) (JR/fget (JR/invoke this :jm_getGrid_0) :isGridPossible))
                    (do
                    (JR/invoke this :jm_setDefaultGrid_0)
                    (JR/invoke this :jm_drawGrid_1 @l_graphics)))
                (JR/invoke this :jm_drawItems_1 @l_graphics)
                (JR/invoke @l_graphics :jm_drawString_3 (JR/to-string-of (double (JR/invoke this :jm_getAngle_0))) (- (JR/invoke this :jm_getWidth_0) 75) (- (JR/invoke this :jm_getHeight_0) 15))
                (JR/fset (JR/fget this :grid) :isChanged false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))
(JR/signature 'CanvasJPanel :jm_paint_1 "Ljava/awt/Graphics;" 'jm_paint_1)

    
(defn jm_repaint_0 [this]
  (let []
        (if (some? (JR/fget this :grid))
            (do
            (JR/fset (JR/fget this :grid) :isChanged true)))
        (JR/invoke-super javax.swing.JPanel this :jm_repaint_0)))

    
(defn jm_toDom_0 [this]
  (let []
        (JR/invoke (CanvasDom/jnew_1 this) :jm_toDom_0)))

    
(defn jm_changed_0 [this]
  (let []
        (JR/fset (JR/fget this :grid) :isChanged true)))

    
(defn jm_mouseClicked_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_graphicItem (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (str (JR/s (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_CLICKED_LABEL)) (JR/s (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
        (if (and (some? (JR/invoke this :jm_getSelectedTool_0)) (JR/invoke (JR/invoke this :jm_getSelectedTool_0) :jm_isActive_0))
            (do
            (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
            (JR/invoke @l_graphicItem :jm_mouseClicked_3 @l_mouseEvent (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0)))
            (do
            (JR/invoke this :jm_setNewTool_0)
            (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
            (if (some? @l_graphicItem)
                (do
                (JR/invoke @l_graphicItem :jm_mouseClicked_3 @l_mouseEvent (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0))))))
        (JR/fset (JR/fget this :grid) :isChanged true)
        (JR/invoke this :jm_repaint_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_updateTree_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_expand_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_mouseClicked_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseClicked_1)

    
(defn jm_mouseEntered_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
(JR/signature 'CanvasJPanel :jm_mouseEntered_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseEntered_1)

    
(defn jm_mouseExited_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
(JR/signature 'CanvasJPanel :jm_mouseExited_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseExited_1)

    
(defn jm_mousePressed_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_graphicItem (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (str (JR/s (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_PRESSED_LABEL)) (JR/s (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
        (if (some? (JR/invoke this :jm_getSelectedTool_0))
            (do
            (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
            (JR/invoke @l_graphicItem :jm_mousePressed_3 @l_mouseEvent (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0))))
        (JR/invoke this :jm_requestFocus_0)
        (JR/fset (JR/fget this :grid) :isChanged true)
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_mousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_mousePressed_1)

    
(defn jm_mouseReleased_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_graphicItem (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (str (JR/s (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_RELEASED_LABEL)) (JR/s (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
        (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
        (if (some? @l_graphicItem)
            (do
            (JR/invoke @l_graphicItem :jm_mouseReleased_3 @l_mouseEvent (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0))))
        (JR/invoke this :jm_requestFocus_0)
        (JR/fset (JR/fget this :grid) :isChanged true)
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_mouseReleased_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseReleased_1)

    
(defn jm_mouseDragged_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_graphicItem (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (str (JR/s (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_DRAGGED_LABEL)) (JR/s (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
        (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
        (if (some? @l_graphicItem)
            (do
            (JR/invoke @l_graphicItem :jm_mouseDragged_3 @l_mouseEvent (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0))))
        (JR/invoke this :jm_requestFocus_0)
        (JR/fset (JR/fget this :grid) :isChanged true)
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_mouseDragged_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseDragged_1)

    
(defn jm_mouseMoved_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_graphicItem (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatusNoLog_1 (str (JR/s (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_MOVED_LABEL)) (JR/s (JR/invoke this :jm_logMouseEvent_1 @l_mouseEvent))))
        (if (and (some? (JR/invoke this :jm_getSelectedTool_0)) (JR/invoke (JR/invoke this :jm_getSelectedTool_0) :jm_isActive_0))
            (do
            (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
            (JR/invoke @l_graphicItem :jm_mouseMoved_3 @l_mouseEvent (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0))))
        (JR/invoke this :jm_requestFocus_0)
        (JR/fset (JR/fget this :grid) :isChanged true)
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_mouseMoved_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseMoved_1)

    
(defn jm_logMouseEvent_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :X_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/idiv (JR/invoke @l_mouseEvent :jm_getX_0) (JR/invoke this :jm_getXPixelsPerWorkAreaPixel_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :Y_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/idiv (JR/invoke @l_mouseEvent :jm_getY_0) (JR/invoke this :jm_getYPixelsPerWorkAreaPixel_0)))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'CanvasJPanel :jm_logMouseEvent_1 "Ljava/awt/event/MouseEvent;" 'jm_logMouseEvent_1)

    
(defn jm_keyPressed_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_graphicItemInterface (volatile! nil) l_keyCode (volatile! nil) l_index (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil) l_graphicItem (volatile! nil)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Key Pressed")
        (try (do
            (vreset! l_graphicItemArray (JR/invoke (JR/invoke (JR/fget this :graphicItemHashMap) :jm_keySet_0) :jm_toArray_0))
            (vreset! l_size (JR/alen @l_graphicItemArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_graphicItemInterface (JR/invoke (JR/fget this :graphicItemHashMap) :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
                (vreset! l_keyCode (JR/invoke @l_keyEvent :jm_getKeyCode_0))
                (if (JR/invoke @l_graphicItemInterface :jm_isActive_0)
                    (do
                    (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_UP))
                        (do
                        (JR/invoke @l_graphicItemInterface :jm_translate_2 0 (int (JR/unchecked-negate (JR/c2i 1)))))
                        (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_DOWN))
                        (do
                        (JR/invoke @l_graphicItemInterface :jm_translate_2 0 1))
                        (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_LEFT))
                        (do
                        (JR/invoke @l_graphicItemInterface :jm_translate_2 (int (JR/unchecked-negate (JR/c2i 1))) 0))
                        (if (JR/eq @l_keyCode (JR/fget @l_keyEvent :VK_RIGHT))
                        (do
                        (JR/invoke @l_graphicItemInterface :jm_translate_2 1 0)))))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget (JR/fget this :gameInputStrings) :KEY_PRESSED) @l_e)) :else (throw jt)))))
        (if (and (some? (JR/invoke this :jm_getSelectedTool_0)) (JR/invoke (JR/invoke this :jm_getSelectedTool_0) :jm_isActive_0))
            (do
            (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Key Pressed for Tool")
            (vreset! l_graphicItem (JR/invoke this :jm_getSelectedTool_0))
            (JR/invoke @l_graphicItem :jm_keyPressed_1 @l_keyEvent))
            (do
            (JR/invoke this :jm_setNewTool_0)))
        (JR/fset (JR/fget this :grid) :isChanged true)
        (JR/invoke this :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_keyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_keyPressed_1)

    
(defn jm_keyReleased_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'CanvasJPanel :jm_keyReleased_1 "Ljava/awt/event/KeyEvent;" 'jm_keyReleased_1)

    
(defn jm_keyTyped_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'CanvasJPanel :jm_keyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_keyTyped_1)

    
(defn jm_delete_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_remove_1 (JR/invoke @l_evt :jm_getTreeNode_0))
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_updateTree_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_expand_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)))
(JR/signature 'CanvasJPanel :jm_delete_1 "Lorg/allbinary/graphics/j2me/workarea/tools/event/MyGraphicItemEvent;" 'jm_delete_1)

    
(defn jm_deselect_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_graphicItemInterface (volatile! nil)]
        (vreset! l_graphicItemInterface (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 (JR/invoke @l_evt :jm_getTreeNode_0)))
        (if (some? @l_graphicItemInterface)
            (do
            (JR/invoke @l_graphicItemInterface :jm_setColor_1 java.awt.Color/WHITE)
            (JR/invoke @l_graphicItemInterface :jm_deactivate_0)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)))))
(JR/signature 'CanvasJPanel :jm_deselect_1 "Lorg/allbinary/graphics/j2me/workarea/tools/event/MyGraphicItemEvent;" 'jm_deselect_1)

    
(defn jm_highlight_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_graphicItemInterface (volatile! nil)]
        (vreset! l_graphicItemInterface (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 (JR/invoke @l_evt :jm_getTreeNode_0)))
        (if (some? @l_graphicItemInterface)
            (do
            (JR/invoke @l_graphicItemInterface :jm_setColor_1 java.awt.Color/YELLOW)
            (JR/invoke @l_graphicItemInterface :jm_activate_0)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)))))
(JR/signature 'CanvasJPanel :jm_highlight_1 "Lorg/allbinary/graphics/j2me/workarea/tools/event/MyGraphicItemEvent;" 'jm_highlight_1)

    
(defn jm_duplicate_0 [this]
  (let [ l_newCanvasJPanel (volatile! nil)]
        (vreset! l_newCanvasJPanel (CanvasJPanel/jnew_4 (JR/fget this :workAreaJTreeJPanel) (JR/invoke this :jm_getSize_0) (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getWidth_0) (JR/invoke (JR/invoke this :jm_getCanvasDimension_0) :jm_getHeight_0)))
        (JR/invoke @l_newCanvasJPanel :jm_setGrid_1 (JR/invoke (JR/invoke this :jm_getGrid_0) :jm_getGrid_0))
        (JR/invoke @l_newCanvasJPanel :jm_setAngle_1 (JR/invoke this :jm_getAngle_0))
        (JR/invoke @l_newCanvasJPanel :jm_duplicateGraphicItemHashMap_1 (JR/invoke this :jm_getGraphicItemHashMap_0))
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_updateTree_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_expand_0)
        (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)
        @l_newCanvasJPanel))

    
(defn jm_duplicate_1 [this p_event]
  (let [ l_event (volatile! p_event) l_treeNode (volatile! nil) l_graphicItem (volatile! nil)]
        (vreset! l_treeNode (JR/invoke @l_event :jm_getTreeNode_0))
        (vreset! l_graphicItem (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 @l_treeNode))
        (if (some? @l_graphicItem)
            (do
            (JR/invoke this :jm_duplicateGraphicItem_1 @l_graphicItem)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_updateTree_0)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_expand_0)
            (JR/invoke (JR/fget this :workAreaJTreeJPanel) :jm_repaint_0)))))
(JR/signature 'CanvasJPanel :jm_duplicate_1 "Lorg/allbinary/graphics/j2me/workarea/tools/event/MyGraphicItemEvent;" 'jm_duplicate_1)

    
(defn jm_rotate_1 [this p_event]
  (let [ l_event (volatile! p_event) l_treeNode (volatile! nil) l_graphicItem (volatile! nil)]
        (vreset! l_treeNode (JR/invoke @l_event :jm_getTreeNode_0))
        (vreset! l_graphicItem (JR/invoke (JR/invoke this :jm_getGraphicItemHashMap_0) :jm_get_1 @l_treeNode))
        (if (some? @l_graphicItem)
            (do
            (JR/invoke @l_graphicItem :jm_addAngle_1 (JR/invoke @l_event :jm_getAngle_0))))))
(JR/signature 'CanvasJPanel :jm_rotate_1 "Lorg/allbinary/graphics/j2me/workarea/tools/event/MyGraphicItemEvent;" 'jm_rotate_1)

    
(defn jm_getCanvasDimension_0 [this]
  (let []
        (JR/fget this :canvasDimension)))

    
(defn jm_setCanvasDimension_1 [this p_canvasDimension]
  (let [ l_canvasDimension (volatile! p_canvasDimension)]
        (JR/fset this :canvasDimension @l_canvasDimension)))
(JR/signature 'CanvasJPanel :jm_setCanvasDimension_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/IntegerDimension;" 'jm_setCanvasDimension_1)

    
(defn jm_getGrid_0 [this]
  (let []
        (JR/fget this :grid)))



