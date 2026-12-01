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
;; package org.allbinary.logic.communication.smtp.configuration.user.event

(ns UserEmailEventsConfiguration (:require-macros [JR]))

(JR/register 'UserEmailEventsConfiguration nil '[UserEmailEventsConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :emailEventHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEmailEventsConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'UserEmailEventsConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :emailEventHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this " Constructor")))))

    
(defn jm_getEventConfigurationHashMap_0 [this]
  (let []
        (JR/fget this :emailEventHashMap)))

    
(defn jm_addUserEmailEventConfiguration_1 [this p_userEmailEventConfigurationInterface]
  (let [ l_userEmailEventConfigurationInterface (volatile! p_userEmailEventConfigurationInterface)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Adding: ") (JR/s (JR/invoke @l_userEmailEventConfigurationInterface :jm_log_0))) this "addUserEmailEventConfiguration")))
        (JR/invoke (JR/fget this :emailEventHashMap) :jm_put_2 (JR/invoke @l_userEmailEventConfigurationInterface :jm_getName_0) @l_userEmailEventConfigurationInterface)))
(JR/signature 'UserEmailEventsConfiguration :jm_addUserEmailEventConfiguration_1 "Lorg/allbinary/logic/communication/smtp/configuration/user/event/UserEmailEventConfigurationInterface;" 'jm_addUserEmailEventConfiguration_1)

    
(defn jm_getEventListener_3 [this p_abeClientInformation p_userEmailEventNameData p_userInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_userEmailEventNameData (volatile! p_userEmailEventNameData) l_userInterface (volatile! p_userInterface) l_userEmailEventConfigurationInterface (volatile! nil)]
        (vreset! l_userEmailEventConfigurationInterface (JR/invoke (JR/fget this :emailEventHashMap) :jm_get_1 (JR/to-string-of @l_userEmailEventNameData)))
        (JR/scall 'UserEmailEventListenerFactory :jm_getInstance_3 @l_abeClientInformation @l_userEmailEventConfigurationInterface @l_userInterface)))
(JR/signature 'UserEmailEventsConfiguration :jm_getEventListener_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/communication/smtp/event/UserEmailEventNameData;Lorg/allbinary/business/user/UserInterface;" 'jm_getEventListener_3)



