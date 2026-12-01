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
;; package org.allbinary.graphics.j2me.workarea

(ns WorkAreaJPanel (:require-macros [JR]))

(JR/register 'WorkAreaJPanel 'javax.swing.JPanel '[WorkAreaJPanelInterface MyCanvasEventListener java.util.EventListener java.lang.Runnable])

(def jsv_document (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_document [] (JR/ensure-init jclinit-state jclinit) @jsv_document)
(defn jstatic_set_document [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_document v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :canvasJPanelList nil)
  (JR/fdefault this :canvasHolderJPanel nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :selectedFrame 0)
  (JR/fdefault this :propertiesJPanel nil)
  (JR/fdefault this :workAreaJTreeJPanel nil)
  (JR/fdefault this :isPlaying false)
  (JR/fdefault this :innerJPanel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :isPlaying false)
  this)

    
(defn jinit_4 [this p_name p_dimension p_x p_y]
  (let [ l_name (volatile! p_name) l_dimension (volatile! p_dimension) l_x (volatile! p_x) l_y (volatile! p_y) l_canvasJPanel (volatile! nil) l_e (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (try (do
            (JR/invoke this :jm_initComponents_0)
            (JR/fset this :name @l_name)
            (JR/invoke this :jm_initMyComponents_1 @l_dimension)
            (JR/fset this :workAreaJTreeJPanel (WorkAreaJTreeJPanel/jnew_1 (JR/fget this :name)))
            (vreset! l_canvasJPanel (CanvasJPanel/jnew_4 (JR/fget this :workAreaJTreeJPanel) (JR/invoke this :jm_getSize_0) @l_x @l_y))
            (JR/invoke (JR/fget this :canvasJPanelList) :jm_add_1 @l_canvasJPanel)
            (JR/fset this :selectedFrame 0)
            (JR/invoke (JR/fget this :propertiesJPanel) :jm_set_1 (JR/fget this :workAreaJTreeJPanel))
            (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_add_1 @l_canvasJPanel))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_4 [p_name p_dimension p_x p_y ]
  (let [o (JR/alloc 'WorkAreaJPanel)] (jinit_4 o p_name p_dimension p_x p_y) o))

    
(defn jinit_2 [this p_workAreaDom p_dimension]
  (let [ l_workAreaDom (volatile! p_workAreaDom) l_dimension (volatile! p_dimension) l_canvasNodeList (volatile! nil) l_numberOfFrames (volatile! nil) l_node (volatile! nil) l_canvasJPanel (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (try (do
            (JR/invoke this :jm_initComponents_0)
            (JR/fset this :name (JR/invoke @l_workAreaDom :jm_getName_0))
            (JR/invoke this :jm_initMyComponents_1 @l_dimension)
            (vreset! l_canvasNodeList (JR/invoke @l_workAreaDom :jm_getCanvasNodes_0))
            (vreset! l_numberOfFrames (JR/invoke @l_canvasNodeList :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_numberOfFrames) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_canvasNodeList :jm_get_1 @l_index))
                (vreset! l_canvasJPanel (CanvasJPanel/jnew_3 (JR/fget this :workAreaJTreeJPanel) (JR/invoke this :jm_getSize_0) (CanvasDom/jnew_1 @l_node)))
                (JR/invoke (JR/fget this :canvasJPanelList) :jm_add_1 @l_canvasJPanel)))
            (JR/fset this :selectedFrame 0)
            (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_add_1 (JR/invoke this :jm_getCurrentFrame_0))
            (JR/invoke (JR/fget this :propertiesJPanel) :jm_set_1 (JR/fget this :workAreaJTreeJPanel)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/scall 'LOGGING :jm_contains_1 (JR/sget 'LOGGING "LOADINGERROR"))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Constructor Error" this "WorkAreaJPanel" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_2 [p_workAreaDom p_dimension ]
  (let [o (JR/alloc 'WorkAreaJPanel)] (jinit_2 o p_workAreaDom p_dimension) o))

    
(defn jm_initMyComponents_1 [this p_dimension]
  (let [ l_dimension (volatile! p_dimension) l_gridBagLayout (volatile! nil) l_gridBagConstraints (volatile! nil) l_toolJPanel (volatile! nil)]
        (JR/fset this :workAreaJTreeJPanel (WorkAreaJTreeJPanel/jnew_1 (JR/fget this :name)))
        (JR/fset this :canvasHolderJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_setSize_1 @l_dimension)
        (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
        (JR/invoke this :jm_setSize_1 @l_dimension)
        (JR/fset this :canvasJPanelList (JR/jvm-new java.util.LinkedList))
        (vreset! l_gridBagLayout (JR/jvm-new java.awt.GridBagLayout))
        (vreset! l_gridBagConstraints (JR/jvm-new java.awt.GridBagConstraints))
        (JR/invoke (JR/fget this :innerJPanel) :jm_setLayout_1 @l_gridBagLayout)
        (JR/fset @l_gridBagConstraints :gridx 0)
        (JR/fset @l_gridBagConstraints :gridy 0)
        (JR/fset @l_gridBagConstraints :gridwidth 1)
        (JR/fset @l_gridBagConstraints :fill java.awt.GridBagConstraints/BOTH)
        (JR/fset @l_gridBagConstraints :weightx 0.05)
        (JR/fset @l_gridBagConstraints :weighty 0.05)
        (vreset! l_toolJPanel (ToolJPanel/jnew_0))
        (JR/invoke @l_gridBagLayout :jm_setConstraints_2 @l_toolJPanel @l_gridBagConstraints)
        (JR/invoke (JR/fget this :innerJPanel) :jm_add_1 @l_toolJPanel)
        (vreset! l_gridBagConstraints (JR/jvm-new java.awt.GridBagConstraints))
        (JR/fset @l_gridBagConstraints :gridx 1)
        (JR/fset @l_gridBagConstraints :gridy 0)
        (JR/fset @l_gridBagConstraints :gridwidth 6)
        (JR/fset @l_gridBagConstraints :fill java.awt.GridBagConstraints/BOTH)
        (JR/fset @l_gridBagConstraints :weightx 1)
        (JR/fset @l_gridBagConstraints :weighty 1)
        (JR/invoke @l_gridBagLayout :jm_setConstraints_2 (JR/fget this :canvasHolderJPanel) @l_gridBagConstraints)
        (JR/invoke (JR/fget this :innerJPanel) :jm_add_1 (JR/fget this :canvasHolderJPanel))
        (vreset! l_gridBagConstraints (JR/jvm-new java.awt.GridBagConstraints))
        (JR/fset @l_gridBagConstraints :gridx 8)
        (JR/fset @l_gridBagConstraints :gridy 0)
        (JR/fset @l_gridBagConstraints :gridwidth java.awt.GridBagConstraints/REMAINDER)
        (JR/fset @l_gridBagConstraints :fill java.awt.GridBagConstraints/BOTH)
        (JR/fset @l_gridBagConstraints :weightx 0.1)
        (JR/fset @l_gridBagConstraints :weighty 0.1)
        (JR/fset this :propertiesJPanel (PropertiesJPanel/jnew_0))
        (JR/invoke @l_gridBagLayout :jm_setConstraints_2 (JR/fget this :propertiesJPanel) @l_gridBagConstraints)
        (JR/invoke (JR/fget this :innerJPanel) :jm_add_1 (JR/fget this :propertiesJPanel))
        (JR/scall 'MyCanvasEventService :jm_addListener_1 this)))
(JR/signature 'WorkAreaJPanel :jm_initMyComponents_1 "Ljava/awt/Dimension;" 'jm_initMyComponents_1)

    
(defn jm_getCanvasHashMap_0 [this]
  (let [ l_canvasJPanelHashMap (volatile! nil) l_size (volatile! nil) l_canvasJPanel (volatile! nil) l_index (volatile! nil)]
        (vreset! l_canvasJPanelHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_size (JR/invoke (JR/fget this :canvasJPanelList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_canvasJPanel (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 @l_index))
            (JR/invoke @l_canvasJPanelHashMap :jm_put_2 (JR/invoke @l_canvasJPanel :jm_getTreeNode_0) (long @l_index))))
        @l_canvasJPanelHashMap))

    
(defn jm_play_0 [this]
  (JR/locking this (let []
        (JR/fset this :isPlaying true))))

    
(defn jm_stop_0 [this]
  (JR/locking this (let []
        (JR/fset this :isPlaying false))))

    
(defn jm_isPlaying_0 [this]
  (JR/locking this (let []
        (JR/fget this :isPlaying))))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'WorkAreaJPanel :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_disableCanvas_0 [this]
  (let []
        (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_removeAll_0)))

    
(defn jm_enableCanvas_0 [this]
  (let []
        (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_add_1 (JR/invoke this :jm_getCurrentFrame_0))))

    
(defn jm_deselect_0 [this]
  (let []
        (JR/invoke-super javax.swing.JPanel this :jm_setVisible_1 false)))

    
(defn jm_select_0 [this]
  (let [ l_component (volatile! nil)]
        (JR/invoke-super javax.swing.JPanel this :jm_setVisible_1 true)
        (if (JR/eq (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_getComponentCount_0) 1)
            (do
            (vreset! l_component (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_getComponent_1 0))
            (if (some? @l_component)
                (do
                (JR/invoke @l_component :jm_repaint_0)))))))

    
(defn jm_changeZoom_1 [this p_factor]
  (let [ l_factor (volatile! p_factor) l_size (volatile! nil) l_canvasJPanel (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke (JR/fget this :canvasJPanelList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_canvasJPanel (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 @l_index))
            (JR/invoke (JR/invoke @l_canvasJPanel :jm_getGrid_0) :jm_setZoom_1 (int (JR/unchecked-add (JR/invoke (JR/invoke @l_canvasJPanel :jm_getGrid_0) :jm_getZoom_0) @l_factor)))))))
(JR/signature 'WorkAreaJPanel :jm_changeZoom_1 "I" 'jm_changeZoom_1)

    
(defn jm_getCurrentFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 (JR/fget this :selectedFrame))))

    
(defn jm_initDuplicate_1 [this p_newCanvasJPanel]
  (let [ l_newCanvasJPanel (volatile! p_newCanvasJPanel)]
        (if (some? @l_newCanvasJPanel)
            (do
            (JR/invoke (JR/fget this :canvasJPanelList) :jm_add_1 @l_newCanvasJPanel)
            (JR/invoke this :jm_select_1 (int (JR/unchecked-subtract (JR/invoke (JR/fget this :canvasJPanelList) :jm_size_0) 1)))))))
(JR/signature 'WorkAreaJPanel :jm_initDuplicate_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/CanvasJPanel;" 'jm_initDuplicate_1)

    
(defn jm_duplicate_1_oLjavax_swing_tree_MutableTreeNode_ [this p_treeNode]
  (let [ l_treeNode (volatile! p_treeNode) l_canvasJPanelHashMap (volatile! nil) l_frameInteger (volatile! nil) l_canvasJPanel (volatile! nil)]
        (vreset! l_canvasJPanelHashMap (JR/invoke this :jm_getCanvasHashMap_0))
        (if (JR/invoke @l_canvasJPanelHashMap :jm_containsKey_1 @l_treeNode)
            (do
            (vreset! l_frameInteger (JR/invoke @l_canvasJPanelHashMap :jm_get_1 @l_treeNode))
            (vreset! l_canvasJPanel (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 (JR/invoke @l_frameInteger :jm_intValue_0)))
            (JR/invoke this :jm_initDuplicate_1 (JR/invoke @l_canvasJPanel :jm_duplicate_0))))))
(JR/signature 'WorkAreaJPanel :jm_duplicate_1 "Ljavax/swing/tree/MutableTreeNode;" 'jm_duplicate_1_oLjavax_swing_tree_MutableTreeNode_)

(declare jm_duplicate_1_oLjavax_swing_tree_MutableTreeNode_ jm_duplicate_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_)
(defn jm_duplicate_1 [& jargs]
  (JR/overload "jm_duplicate_1" [["Ljavax/swing/tree/MutableTreeNode;" jm_duplicate_1_oLjavax_swing_tree_MutableTreeNode_]["Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" jm_duplicate_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_]] (rest jargs) jargs))

    
(defn jm_autoRotate_2 [this p_increments p_totalAngle]
  (let [ l_increments (volatile! p_increments) l_totalAngle (volatile! p_totalAngle) l_incrementAngle (volatile! nil) l_canvasJPanel (volatile! nil) l_newCanvasJPanel (volatile! nil) l_index (volatile! nil)]
        (vreset! l_incrementAngle (JR/idiv @l_totalAngle @l_increments))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index @l_increments) (do (JR/vinc l_index 1 :int false))
            (vreset! l_canvasJPanel (JR/invoke this :jm_getCurrentFrame_0))
            (vreset! l_newCanvasJPanel (JR/invoke @l_canvasJPanel :jm_duplicate_0))
            (JR/invoke @l_newCanvasJPanel :jm_setAngle_1 (JR/imul @l_incrementAngle @l_index))
            (JR/invoke this :jm_initDuplicate_1 @l_newCanvasJPanel)))))
(JR/signature 'WorkAreaJPanel :jm_autoRotate_2 "II" 'jm_autoRotate_2)

    
(defn jm_explodeAll_0 [this]
  (let [ l_canvasJPanel (volatile! nil)]
        (vreset! l_canvasJPanel (JR/invoke this :jm_getCurrentFrame_0))
        (JR/invoke @l_canvasJPanel :jm_explodeAll_0)))

    
(defn jm_autoExplode_2 [this p_numberOfFrames p_explodeType]
  (let [ l_numberOfFrames (volatile! p_numberOfFrames) l_explodeType (volatile! p_explodeType) l_canvasJPanel (volatile! nil) l_newCanvasJPanel (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index @l_numberOfFrames) (do (JR/vinc l_index 1 :int false))
            (vreset! l_canvasJPanel (JR/invoke this :jm_getCurrentFrame_0))
            (vreset! l_newCanvasJPanel (JR/invoke @l_canvasJPanel :jm_duplicate_0))
            (JR/invoke @l_newCanvasJPanel :jm_explode_2 (int (JR/unchecked-add @l_index 1)) @l_explodeType)
            (JR/invoke this :jm_initDuplicate_1 @l_newCanvasJPanel)))))
(JR/signature 'WorkAreaJPanel :jm_autoExplode_2 "II" 'jm_autoExplode_2)

    
(defn jm_autoMirror_0 [this]
  (let [ l_canvasJPanel (volatile! nil) l_newCanvasJPanel (volatile! nil)]
        (vreset! l_canvasJPanel (JR/invoke this :jm_getCurrentFrame_0))
        (vreset! l_newCanvasJPanel (JR/invoke @l_canvasJPanel :jm_duplicate_0))
        (JR/invoke @l_newCanvasJPanel :jm_mirror_0)
        (JR/invoke this :jm_initDuplicate_1 @l_newCanvasJPanel)))

    
(defn jm_select_1_oI [this p_index]
  (JR/locking this (let [ l_index (volatile! p_index) l_canvasJPanel (volatile! nil)]
        (if (< @l_index (JR/invoke (JR/fget this :canvasJPanelList) :jm_size_0))
            (do
            (vreset! l_canvasJPanel (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 @l_index))
            (if (some? @l_canvasJPanel)
                (do
                (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_removeAll_0)
                (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_add_1 @l_canvasJPanel)
                (JR/fset this :selectedFrame @l_index)
                (JR/invoke @l_canvasJPanel :jm_changed_0)
                (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_repaint_0)
                (JR/invoke @l_canvasJPanel :jm_repaint_0))))))))
(JR/signature 'WorkAreaJPanel :jm_select_1 "I" 'jm_select_1_oI)

(declare jm_select_1_oI jm_select_1_oLjavax_swing_tree_MutableTreeNode_ jm_select_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_)
(defn jm_select_1 [& jargs]
  (JR/overload "jm_select_1" [["I" jm_select_1_oI]["Ljavax/swing/tree/MutableTreeNode;" jm_select_1_oLjavax_swing_tree_MutableTreeNode_]["Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" jm_select_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_]] (rest jargs) jargs))

    
(defn jm_select_1_oLjavax_swing_tree_MutableTreeNode_ [this p_treeNode]
  (let [ l_treeNode (volatile! p_treeNode) l_canvasJPanelHashMap (volatile! nil) l_frameInteger (volatile! nil)]
        (vreset! l_canvasJPanelHashMap (JR/invoke this :jm_getCanvasHashMap_0))
        (vreset! l_frameInteger (JR/invoke @l_canvasJPanelHashMap :jm_get_1 @l_treeNode))
        (if (some? @l_frameInteger)
            (do
            (JR/invoke this :jm_select_1 (JR/invoke @l_frameInteger :jm_intValue_0))))))
(JR/signature 'WorkAreaJPanel :jm_select_1 "Ljavax/swing/tree/MutableTreeNode;" 'jm_select_1_oLjavax_swing_tree_MutableTreeNode_)

    
(defn jm_getDocument_0 []
  (let [this nil]
        (WorkAreaJPanel/jstatic_document)))

    
(defn jm_toDocument_0 [this]
  (let [ l_workAreaNode (volatile! nil) l_nameNode (volatile! nil) l_nameTextNode (volatile! nil) l_framesNode (volatile! nil) l_size (volatile! nil) l_canvasJPanel (volatile! nil) l_index (volatile! nil)]
        (WorkAreaJPanel/jstatic_set_document (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_createDocument_0))
        (vreset! l_workAreaNode (JR/invoke (WorkAreaJPanel/jstatic_document) :jm_createElement_1 (JR/sget 'WorkAreaDom "WORKAREA")))
        (vreset! l_nameNode (JR/invoke (WorkAreaJPanel/jstatic_document) :jm_createElement_1 (JR/sget 'WorkAreaDom "NAME")))
        (vreset! l_nameTextNode (JR/invoke (WorkAreaJPanel/jstatic_document) :jm_createTextNode_1 (JR/fget this :name)))
        (JR/invoke @l_nameNode :jm_appendChild_1 @l_nameTextNode)
        (vreset! l_framesNode (JR/invoke (WorkAreaJPanel/jstatic_document) :jm_createElement_1 (JR/sget 'WorkAreaDom "FRAMES")))
        (vreset! l_size (JR/invoke (JR/fget this :canvasJPanelList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_canvasJPanel (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 @l_index))
            (JR/invoke @l_framesNode :jm_appendChild_1 (JR/invoke @l_canvasJPanel :jm_toDom_0))))
        (JR/invoke @l_workAreaNode :jm_appendChild_1 @l_nameNode)
        (JR/invoke @l_workAreaNode :jm_appendChild_1 @l_framesNode)
        (JR/invoke (WorkAreaJPanel/jstatic_document) :jm_appendChild_1 @l_workAreaNode)
        (WorkAreaJPanel/jstatic_document)))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :innerJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
        (JR/invoke (JR/fget this :innerJPanel) :jm_addKeyListener_1 (let [] (JR/anon java.awt.event.KeyAdapter this {
            :jm_keyTyped_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_innerJPanelKeyTyped_1 @l_evt)))
            :jm_keyPressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_innerJPanelKeyPressed_1 @l_evt)))
            :jm_keyReleased_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_innerJPanelKeyReleased_1 @l_evt)))} [])))
        (JR/invoke this :jm_add_1 (JR/fget this :innerJPanel))))

    
(defn jm_innerJPanelKeyReleased_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Key Pressed1")))
(JR/signature 'WorkAreaJPanel :jm_innerJPanelKeyReleased_1 "Ljava/awt/event/KeyEvent;" 'jm_innerJPanelKeyReleased_1)

    
(defn jm_innerJPanelKeyPressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Key Pressed2")))
(JR/signature 'WorkAreaJPanel :jm_innerJPanelKeyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_innerJPanelKeyPressed_1)

    
(defn jm_innerJPanelKeyTyped_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Key Pressed3")))
(JR/signature 'WorkAreaJPanel :jm_innerJPanelKeyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_innerJPanelKeyTyped_1)

    
(defn jm_keyPressed_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        (JR/invoke (JR/invoke this :jm_getCurrentFrame_0) :jm_keyPressed_1 @l_keyEvent)))
(JR/signature 'WorkAreaJPanel :jm_keyPressed_1 "Ljava/awt/event/KeyEvent;" 'jm_keyPressed_1)

    
(defn jm_keyReleased_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'WorkAreaJPanel :jm_keyReleased_1 "Ljava/awt/event/KeyEvent;" 'jm_keyReleased_1)

    
(defn jm_keyTyped_1 [this p_keyEvent]
  (let [ l_keyEvent (volatile! p_keyEvent)]
        nil))
(JR/signature 'WorkAreaJPanel :jm_keyTyped_1 "Ljava/awt/event/KeyEvent;" 'jm_keyTyped_1)

    
(defn jm_delete_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_canvasJPanelHashMap (volatile! nil) l_frameInt (volatile! nil)]
        (vreset! l_canvasJPanelHashMap (JR/invoke this :jm_getCanvasHashMap_0))
        (if (JR/invoke @l_canvasJPanelHashMap :jm_containsKey_1 (JR/invoke @l_evt :jm_getTreeNode_0))
            (do
            (JR/invoke (JR/fget this :canvasHolderJPanel) :jm_removeAll_0)
            (vreset! l_frameInt (JR/invoke @l_canvasJPanelHashMap :jm_get_1 (JR/invoke @l_evt :jm_getTreeNode_0)))
            (JR/remove-at (JR/fget this :canvasJPanelList) (int (JR/invoke @l_frameInt :jm_intValue_0)))
            (JR/invoke this :jm_select_1 (JR/invoke @l_frameInt :jm_intValue_0))))))
(JR/signature 'WorkAreaJPanel :jm_delete_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_delete_1)

    
(defn jm_duplicate_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_ [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_duplicate_1 (JR/invoke @l_evt :jm_getTreeNode_0))))
(JR/signature 'WorkAreaJPanel :jm_duplicate_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_duplicate_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_)

    
(defn jm_select_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_ [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_select_1 (JR/invoke @l_evt :jm_getTreeNode_0))
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Frame Selected")))
(JR/signature 'WorkAreaJPanel :jm_select_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_select_1_oLorg_allbinary_graphics_j2me_workarea_canvas_event_MyCanvasEvent_)

    
(defn jm_rotate_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_canvasJPanelHashMap (volatile! nil) l_treeNode (volatile! nil) l_frameInt (volatile! nil) l_canvasJPanel (volatile! nil)]
        (vreset! l_canvasJPanelHashMap (JR/invoke this :jm_getCanvasHashMap_0))
        (vreset! l_treeNode (JR/invoke @l_evt :jm_getTreeNode_0))
        (vreset! l_frameInt (JR/invoke @l_canvasJPanelHashMap :jm_get_1 (JR/invoke @l_evt :jm_getTreeNode_0)))
        (vreset! l_canvasJPanel (JR/invoke (JR/fget this :canvasJPanelList) :jm_get_1 (JR/invoke @l_frameInt :jm_intValue_0)))
        (if (some? @l_canvasJPanel)
            (do
            (JR/invoke @l_canvasJPanel :jm_addAngle_1 (JR/invoke @l_evt :jm_getAngle_0))
            (JR/invoke this :jm_select_1 (JR/invoke @l_frameInt :jm_intValue_0))))
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 "Canvas Rotated")))
(JR/signature 'WorkAreaJPanel :jm_rotate_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_rotate_1)

    
(defn jm_explode_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_explodeAll_0)))
(JR/signature 'WorkAreaJPanel :jm_explode_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_explode_1)

    
(defn jm_autoExplode_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_autoExplode_2 10 0)))
(JR/signature 'WorkAreaJPanel :jm_autoExplode_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_autoExplode_1)

    
(defn jm_center_0 [this]
  (let [ l_canvasJPanel (volatile! nil)]
        (vreset! l_canvasJPanel (JR/invoke this :jm_getCurrentFrame_0))
        (JR/invoke @l_canvasJPanel :jm_center_0)))

    
(defn jm_center_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_center_0)))
(JR/signature 'WorkAreaJPanel :jm_center_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/event/MyCanvasEvent;" 'jm_center_1)

    
(defn jm_run_0 [this]
  (let [ l_size (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/jwhile false false true
                (if (JR/invoke this :jm_isPlaying_0)
                    (do
                    (vreset! l_size (JR/invoke (JR/fget this :canvasJPanelList) :jm_size_0))
                    (do (vreset! l_index 0)
                        (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                        (if (not (JR/invoke this :jm_isPlaying_0))
                            (do
                            (JR/jbreak)))
                        (JR/invoke this :jm_select_1 @l_index)
                        (java.lang.Thread/sleep 100))))
                    (do
                    (java.lang.Thread/sleep 500)))
                (java.lang.Thread/sleep 250)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))



