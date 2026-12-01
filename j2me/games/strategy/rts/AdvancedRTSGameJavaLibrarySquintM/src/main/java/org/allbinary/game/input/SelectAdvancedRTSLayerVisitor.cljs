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
;; package org.allbinary.game.input

(ns SelectAdvancedRTSLayerVisitor (:require-macros [JR]))

(JR/register 'SelectAdvancedRTSLayerVisitor 'Visitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :selectedRTSLayersPlayerGameInput nil)
  this)

    
(defn jinit_1 [this p_selectedRTSLayersPlayerGameInput]
  (let [ l_selectedRTSLayersPlayerGameInput (volatile! p_selectedRTSLayersPlayerGameInput)]
    (Visitor/jinit_0 this) (jinitfields this)
        (JR/fset this :selectedRTSLayersPlayerGameInput @l_selectedRTSLayersPlayerGameInput))
  this)

(defn jnew_1 [p_selectedRTSLayersPlayerGameInput ]
  (let [o (JR/alloc 'SelectAdvancedRTSLayerVisitor)] (jinit_1 o p_selectedRTSLayersPlayerGameInput) o))

    
(defn jm_visit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType) l_selectedLayer (volatile! nil) l_rtsGameLayer (volatile! nil) l_assignWaypointsUtil (volatile! nil) l_list (volatile! nil) l_currentRTSLayer (volatile! nil) l_unitLayer (volatile! nil) l_index (volatile! nil)]
        (vreset! l_selectedLayer @l_anyType)
        (if (and (not (JR/eq @l_selectedLayer (JR/scall 'CollidableDestroyableDamageableLayer :jm_getNullInstance_0))) (== (JR/invoke @l_selectedLayer :jm_getType_0) (JR/scall 'BuildingLayer :jm_getStaticType_0)))
            (do
            (vreset! l_rtsGameLayer @l_selectedLayer)
            (vreset! l_assignWaypointsUtil (JR/scall 'AssignWaypointsUtil :jm_getInstance_0))
            (vreset! l_list (JR/invoke (JR/fget this :selectedRTSLayersPlayerGameInput) :jm_getSelectedBasicArrayList_0))
            (vreset! l_currentRTSLayer nil)
            (vreset! l_unitLayer nil)
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (vreset! l_currentRTSLayer (JR/invoke @l_list :jm_get_1 @l_index))
                (if (== (JR/invoke @l_currentRTSLayer :jm_getType_0) (JR/scall 'UnitLayer :jm_getStaticType_0))
                    (do
                    (vreset! l_unitLayer @l_currentRTSLayer)
                    (JR/invoke @l_unitLayer :jm_setParentLayer_1 @l_rtsGameLayer)
                    (JR/invoke @l_assignWaypointsUtil :jm_set_2 @l_unitLayer @l_rtsGameLayer)))))))
        (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT)))
(JR/signature 'SelectAdvancedRTSLayerVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1)



