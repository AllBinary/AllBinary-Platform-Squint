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

(ns WorkAreaJTreeJPanel (:require-macros [JR]))

(JR/register 'WorkAreaJTreeJPanel 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :rootTreeNode nil)
  (JR/fdefault this :workAreaJTree nil)
  (JR/fdefault this :highlightedBasicArrayList nil)
  (JR/fdefault this :copyJMenuItem nil)
  (JR/fdefault this :deleteJMenuItem nil)
  (JR/fdefault this :itemJPopupMenu nil)
  (JR/fdefault this :itemJScrollPane1 nil)
  (JR/fdefault this :rotateJMenuItem nil)
  (JR/fdefault this :workAreaPropertiesJPanel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_workAreaName]
  (let [ l_workAreaName (volatile! p_workAreaName)]
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :rootTreeNode (JR/jvm-new javax.swing.tree.DefaultMutableTreeNode @l_workAreaName))
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_removeAll_0)
        (JR/invoke this :jm_updateTree_0)
        (JR/fset this :highlightedBasicArrayList (BasicArrayListD/jnew_0)))
  this)

(defn jnew_1 [p_workAreaName ]
  (let [o (JR/alloc 'WorkAreaJTreeJPanel)] (jinit_1 o p_workAreaName) o))

    
(defn jm_add_1 [this p_treeNode]
  (let [ l_treeNode (volatile! p_treeNode)]
        (JR/invoke (JR/fget this :rootTreeNode) :jm_add_1 @l_treeNode)))
(JR/signature 'WorkAreaJTreeJPanel :jm_add_1 "Ljavax/swing/tree/MutableTreeNode;" 'jm_add_1)

    
(defn jm_updateTree_0 [this]
  (let []
        (JR/fset this :workAreaJTree (JR/jvm-new javax.swing.JTree (JR/fget this :rootTreeNode)))
        (JR/invoke (JR/fget this :workAreaJTree) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_workAreaJTreeMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_removeAll_0)
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_add_1 (JR/fget this :workAreaJTree))))

    
(defn jm_getNode_1_oALjavax_swing_tree_TreePath_ [this p_treePathArray]
  (let [ l_treePathArray (volatile! p_treePathArray) l_basicArrayList (volatile! nil) l_index (volatile! nil)]
        (vreset! l_basicArrayList (BasicArrayListD/jnew_0))
        (if (some? @l_treePathArray)
            (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_treePathArray)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_basicArrayList :jm_add_1 (JR/invoke this :jm_getNode_1 (JR/aget* @l_treePathArray @l_index)))))))
        @l_basicArrayList))
(JR/signature 'WorkAreaJTreeJPanel :jm_getNode_1 "[Ljavax/swing/tree/TreePath;" 'jm_getNode_1_oALjavax_swing_tree_TreePath_)

(declare jm_getNode_1_oALjavax_swing_tree_TreePath_ jm_getNode_1_oLjavax_swing_tree_TreePath_)
(defn jm_getNode_1 [& jargs]
  (JR/overload "jm_getNode_1" [["[Ljavax/swing/tree/TreePath;" jm_getNode_1_oALjavax_swing_tree_TreePath_]["Ljavax/swing/tree/TreePath;" jm_getNode_1_oLjavax_swing_tree_TreePath_]] (rest jargs) jargs))

    
(defn jm_getNode_1_oLjavax_swing_tree_TreePath_ [this p_treePath]
  (let [ l_treePath (volatile! p_treePath) l_obj (volatile! nil) l_node (volatile! nil)](JR/method
        (if (some? @l_treePath)
            (do
            (vreset! l_obj (JR/invoke @l_treePath :jm_getPath_0))
            (if (some? @l_obj)
                (do
                (vreset! l_node (JR/aget* @l_obj (int (JR/unchecked-subtract (JR/alen @l_obj) 1))))
                (JR/jreturn @l_node)))))
        nil)))
(JR/signature 'WorkAreaJTreeJPanel :jm_getNode_1 "Ljavax/swing/tree/TreePath;" 'jm_getNode_1_oLjavax_swing_tree_TreePath_)

    
(defn jm_deselectAll_0 [this]
  (let [ l_size (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke (JR/fget this :highlightedBasicArrayList) :jm_size_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "size: ") (JR/s @l_size)) this "deselectAll")
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke (JR/fget this :highlightedBasicArrayList) :jm_get_1 @l_index))
            (JR/scall 'MyGraphicItemEventService :jm_fire_1 (MyGraphicItemEvent/jnew_1 (MyGraphicItemEventSource/jnew_2 (JR/sget 'MyGraphicItemEventService "DESELECT") @l_node)))))
        (JR/invoke (JR/fget this :highlightedBasicArrayList) :jm_clear_0)))

    
