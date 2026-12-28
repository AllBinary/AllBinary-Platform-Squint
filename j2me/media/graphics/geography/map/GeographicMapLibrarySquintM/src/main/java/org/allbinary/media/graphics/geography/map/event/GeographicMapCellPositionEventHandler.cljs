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
;; package org.allbinary.media.graphics.geography.map.event

(ns GeographicMapCellPositionEventHandler (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionEventHandler 'BasicEventHandler '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GeographicMapCellPositionEventHandler/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :list nil)
    (JR/fset this :list (BasicArrayListD/jnew_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GeographicMapCellPositionEventHandler/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    (BasicEventHandler/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GeographicMapCellPositionEventHandler)] (jinit_0 o) o))

    
(defn jm_addListener_1 [this p_miniMapLayer]
  (let [ l_miniMapLayer p_miniMapLayer]
        (if (not (JR/invoke (JR/fget this :list) :jm_contains_1 l_miniMapLayer))
            (do
            (JR/invoke (JR/fget this :list) :jm_add_1 l_miniMapLayer)))))
(JR/signature 'GeographicMapCellPositionEventHandler :jm_addListener_1 "Lorg/allbinary/game/layer/geographic/map/MiniMapLayer;" 'jm_addListener_1)

    
(defn jm_removeAllListeners_0 [this]
  (let []
        (JR/invoke (JR/fget this :list) :jm_clear_0)
        (JR/invoke-super 'BasicEventHandler this :jm_removeAllListeners_0)))

    
(defn jm_removeListener_1 [this p_eventListenerInterface]
  (let [ l_eventListenerInterface p_eventListenerInterface]
        (JR/invoke (JR/fget this :list) :jm_remove_1 l_eventListenerInterface)
        (JR/invoke-super 'BasicEventHandler this :jm_removeListener_1 l_eventListenerInterface)))
(JR/signature 'GeographicMapCellPositionEventHandler :jm_removeListener_1 "Lorg/allbinary/logic/util/event/EventListenerInterface;" 'jm_removeListener_1)

    
(defn jm_fireEvent_1 [this p_eventObject]
  (let [ l_eventObject p_eventObject l_miniMapLayer (volatile! nil) l_e (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (JR/invoke (JR/fget this :list) :jm_size_0))
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (try (do
                (vreset! l_miniMapLayer (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
                (JR/invoke @l_miniMapLayer :jm_onGeographicMapCellPositionEvent_1 l_eventObject))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :FIRE_EVENT) @l_e)) :else (throw jt)))))))
        (JR/invoke-super 'BasicEventHandler this :jm_fireEvent_1 l_eventObject)))
(JR/signature 'GeographicMapCellPositionEventHandler :jm_fireEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_fireEvent_1)

    
(defn jm_fireRemoveEvent_1 [this p_eventObject]
  (let [ l_eventObject p_eventObject l_list (volatile! nil) l_miniMapLayer (volatile! nil) l_e (volatile! nil) l_index (volatile! nil) l_eventListenerInterface (volatile! nil) l_geographicMapCellPositionEventListenerInterface (volatile! nil) l_size (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_list (JR/fget this :eventListenerInterfaceList))
            (do (vreset! l_index (JR/invoke (JR/fget this :list) :jm_size_0))
                (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
                (try (do
                    (vreset! l_miniMapLayer (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
                    (JR/invoke @l_miniMapLayer :jm_onRemoveGeographicMapCellPositionEvent_1 l_eventObject))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :FIRE_EVENT) @l_e)) :else (throw jt)))))))
            (vreset! l_eventListenerInterface nil)
            (vreset! l_geographicMapCellPositionEventListenerInterface nil)
            (vreset! l_size (JR/invoke @l_list :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (try (do
                    (vreset! l_eventListenerInterface (JR/invoke @l_list :jm_get_1 @l_index))
                    (vreset! l_geographicMapCellPositionEventListenerInterface @l_eventListenerInterface)
                    (JR/invoke @l_geographicMapCellPositionEventListenerInterface :jm_onRemoveGeographicMapCellPositionEvent_1 l_eventObject))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :FIRE_EVENT) @l_e)) :else (throw jt))))))))))
(JR/signature 'GeographicMapCellPositionEventHandler :jm_fireRemoveEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_fireRemoveEvent_1)

    
(defn jm_process_2 [this p_eventObject p_eventListenerInterface]
  (let [ l_eventObject p_eventObject l_eventListenerInterface p_eventListenerInterface l_geographicMapCellPositionEventListenerInterface (volatile! nil)]
        (vreset! l_geographicMapCellPositionEventListenerInterface l_eventListenerInterface)
        (JR/invoke @l_geographicMapCellPositionEventListenerInterface :jm_onGeographicMapCellPositionEvent_1 l_eventObject)))
(JR/signature 'GeographicMapCellPositionEventHandler :jm_process_2 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;Lorg/allbinary/logic/util/event/EventListenerInterface;" 'jm_process_2)



