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

(ns SelectionTool (:require-macros [JR]))

(JR/register 'SelectionTool nil '[GraphicItemInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Selection Tool")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :canvasJPanel nil)
  (JR/fdefault this :active false)
  (JR/fdefault this :controlIdDown false)
  (JR/fdefault this :rectColor nil)
  (JR/fdefault this :startPoint nil)
  (JR/fdefault this :endPoint nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :active true)
    (JR/fset this :rectColor (JR/jvm-new java.awt.Color (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED) :jm_intValue_0)))
    (JR/fset this :startPoint (JR/fget (JR/scall 'PointFactory :jm_getInstance_0) :ZERO_ZERO))
    (JR/fset this :endPoint (JR/fget this :startPoint))
  this)

    
(defn jinit_1 [this p_canvasJPanel]
  (let [ l_canvasJPanel (volatile! p_canvasJPanel)]
    nil (jinitfields this)
        (JR/fset this :canvasJPanel @l_canvasJPanel))
  this)

(defn jnew_1 [p_canvasJPanel ]
  (let [o (JR/alloc 'SelectionTool)] (jinit_1 o p_canvasJPanel) o))

    
(defn jm_setColor_1 [this p_color]
  (let [ l_color (volatile! p_color)]
        nil))
(JR/signature 'SelectionTool :jm_setColor_1 "Ljava/awt/Color;" 'jm_setColor_1)

    
(defn jm_getTreeNode_0 [this]
  (let []
        nil))

    
(defn jm_getPointsInterface_0 [this]
  (let []
        nil))

    
(defn jm_setPointsInterface_1 [this p_points]
  (let [ l_points (volatile! p_points)]
        nil))
(JR/signature 'SelectionTool :jm_setPointsInterface_1 "Lorg/allbinary/graphics/j2me/workarea/tools/Points;" 'jm_setPointsInterface_1)

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_isActive_0 [this]
  (let []
        (JR/fget this :active)))

    
(defn jm_deactivate_0 [this]
  (let []
        nil))

    
(defn jm_activate_0 [this]
  (let []
        nil))

    
(defn jm_setFulcrumPoint_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        nil))
(JR/signature 'SelectionTool :jm_setFulcrumPoint_1 "Lorg/allbinary/graphics/GPoint;" 'jm_setFulcrumPoint_1)

    
(defn jm_translate_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'SelectionTool :jm_translate_2 "II" 'jm_translate_2)

    
(defn jm_setRotate_1 [this p_theta]
  (let [ l_theta (volatile! p_theta)]
        nil))
(JR/signature 'SelectionTool :jm_setRotate_1 "D" 'jm_setRotate_1)

    
(defn jm_addRotate_1 [this p_theta]
  (let [ l_theta (volatile! p_theta)]
        nil))
(JR/signature 'SelectionTool :jm_addRotate_1 "D" 'jm_addRotate_1)

    
(defn jm_setAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        nil))
(JR/signature 'SelectionTool :jm_setAngle_1 "D" 'jm_setAngle_1)

    
(defn jm_addAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        nil))
(JR/signature 'SelectionTool :jm_addAngle_1 "D" 'jm_addAngle_1)

    
(defn jm_getAngle_0 [this]
  (let []
        0.0))

    
(defn jm_makeSelection_0 [this]
  (let [ l_xRect (volatile! nil) l_xRect2 (volatile! nil) l_yRect (volatile! nil) l_yRect2 (volatile! nil) l_hashMap (volatile! nil) l_graphicItemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_xRect (JR/invoke this :jm_getXRect_0))
        (vreset! l_xRect2 (JR/add (abs (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endPoint) :jm_getX_0) (JR/invoke (JR/fget this :startPoint) :jm_getX_0)))) @l_xRect))
        (vreset! l_yRect (JR/invoke this :jm_getYRect_0))
        (vreset! l_yRect2 (JR/add (abs (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endPoint) :jm_getY_0) (JR/invoke (JR/fget this :startPoint) :jm_getY_0)))) @l_yRect))
        (vreset! l_hashMap (JR/invoke (JR/fget this :canvasJPanel) :jm_getGraphicItemHashMap_0))
        (vreset! l_graphicItemArray (JR/invoke (JR/invoke @l_hashMap :jm_keySet_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_graphicItemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/invoke @l_hashMap :jm_get_1 (JR/aget* @l_graphicItemArray @l_index)))
            (if (JR/eq (JR/invoke @l_item :jm_getName_0) (JR/scall 'LinesGraphicItem :jm_getStaticName_0))
                (do
                (if (JR/scall 'RectangleCollisionPointUtil :jm_allPointsInsideCell_7 @l_xRect @l_yRect @l_xRect2 @l_yRect2 (JR/invoke (JR/invoke @l_item :jm_getPointsInterface_0) :jm_getPoints_0) (JR/invoke (JR/fget this :canvasJPanel) :jm_getXPixelsPerWorkAreaPixel_0) (JR/invoke (JR/fget this :canvasJPanel) :jm_getYPixelsPerWorkAreaPixel_0))
                    (do
                    (JR/invoke @l_item :jm_setColor_1 java.awt.Color/YELLOW)
                    (JR/invoke @l_item :jm_activate_0))
                    (if (not (JR/fget this :controlIdDown))
                    (do
                    (JR/invoke @l_item :jm_setColor_1 java.awt.Color/WHITE)
                    (JR/invoke @l_item :jm_deactivate_0))))))))))

    