(defn jm_selectGraphicItem_1 [this p_node]
  (let [ l_node (volatile! p_node)]
        (JR/invoke (JR/fget this :highlightedBasicArrayList) :jm_add_1 @l_node)
        (JR/scall 'MyGraphicItemEventService :jm_fire_1 (MyGraphicItemEvent/jnew_1 (MyGraphicItemEventSource/jnew_2 (JR/sget 'MyGraphicItemEventService "SELECT") @l_node)))))
(JR/signature 'WorkAreaJTreeJPanel :jm_selectGraphicItem_1 "Ljavax/swing/tree/DefaultMutableTreeNode;" 'jm_selectGraphicItem_1)

    
(defn jm_removeGraphicItem_1 [this p_node]
  (let [ l_node (volatile! p_node)]
        (JR/scall 'MyGraphicItemEventService :jm_fire_1 (MyGraphicItemEvent/jnew_1 (MyGraphicItemEventSource/jnew_2 (JR/sget 'MyGraphicItemEventService "DELETE") @l_node)))))
(JR/signature 'WorkAreaJTreeJPanel :jm_removeGraphicItem_1 "Ljavax/swing/tree/DefaultMutableTreeNode;" 'jm_removeGraphicItem_1)

    
(defn jm_removeCanvas_1 [this p_node]
  (let [ l_node (volatile! p_node)]
        (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_2 (JR/sget 'MyCanvasEventService "DELETE") @l_node)))))
(JR/signature 'WorkAreaJTreeJPanel :jm_removeCanvas_1 "Ljavax/swing/tree/DefaultMutableTreeNode;" 'jm_removeCanvas_1)

    
(defn jm_remove_1 [this p_treePath]
  (let [ l_treePath (volatile! p_treePath) l_node (volatile! nil) l_parent (volatile! nil)]
        (vreset! l_node (JR/invoke this :jm_getNode_1 @l_treePath))
        (if (some? @l_node)
            (do
            (if (JR/instance-of (JR/invoke @l_node :jm_getUserObject_0) 'CanvasTreeLabel)
                (do
                (JR/invoke this :jm_removeCanvas_1 @l_node))
                (do
                (JR/invoke this :jm_removeGraphicItem_1 @l_node)))))
        (vreset! l_parent (JR/invoke @l_node :jm_getParent_0))
        (JR/invoke @l_parent :jm_remove_1 @l_node)))
(JR/signature 'WorkAreaJTreeJPanel :jm_remove_1 "Ljavax/swing/tree/TreePath;" 'jm_remove_1)

    
(defn jm_copy_0 [this]
  (let [ l_treePath (volatile! nil)]
        (vreset! l_treePath (JR/invoke (JR/fget this :workAreaJTree) :jm_getSelectionPath_0))
        (JR/invoke this :jm_copy_1 @l_treePath)
        (JR/invoke this :jm_updateTree_0)
        (JR/invoke this :jm_expand_0)
        (JR/invoke this :jm_repaint_0)))

    
(defn jm_copy_1 [this p_treePath]
  (let [ l_treePath (volatile! p_treePath) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke this :jm_getNode_1 @l_treePath))
        (if (some? @l_node)
            (do
            (if (JR/instance-of (JR/invoke @l_node :jm_getUserObject_0) 'CanvasTreeLabel)
                (do
                (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_2 (JR/sget 'MyCanvasEventService "DUPLICATE") @l_node))))
                (do
                (JR/scall 'MyGraphicItemEventService :jm_fire_1 (MyGraphicItemEvent/jnew_1 (MyGraphicItemEventSource/jnew_2 (JR/sget 'MyGraphicItemEventService "DUPLICATE") @l_node)))))))))
(JR/signature 'WorkAreaJTreeJPanel :jm_copy_1 "Ljavax/swing/tree/TreePath;" 'jm_copy_1)

    
(defn jm_rotate_2 [this p_treePath p_angle]
  (let [ l_treePath (volatile! p_treePath) l_angle (volatile! p_angle) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke this :jm_getNode_1 @l_treePath))
        (if (some? @l_node)
            (do
            (if (JR/instance-of (JR/invoke @l_node :jm_getUserObject_0) 'CanvasTreeLabel)
                (do
                (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_3 (JR/sget 'MyCanvasEventService "ROTATE") @l_angle @l_node))))
                (do
                (JR/scall 'MyGraphicItemEventService :jm_fire_1 (MyGraphicItemEvent/jnew_1 (MyGraphicItemEventSource/jnew_3 (JR/sget 'MyGraphicItemEventService "ROTATE") @l_angle @l_node)))))))))
(JR/signature 'WorkAreaJTreeJPanel :jm_rotate_2 "Ljavax/swing/tree/TreePath;D" 'jm_rotate_2)

    
(defn jm_getRootTreeNode_0 [this]
  (let []
        (JR/fget this :rootTreeNode)))

    
(defn jm_expand_0 [this]
  (let []
        (JR/invoke (JR/fget this :workAreaJTree) :jm_expandRow_1 0)
        (JR/invoke (JR/fget this :workAreaJTree) :jm_expandRow_1 1)))

    
(defn jm_expand_1 [this p_treePath]
  (let [ l_treePath (volatile! p_treePath)]
        (JR/invoke (JR/fget this :workAreaJTree) :jm_expandPath_1 @l_treePath)))
(JR/signature 'WorkAreaJTreeJPanel :jm_expand_1 "Ljavax/swing/tree/TreePath;" 'jm_expand_1)

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :itemJPopupMenu (JR/jvm-new javax.swing.JPopupMenu))
        (JR/fset this :deleteJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :copyJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :rotateJMenuItem (JR/jvm-new javax.swing.JMenuItem))
        (JR/fset this :itemJScrollPane1 (JR/jvm-new javax.swing.JScrollPane))
        (JR/fset this :workAreaPropertiesJPanel (JR/jvm-new javax.swing.JPanel))
        (JR/invoke (JR/fget this :itemJPopupMenu) :jm_addPopupMenuListener_1 (let [] (JR/anon javax.swing.event.PopupMenuListener this {
            :jm_popupMenuCanceled_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                nil))
            :jm_popupMenuWillBecomeInvisible_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_itemJPopupMenuPopupMenuWillBecomeInvisible_1 @l_evt)))
            :jm_popupMenuWillBecomeVisible_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_itemJPopupMenuPopupMenuWillBecomeVisible_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :deleteJMenuItem) :jm_setText_1 "Delete")
        (JR/invoke (JR/fget this :deleteJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_deleteJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :itemJPopupMenu) :jm_add_1 (JR/fget this :deleteJMenuItem))
        (JR/invoke (JR/fget this :copyJMenuItem) :jm_setText_1 "Copy")
        (JR/invoke (JR/fget this :copyJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_copyJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :itemJPopupMenu) :jm_add_1 (JR/fget this :copyJMenuItem))
        (JR/invoke (JR/fget this :rotateJMenuItem) :jm_setText_1 "Rotate 45*")
        (JR/invoke (JR/fget this :rotateJMenuItem) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_rotateJMenuItemMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :itemJPopupMenu) :jm_add_1 (JR/fget this :rotateJMenuItem))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 1))
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_addMouseListener_1 (let [] (JR/anon java.awt.event.MouseAdapter this {
            :jm_mousePressed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_workAreaPropertiesJPanelMousePressed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :workAreaPropertiesJPanel) :jm_setLayout_1 (JR/jvm-new java.awt.GridLayout 1 0))
        (JR/invoke (JR/fget this :itemJScrollPane1) :jm_setViewportView_1 (JR/fget this :workAreaPropertiesJPanel))
        (JR/invoke this :jm_add_1 (JR/fget this :itemJScrollPane1))))

    
