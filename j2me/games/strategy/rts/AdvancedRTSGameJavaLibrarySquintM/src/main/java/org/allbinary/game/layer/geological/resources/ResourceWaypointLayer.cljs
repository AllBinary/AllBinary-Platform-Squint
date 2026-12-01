;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer.geological.resources

(ns ResourceWaypointLayer (:require-macros [JR]))

(JR/register 'ResourceWaypointLayer 'WaypointLayer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_10 [this p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y]
  (let [ l_remoteInfo (volatile! p_remoteInfo) l_parentLayer (volatile! p_parentLayer) l_groupInterface (volatile! p_groupInterface) l_rootName (volatile! p_rootName) l_name (volatile! p_name) l_animationInterfaceFactoryInterface (volatile! p_animationInterfaceFactoryInterface) l_proceduralAnimationInterfaceFactoryInterface (volatile! p_proceduralAnimationInterfaceFactoryInterface) l_rectangle (volatile! p_rectangle) l_x (volatile! p_x) l_y (volatile! p_y)]
        (WaypointLayer/jinit_10 this @l_remoteInfo @l_parentLayer @l_groupInterface @l_rootName @l_name @l_animationInterfaceFactoryInterface @l_proceduralAnimationInterfaceFactoryInterface @l_rectangle @l_x @l_y) (jinitfields this))
  this)

(defn jnew_10 [p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y ]
  (let [o (JR/alloc 'ResourceWaypointLayer)] (jinit_10 o p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y) o))

    
(defn jm_createHudPaintable_0 [this]
  (let [ l_rtsLayerHudPaintable (volatile! nil)]
        (vreset! l_rtsLayerHudPaintable (JR/scall 'GeologicalResourceInfoHudPaintableSingleton :jm_getInstance_0))
        (JR/invoke @l_rtsLayerHudPaintable :jm_setBasicColorP_1 (JR/invoke (JR/fget this :allBinaryGameLayerManagerP) :jm_getForegroundBasicColor_0))
        (JR/invoke @l_rtsLayerHudPaintable :jm_setRtsLayer_1 this)
        @l_rtsLayerHudPaintable))

    
(defn jm_getHudPaintable_0 [this]
  (let [ l_rtsLayerHudPaintable (volatile! nil)]
        (vreset! l_rtsLayerHudPaintable (JR/scall 'GeologicalResourceInfoHudPaintableSingleton :jm_getInstance_0))
        @l_rtsLayerHudPaintable))