(defn jm_getXRect_0 [this]
  (let [ l_xDiff (volatile! nil) l_xRect (volatile! nil)]
        (vreset! l_xDiff (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endPoint) :jm_getX_0) (JR/invoke (JR/fget this :startPoint) :jm_getX_0))))
        (vreset! l_xRect (JR/invoke (JR/fget this :startPoint) :jm_getX_0))
        (if (< @l_xDiff 0)
            (do
            (vreset! l_xRect (JR/invoke (JR/fget this :endPoint) :jm_getX_0))))
        @l_xRect))

    
(defn jm_getYRect_0 [this]
  (let [ l_yDiff (volatile! nil) l_yRect (volatile! nil)]
        (vreset! l_yDiff (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endPoint) :jm_getY_0) (JR/invoke (JR/fget this :startPoint) :jm_getY_0))))
        (vreset! l_yRect (JR/invoke (JR/fget this :startPoint) :jm_getY_0))
        (if (< @l_yDiff 0)
            (do
            (vreset! l_yRect (JR/invoke (JR/fget this :endPoint) :jm_getY_0))))
        @l_yRect))

    
(defn jm_paint_5 [this p_g p_canvasAngle p_dimension p_x p_y]
  (let [ l_g (volatile! p_g) l_canvasAngle (volatile! p_canvasAngle) l_dimension (volatile! p_dimension) l_x (volatile! p_x) l_y (volatile! p_y) l_xRect (volatile! nil) l_width (volatile! nil) l_yRect (volatile! nil) l_height (volatile! nil)]
        (JR/invoke @l_g :jm_setColor_1 (JR/fget this :rectColor))
        (vreset! l_xRect (JR/invoke this :jm_getXRect_0))
        (vreset! l_width (abs (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endPoint) :jm_getX_0) (JR/invoke (JR/fget this :startPoint) :jm_getX_0)))))
        (vreset! l_yRect (JR/invoke this :jm_getYRect_0))
        (vreset! l_height (abs (int (JR/unchecked-subtract (JR/invoke (JR/fget this :endPoint) :jm_getY_0) (JR/invoke (JR/fget this :startPoint) :jm_getY_0)))))
        (JR/invoke @l_g :jm_drawRect_4 @l_xRect @l_yRect @l_width @l_height)))
(JR/signature 'SelectionTool :jm_paint_5 "Ljava/awt/Graphics;Ljava/lang/Double;Lorg/allbinary/graphics/j2me/workarea/canvas/IntegerDimension;II" 'jm_paint_5)

    
(defn jm_toDom_1 [this p_canvasDom]
  (let [ l_canvasDom (volatile! p_canvasDom)]
        nil))