(defn jm_rotateJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_treePath (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_treePath (JR/invoke (JR/fget this :workAreaJTree) :jm_getSelectionPath_0))
            (JR/invoke this :jm_rotate_2 @l_treePath 45)
            (JR/invoke this :jm_updateTree_0)
            (JR/invoke this :jm_expand_0)
            (JR/invoke this :jm_repaint_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "rotateJMenuItemMousePressed" @l_e)) :else (throw jt)))))))
(JR/signature 'WorkAreaJTreeJPanel :jm_rotateJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_rotateJMenuItemMousePressed_1)

    
(defn jm_workAreaJTreeMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_selectedTreePathArray (volatile! nil) l_list (volatile! nil) l_defaultMutableTreeNode (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_selectedTreePathArray (JR/invoke (JR/fget this :workAreaJTree) :jm_getSelectionPaths_0))
            (vreset! l_list (JR/invoke this :jm_getNode_1 @l_selectedTreePathArray))
            (if (> (JR/invoke @l_list :jm_size_0) 0)
                (do
                (if (JR/eq (bit-and (JR/invoke @l_evt :jm_getModifiers_0) (JR/fget @l_evt :BUTTON3_MASK)) (JR/fget @l_evt :BUTTON3_MASK))
                    (do
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/alen @l_selectedTreePathArray)) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_defaultMutableTreeNode (JR/invoke @l_list :jm_get_1 @l_index))
                        (if (JR/instance-of (JR/invoke @l_defaultMutableTreeNode :jm_getUserObject_0) 'CanvasTreeLabel)
                            (do
                            (JR/invoke (JR/fget this :itemJPopupMenu) :jm_show_3 this (JR/invoke @l_evt :jm_getX_0) (JR/invoke @l_evt :jm_getY_0)))
                            (do
                            (JR/invoke (JR/fget this :itemJPopupMenu) :jm_show_3 this (JR/invoke @l_evt :jm_getX_0) (JR/invoke @l_evt :jm_getY_0))))))))
                (if (JR/eq (bit-and (JR/invoke @l_evt :jm_getModifiers_0) (JR/fget @l_evt :BUTTON1_MASK)) (JR/fget @l_evt :BUTTON1_MASK))
                    (do
                    (JR/invoke this :jm_deselectAll_0)
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/alen @l_selectedTreePathArray)) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_defaultMutableTreeNode (JR/invoke @l_list :jm_get_1 @l_index))
                        (if (JR/instance-of (JR/invoke @l_defaultMutableTreeNode :jm_getUserObject_0) 'CanvasTreeLabel)
                            (do
                            (JR/scall 'MyCanvasEventService :jm_fire_1 (MyCanvasEvent/jnew_1 (MyCanvasEventSource/jnew_2 (JR/sget 'MyCanvasEventService "SELECT") @l_defaultMutableTreeNode))))
                            (do
                            (JR/invoke this :jm_selectGraphicItem_1 @l_defaultMutableTreeNode))))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "workAreaJTreeMousePressed" @l_e)) :else (throw jt)))))))
