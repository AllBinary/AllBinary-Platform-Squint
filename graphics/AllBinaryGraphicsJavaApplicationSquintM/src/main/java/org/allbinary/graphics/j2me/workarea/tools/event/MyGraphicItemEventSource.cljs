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

(ns MyGraphicItemEventSource (:require-macros [JR]))

(JR/register 'MyGraphicItemEventSource nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :command nil)
  (JR/fdefault this :treeNode nil)
  (JR/fdefault this :angle 0.0)
    (JR/fset this :angle 0.0)
  this)

    
(defn jinit_2 [this p_command p_treeNode]
  (let [ l_command (volatile! p_command) l_treeNode (volatile! p_treeNode)]
    nil (jinitfields this)
        (JR/fset this :command @l_command)
        (JR/fset this :treeNode @l_treeNode))
  this)

(defn jnew_2 [p_command p_treeNode ]
  (let [o (JR/alloc 'MyGraphicItemEventSource)] (jinit_2 o p_command p_treeNode) o))

    
(defn jinit_3 [this p_command p_angle p_treeNode]
  (let [ l_command (volatile! p_command) l_angle (volatile! p_angle) l_treeNode (volatile! p_treeNode)]
    nil (jinitfields this)
        (JR/fset this :command @l_command)
        (JR/fset this :treeNode @l_treeNode)
        (JR/invoke this :jm_setAngle_1 @l_angle))
  this)

(defn jnew_3 [p_command p_angle p_treeNode ]
  (let [o (JR/alloc 'MyGraphicItemEventSource)] (jinit_3 o p_command p_angle p_treeNode) o))

    
(defn jm_getCommand_0 [this]
  (let []
        (JR/fget this :command)))

    
(defn jm_getTreeNode_0 [this]
  (let []
        (JR/fget this :treeNode)))

    
(defn jm_getAngle_0 [this]
  (let []
        (JR/fget this :angle)))

    
(defn jm_setAngle_1 [this p_angle]
  (let [ l_angle (volatile! p_angle)]
        (JR/fset this :angle @l_angle)))
(JR/signature 'MyGraphicItemEventSource :jm_setAngle_1 "D" 'jm_setAngle_1)



