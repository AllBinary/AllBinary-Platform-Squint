;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.layer

(ns RTSLayer2SelectedLogHelper (:require-macros [JR]))

(JR/register 'RTSLayer2SelectedLogHelper 'RTSLayer2LogHelper '[])

(def jsv_instanceC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instanceC [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceC)
(defn jstatic_set_instanceC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instanceC (RTSLayer2SelectedLogHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :TRACK_TO_FIRE_OR_MOVE nil)
  (JR/fdefault this :BUILDING_CHASE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :TRACK_TO_FIRE_OR_MOVE "trackTo:fireOrMove")
    (JR/fset this :BUILDING_CHASE "buildingChase")
  this)

(defn jinit_0 [this]
  (RTSLayer2LogHelper/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayer2SelectedLogHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSLayer2SelectedLogHelper/jstatic_instanceC)))

    
(defn jm_steeringUp_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " steering - Up")) this (JR/fget this :TRACK_TO_FIRE_OR_MOVE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_steeringUp_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_steeringUp_1)

    
(defn jm_steeringFireOrStop_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " steering - Fire/All Stop")) this (JR/fget this :TRACK_TO_FIRE_OR_MOVE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_steeringFireOrStop_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_steeringFireOrStop_1)

    
(defn jm_buildingAbove_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " Building Above")) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingAbove_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_buildingAbove_1)

    
(defn jm_buildingChaseLeft_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " steering - Going Left: ") :jm_appendint_1 @l_angle)) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingChaseLeft_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_buildingChaseLeft_2)

    
(defn jm_buildingChaseRight_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " steering - Going Right: ") :jm_appendint_1 @l_angle)) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingChaseRight_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_buildingChaseRight_2)

    
(defn jm_buildingDown_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " Building Below")) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingDown_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_buildingDown_1)

    
(defn jm_buildingChaseDown_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " steering - Going Down: ") :jm_appendint_1 @l_angle)) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingChaseDown_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_buildingChaseDown_2)

    
(defn jm_buildingChaseUp_2 [this p_pathFindingLayerInterface p_angle]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface) l_angle (volatile! p_angle)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " steering - Going Up: ") :jm_appendint_1 @l_angle)) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingChaseUp_2 "Lorg/allbinary/game/layer/PathFindingLayerInterface;I" 'jm_buildingChaseUp_2)

    
(defn jm_buildingLeft_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " Building Left")) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingLeft_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_buildingLeft_1)

    
(defn jm_buildingRight_1 [this p_pathFindingLayerInterface]
  (let [ l_pathFindingLayerInterface (volatile! p_pathFindingLayerInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/invoke @l_pathFindingLayerInterface :jm_getName_0)) :jm_append_1 " Building Right")) this (JR/fget this :BUILDING_CHASE))))
(JR/signature 'RTSLayer2SelectedLogHelper :jm_buildingRight_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_buildingRight_1)