(JR/signature 'WorkAreaJTreeJPanel :jm_workAreaJTreeMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_workAreaJTreeMousePressed_1)

    
(defn jm_itemJPopupMenuPopupMenuWillBecomeInvisible_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'WorkAreaJTreeJPanel :jm_itemJPopupMenuPopupMenuWillBecomeInvisible_1 "Ljavax/swing/event/PopupMenuEvent;" 'jm_itemJPopupMenuPopupMenuWillBecomeInvisible_1)

    
(defn jm_itemJPopupMenuPopupMenuWillBecomeVisible_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'WorkAreaJTreeJPanel :jm_itemJPopupMenuPopupMenuWillBecomeVisible_1 "Ljavax/swing/event/PopupMenuEvent;" 'jm_itemJPopupMenuPopupMenuWillBecomeVisible_1)

    
(defn jm_copyJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_e (volatile! nil)]
        (try (do
            (JR/invoke this :jm_copy_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "copyJMenuItemMousePressed" @l_e)) :else (throw jt)))))))
(JR/signature 'WorkAreaJTreeJPanel :jm_copyJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_copyJMenuItemMousePressed_1)

    
(defn jm_deleteJMenuItemMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt) l_selectedTreePathArray (volatile! nil) l_treePath (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_selectedTreePathArray (JR/invoke (JR/fget this :workAreaJTree) :jm_getSelectionPaths_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_selectedTreePathArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_treePath (JR/aget* @l_selectedTreePathArray @l_index))
                (JR/invoke this :jm_remove_1 @l_treePath)
                (JR/invoke this :jm_updateTree_0)
                (JR/invoke this :jm_expand_0)
                (JR/invoke this :jm_repaint_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "deleteJMenuItemMousePressed" @l_e)) :else (throw jt)))))))
(JR/signature 'WorkAreaJTreeJPanel :jm_deleteJMenuItemMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_deleteJMenuItemMousePressed_1)

    
(defn jm_workAreaPropertiesJPanelMousePressed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'WorkAreaJTreeJPanel :jm_workAreaPropertiesJPanelMousePressed_1 "Ljava/awt/event/MouseEvent;" 'jm_workAreaPropertiesJPanelMousePressed_1)



