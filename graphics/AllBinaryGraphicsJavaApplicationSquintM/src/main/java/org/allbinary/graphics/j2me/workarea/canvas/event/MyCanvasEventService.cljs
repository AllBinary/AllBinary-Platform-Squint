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
;; package org.allbinary.graphics.j2me.workarea.canvas.event

(ns MyCanvasEventService (:require-macros [JR]))

(JR/register 'MyCanvasEventService nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_listenerList (atom nil))
(def jsv_DELETE (atom nil))
(def jsv_DUPLICATE (atom nil))
(def jsv_SELECT (atom nil))
(def jsv_ROTATE (atom nil))
(def jsv_EXPLODE (atom nil))
(def jsv_AUTOEXPLODE (atom nil))
(def jsv_CENTER (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_listenerList [] (JR/ensure-init jclinit-state jclinit) @jsv_listenerList)
(defn jstatic_set_listenerList [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_listenerList v))
(defn jstatic_DELETE [] (JR/ensure-init jclinit-state jclinit) @jsv_DELETE)
(defn jstatic_set_DELETE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DELETE v))
(defn jstatic_DUPLICATE [] (JR/ensure-init jclinit-state jclinit) @jsv_DUPLICATE)
(defn jstatic_set_DUPLICATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DUPLICATE v))
(defn jstatic_SELECT [] (JR/ensure-init jclinit-state jclinit) @jsv_SELECT)
(defn jstatic_set_SELECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SELECT v))
(defn jstatic_ROTATE [] (JR/ensure-init jclinit-state jclinit) @jsv_ROTATE)
(defn jstatic_set_ROTATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ROTATE v))
(defn jstatic_EXPLODE [] (JR/ensure-init jclinit-state jclinit) @jsv_EXPLODE)
(defn jstatic_set_EXPLODE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EXPLODE v))
(defn jstatic_AUTOEXPLODE [] (JR/ensure-init jclinit-state jclinit) @jsv_AUTOEXPLODE)
(defn jstatic_set_AUTOEXPLODE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_AUTOEXPLODE v))
(defn jstatic_CENTER [] (JR/ensure-init jclinit-state jclinit) @jsv_CENTER)
(defn jstatic_set_CENTER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CENTER v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_listenerList (JR/jvm-new javax.swing.event.EventListenerList))
    (reset! jsv_DELETE "delete")
    (reset! jsv_DUPLICATE "duplicate")
    (reset! jsv_SELECT "select")
    (reset! jsv_ROTATE "rotate")
    (reset! jsv_EXPLODE "explode")
    (reset! jsv_AUTOEXPLODE "autoExplode")
    (reset! jsv_CENTER "center")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MyCanvasEventService)] (jinit_0 o) o))

    
(defn jm_addListener_1 [p_listener]
  (let [this nil l_listener p_listener]
        (JR/locking (MyCanvasEventService/jstatic_CLASS_LOCK_OBJECT)
            (JR/invoke (MyCanvasEventService/jstatic_listenerList) :jm_add_2 (JR/class-name l_listener) l_listener))))

    
(defn jm_removeListener_1 [p_listener]
  (let [this nil l_listener p_listener]
        (JR/locking (MyCanvasEventService/jstatic_CLASS_LOCK_OBJECT)
            (JR/invoke (MyCanvasEventService/jstatic_listenerList) :jm_remove_2 (JR/class-name l_listener) l_listener))))

    
(defn jm_fire_1 [p_evt]
  (let [this nil l_evt p_evt l_listeners (volatile! nil) l_i (volatile! nil)]
        (JR/locking (MyCanvasEventService/jstatic_CLASS_LOCK_OBJECT)
            (vreset! l_listeners (JR/invoke (MyCanvasEventService/jstatic_listenerList) :jm_getListenerList_0))
            (do (vreset! l_i 0)
                (JR/jfor false false (< @l_i (JR/alen @l_listeners)) (do (vreset! l_i (int (JR/unchecked-add @l_i 2))))
                (if (JR/eq (JR/aget* @l_listeners @l_i) (JR/class-name (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1)))))
                    (do
                    (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_DELETE)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_delete_1 l_evt))
                        (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_DUPLICATE)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_duplicate_1 l_evt))
                        (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_SELECT)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_select_1 l_evt))
                        (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_ROTATE)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_rotate_1 l_evt))
                        (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_EXPLODE)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_explode_1 l_evt))
                        (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_AUTOEXPLODE)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_autoExplode_1 l_evt))
                        (if (== (JR/invoke (JR/invoke l_evt :jm_getCommand_0) :jm_compareTo_1 (MyCanvasEventService/jstatic_CENTER)) 0)
                        (do
                        (JR/invoke (JR/aget* @l_listeners (int (JR/unchecked-add @l_i 1))) :jm_center_1 l_evt))))))))))))))))



