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

(ns EmailEventHandlerUtil (:require-macros [JR]))

(JR/register 'EmailEventHandlerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (EmailEventHandlerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (EmailEventHandlerUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'EmailEventHandlerUtil)] (jinit_0 o) o))

    
(defn jm_getEventHandler_3 [this p_abeClientInformation p_userEmailEventNameData p_userVector]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_userEmailEventNameData (volatile! p_userEmailEventNameData) l_userVector (volatile! p_userVector) l_stringBuffer (volatile! nil) l_userEmailEventHandler (volatile! nil) l_size (volatile! nil) l_userInterface (volatile! nil) l_vector (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Returning UserEmailEventHandler for ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_userVector :jm_size_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " users.")
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "getEventHandler")))
        (vreset! l_userEmailEventHandler (UserEmailEventHandler/jnew_0))
        (JR/invoke @l_userEmailEventHandler :jm_addListener_1 (LogUserEmailEventListenerModule/jnew_0))
        (vreset! l_size (JR/invoke @l_userVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_userInterface (JR/invoke @l_userVector :jm_get_1 @l_index))
            (vreset! l_vector (EmailEventHandlerUtil/jm_getUserEmailEventListenerVector_3 @l_abeClientInformation @l_userEmailEventNameData @l_userInterface))
            (JR/invoke @l_userEmailEventHandler :jm_addListener_1 @l_vector)))
        @l_userEmailEventHandler))
(JR/signature 'EmailEventHandlerUtil :jm_getEventHandler_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/communication/smtp/event/UserEmailEventNameData;Lorg/allbinary/util/BasicArrayList;" 'jm_getEventHandler_3)

    
(defn jm_getUserEmailEventListenerVector_3 [p_abeClientInformation p_userEmailEventNameData p_userInterface]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_userEmailEventNameData (volatile! p_userEmailEventNameData) l_userInterface (volatile! p_userInterface) l_userConfigurationInterface (volatile! nil) l_userEmailConfigurationInterface (volatile! nil) l_userEmailEventsConfigurationInterface (volatile! nil) l_userEmailEventListenerInterface (volatile! nil) l_vector (volatile! nil)]
        (vreset! l_userConfigurationInterface (JR/invoke @l_userInterface :jm_getUserConfigurationInterface_0))
        (vreset! l_userEmailConfigurationInterface (JR/invoke @l_userConfigurationInterface :jm_getUserEmailConfigurationInterface_0))
        (vreset! l_userEmailEventsConfigurationInterface (JR/invoke @l_userEmailConfigurationInterface :jm_getUserEmailEventsConfigurationInterface_0))
        (vreset! l_userEmailEventListenerInterface (JR/invoke @l_userEmailEventsConfigurationInterface :jm_getEventListener_3 @l_abeClientInformation @l_userEmailEventNameData @l_userInterface))
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 @l_userEmailEventListenerInterface)
        @l_vector))