(JR/signature 'SelectionTool :jm_toDom_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/CanvasDom;" 'jm_toDom_1)

    
(defn jm_removePoint_0 [this]
  (let []
        nil))

    
(defn jm_addPoint_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        nil))
(JR/signature 'SelectionTool :jm_addPoint_1 "Lorg/allbinary/graphics/GPoint;" 'jm_addPoint_1)

    
(defn jm_getName_0 [this]
  (let []
        (SelectionTool/jstatic_NAME)))

    
(defn jm_getStaticName_0 []
  (let [this nil]
        (SelectionTool/jstatic_NAME)))

    
(defn jm_mouseClicked_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        nil))
(JR/signature 'SelectionTool :jm_mouseClicked_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseClicked_3)

    
(defn jm_mouseMoved_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        nil))
(JR/signature 'SelectionTool :jm_mouseMoved_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseMoved_3)

    
(defn jm_mouseEntered_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent)]
        nil))
(JR/signature 'SelectionTool :jm_mouseEntered_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseEntered_1)

    
(defn jm_mouseExited_1 [this p_mouseEvent]
  (let [ l_mouseEvent (volatile! p_mouseEvent)]
        nil))
(JR/signature 'SelectionTool :jm_mouseExited_1 "Ljava/awt/event/MouseEvent;" 'jm_mouseExited_1)

    
(defn jm_mousePressed_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_PRESSED))
        (JR/fset this :startPoint (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_mouseEvent :jm_getX_0) (JR/invoke @l_mouseEvent :jm_getY_0)))
        (JR/fset this :endPoint (JR/fget this :startPoint))))
(JR/signature 'SelectionTool :jm_mousePressed_3 "Ljava/awt/event/MouseEvent;II" 'jm_mousePressed_3)

    
(defn jm_mouseReleased_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/scall 'MouseStrings :jm_getInstance_0) :MOUSE_RELEASED))
        (JR/fset this :endPoint (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_mouseEvent :jm_getX_0) (JR/invoke @l_mouseEvent :jm_getY_0)))
        (JR/fset this :active false)
        (JR/invoke this :jm_makeSelection_0)))
(JR/signature 'SelectionTool :jm_mouseReleased_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseReleased_3)

    
(defn jm_mouseDragged_3 [this p_mouseEvent p_xPixelsPerCell p_yPixelsPerCell]
  (let [ l_mouseEvent (volatile! p_mouseEvent) l_xPixelsPerCell (volatile! p_xPixelsPerCell) l_yPixelsPerCell (volatile! p_yPixelsPerCell)]
        (JR/fset this :endPoint (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 (JR/invoke @l_mouseEvent :jm_getX_0) (JR/invoke @l_mouseEvent :jm_getY_0)))))
(JR/signature 'SelectionTool :jm_mouseDragged_3 "Ljava/awt/event/MouseEvent;II" 'jm_mouseDragged_3)

    
(defn jm_keyPressed_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        (if (JR/eq (JR/invoke @l_keyEvent :jm_getKeyCode_0) (JR/fget @l_keyEvent :VK_CONTROL))
            (do
            (JR/fset this :controlIdDown true)))))
(JR/signature 'SelectionTool :jm_keyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_keyPressed_1)

    
(defn jm_keyReleased_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        (if (JR/eq (JR/invoke @l_keyEvent :jm_getKeyCode_0) (JR/fget @l_keyEvent :VK_CONTROL))
            (do
            (JR/fset this :controlIdDown false)))))
(JR/signature 'SelectionTool :jm_keyReleased_1 "Ljava/awt/event/KeyEvent;" 'jm_keyReleased_1)

    
(defn jm_keyTyped_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'SelectionTool :jm_keyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_keyTyped_1)

    
(defn jm_duplicate_0 [this]
  (let []
        nil))



