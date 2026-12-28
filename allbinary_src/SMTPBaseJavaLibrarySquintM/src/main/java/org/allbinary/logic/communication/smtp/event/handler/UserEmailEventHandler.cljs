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
;; package org.allbinary.logic.communication.smtp.event.handler

(ns UserEmailEventHandler (:require-macros [JR]))

(JR/register 'UserEmailEventHandler nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :emailVector nil)
  (JR/fdefault this :emailInfo nil)
  (JR/fdefault this :userEmailEventNameData nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :emailVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEmailEventHandler)] (jinit_0 o) o))

    
(defn jm_receiveEmailInfo_2 [this p_userEmailEventNameData p_emailInfo]
  (let [ l_userEmailEventNameData p_userEmailEventNameData l_emailInfo p_emailInfo]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :userEmailEventNameData l_userEmailEventNameData)
            (JR/fset this :emailInfo l_emailInfo)
            (JR/invoke this :jm_fireEmailEvent_0))))
(JR/signature 'UserEmailEventHandler :jm_receiveEmailInfo_2 "Lorg/allbinary/logic/communication/smtp/event/UserEmailEventNameData;Lorg/allbinary/logic/communication/smtp/info/EmailInfo;" 'jm_receiveEmailInfo_2)

    
(defn jm_addListener_1_oLorg_allbinary_util_BasicArrayList_ [this p_vector]
  (let [ l_vector p_vector l_size (volatile! nil) l_userEmailEventListenerInterface (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_size (JR/invoke l_vector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_userEmailEventListenerInterface (JR/invoke l_vector :jm_get_1 @l_index))
                (JR/invoke this :jm_addListener_1 @l_userEmailEventListenerInterface))))))
(JR/signature 'UserEmailEventHandler :jm_addListener_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addListener_1_oLorg_allbinary_util_BasicArrayList_)

(declare jm_addListener_1_oLorg_allbinary_util_BasicArrayList_ jm_addListener_1_oLorg_allbinary_logic_communication_smtp_event_UserEmailEventListenerInterface_)
(defn jm_addListener_1 [& jargs]
  (JR/overload "jm_addListener_1" [["Lorg/allbinary/util/BasicArrayList;" jm_addListener_1_oLorg_allbinary_util_BasicArrayList_]["Lorg/allbinary/logic/communication/smtp/event/UserEmailEventListenerInterface;" jm_addListener_1_oLorg_allbinary_logic_communication_smtp_event_UserEmailEventListenerInterface_]] (rest jargs) jargs))

    
(defn jm_addListener_1_oLorg_allbinary_logic_communication_smtp_event_UserEmailEventListenerInterface_ [this p_emailEventListenerInterface]
  (let [ l_emailEventListenerInterface p_emailEventListenerInterface]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :emailVector) :jm_add_1 l_emailEventListenerInterface))))
(JR/signature 'UserEmailEventHandler :jm_addListener_1 "Lorg/allbinary/logic/communication/smtp/event/UserEmailEventListenerInterface;" 'jm_addListener_1_oLorg_allbinary_logic_communication_smtp_event_UserEmailEventListenerInterface_)

    
(defn jm_removeListener_1 [this p_emailEventListenerInterface]
  (let [ l_emailEventListenerInterface p_emailEventListenerInterface]
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :emailVector) :jm_remove_1 l_emailEventListenerInterface))))
(JR/signature 'UserEmailEventHandler :jm_removeListener_1 "Lorg/allbinary/logic/communication/smtp/event/UserEmailEventListenerInterface;" 'jm_removeListener_1)

    
(defn jm_fireEmailEvent_0 [this]
  (let [ l_emailEvent (volatile! nil) l_size (volatile! nil) l_emailEventListenerInterface (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_emailEvent (EmailEvent/jnew_4 this (JR/fget this :userEmailEventNameData) (JR/fget this :emailInfo) 0))
            (vreset! l_size (JR/invoke (JR/fget this :emailVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_emailEventListenerInterface (JR/invoke (JR/fget this :emailVector) :jm_get_1 @l_index))
                (JR/invoke @l_emailEventListenerInterface :jm_onEmailSendRequest_1 @l_emailEvent))))))



