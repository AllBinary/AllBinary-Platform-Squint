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
;; package org.allbinary.graphics.j2me.workarea.tools.event

(ns MyGraphicItemEvent (:require-macros [JR]))

(JR/register 'MyGraphicItemEvent 'java.util.EventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_source]
  (let [ l_source (volatile! p_source)]
        (JR/jsuper-init this 'java.util.EventObject [@l_source]) (jinitfields this))
  this)

(defn jnew_1 [p_source ]
  (let [o (JR/alloc 'MyGraphicItemEvent)] (jinit_1 o p_source) o))

    
(defn jm_getSource_0 [this]
  (let []
        (JR/invoke-super java.util.EventObject this :jm_getSource_0)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/invoke-super java.util.EventObject this :jm_toString_0)))

    
(defn jm_getCommand_0 [this]
  (let [ l_myEventSource (volatile! nil)]
        (vreset! l_myEventSource (JR/invoke this :jm_getSource_0))
        (JR/invoke @l_myEventSource :jm_getCommand_0)))

    
(defn jm_getTreeNode_0 [this]
  (let [ l_myEventSource (volatile! nil)]
        (vreset! l_myEventSource (JR/invoke this :jm_getSource_0))
        (JR/invoke @l_myEventSource :jm_getTreeNode_0)))

    
(defn jm_getAngle_0 [this]
  (let [ l_myEventSource (volatile! nil)]
        (vreset! l_myEventSource (JR/invoke this :jm_getSource_0))
        (JR/invoke @l_myEventSource :jm_getAngle_0)))



