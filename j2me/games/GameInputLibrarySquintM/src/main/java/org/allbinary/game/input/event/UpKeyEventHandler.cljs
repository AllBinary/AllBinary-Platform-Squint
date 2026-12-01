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
;; package org.allbinary.game.input.event

(ns UpKeyEventHandler (:require-macros [JR]))

(JR/register 'UpKeyEventHandler 'UpKeyEventHandlerBase '[])

(def jsv_instance (atom nil))
(def jsv_instanceArray (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))
(defn jstatic_instanceArray [] (JR/ensure-init jclinit-state jclinit) @jsv_instanceArray)
(defn jstatic_set_instanceArray [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instanceArray v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (UpKeyEventHandler/jnew_0))
    (reset! jsv_instanceArray (JR/afrom "Object" 1 [(UpKeyEventHandlerBase/jnew_0) (UpKeyEventHandlerBase/jnew_0) (UpKeyEventHandlerBase/jnew_0) (UpKeyEventHandlerBase/jnew_0) (UpKeyEventHandlerBase/jnew_0) (UpKeyEventHandlerBase/jnew_0)]))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :playerInputIdFactory nil)
    (JR/fset this :playerInputIdFactory (JR/scall 'LocalPlayerInputIdFactory :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UpKeyEventHandler/jstatic_instance)))

    
(defn jm_getInstanceForDevice_1 [this p_deviceId]
  (let [ l_deviceId (volatile! p_deviceId) l_playerInputId (volatile! nil)]
        (vreset! l_playerInputId (JR/invoke (JR/fget this :playerInputIdFactory) :jm_getPlayerForDevice_1 @l_deviceId))
        (JR/aget* (UpKeyEventHandler/jstatic_instanceArray) @l_playerInputId)))
(JR/signature 'UpKeyEventHandler :jm_getInstanceForDevice_1 "I" 'jm_getInstanceForDevice_1)

    
(defn jm_getInstanceForPlayer_1 [this p_playerInputId]
  (let [ l_playerInputId (volatile! p_playerInputId)]
        (JR/aget* (UpKeyEventHandler/jstatic_instanceArray) @l_playerInputId)))
(JR/signature 'UpKeyEventHandler :jm_getInstanceForPlayer_1 "I" 'jm_getInstanceForPlayer_1)

    
(defn jinit_0 [this]
  (let []
    (UpKeyEventHandlerBase/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UpKeyEventHandler)] (jinit_0 o) o))

    
(defn jm_removeAllListeners_0 [this]
  (let [ l_index (volatile! nil)]
        (JR/invoke-super 'UpKeyEventHandlerBase this :jm_removeAllListeners_0)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (UpKeyEventHandler/jstatic_instanceArray)) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke (JR/aget* (UpKeyEventHandler/jstatic_instanceArray) @l_index) :jm_removeAllListeners_0)))))

    
(defn jm_removeListenerSingleThreaded_1 [this p_eventListenerInterface]
  (let [ l_eventListenerInterface (volatile! p_eventListenerInterface) l_index (volatile! nil)]
        (JR/invoke-super 'UpKeyEventHandlerBase this :jm_removeListenerSingleThreaded_1 @l_eventListenerInterface)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (UpKeyEventHandler/jstatic_instanceArray)) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke (JR/aget* (UpKeyEventHandler/jstatic_instanceArray) @l_index) :jm_removeListenerSingleThreaded_1 @l_eventListenerInterface)))))
(JR/signature 'UpKeyEventHandler :jm_removeListenerSingleThreaded_1 "Lorg/allbinary/logic/util/event/EventListenerInterface;" 'jm_removeListenerSingleThreaded_1)

    
(defn jm_removeListener_1 [this p_eventListenerInterface]
  (let [ l_eventListenerInterface (volatile! p_eventListenerInterface) l_index (volatile! nil)]
        (JR/invoke-super 'UpKeyEventHandlerBase this :jm_removeListener_1 @l_eventListenerInterface)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (UpKeyEventHandler/jstatic_instanceArray)) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (JR/invoke (JR/aget* (UpKeyEventHandler/jstatic_instanceArray) @l_index) :jm_removeListener_1 @l_eventListenerInterface)))))
(JR/signature 'UpKeyEventHandler :jm_removeListener_1 "Lorg/allbinary/logic/util/event/EventListenerInterface;" 'jm_removeListener_1)



