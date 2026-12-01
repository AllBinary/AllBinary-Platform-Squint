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
;; package org.allbinary.logic.communication.smtp.configuration.user

(ns UserEmailConfiguration (:require-macros [JR]))

(JR/register 'UserEmailConfiguration nil '[UserEmailConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :userEmailEventsConfigurationInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/invoke this :jm_setUserEmailEventsConfigurationInterface_1 (UserEmailEventsConfiguration/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEmailConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/invoke this :jm_setUserEmailEventsConfigurationInterface_1 (UserEmailEventsConfiguration/jnew_1 @l_hashMap)))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'UserEmailConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jm_getUserEmailEventsConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userEmailEventsConfigurationInterface)))

    
(defn jm_setUserEmailEventsConfigurationInterface_1 [this p_userEmailEventsConfigurationInterface]
  (let [ l_userEmailEventsConfigurationInterface (volatile! p_userEmailEventsConfigurationInterface)]
        (JR/fset this :userEmailEventsConfigurationInterface @l_userEmailEventsConfigurationInterface)))
(JR/signature 'UserEmailConfiguration :jm_setUserEmailEventsConfigurationInterface_1 "Lorg/allbinary/logic/communication/smtp/configuration/user/event/UserEmailEventsConfigurationInterface;" 'jm_setUserEmailEventsConfigurationInterface_1)



