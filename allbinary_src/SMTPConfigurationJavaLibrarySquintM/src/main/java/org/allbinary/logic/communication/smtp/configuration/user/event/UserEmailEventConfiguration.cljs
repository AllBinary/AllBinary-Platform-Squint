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

(ns UserEmailEventConfiguration (:require-macros [JR]))

(JR/register 'UserEmailEventConfiguration nil '[UserEmailEventConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :eventListenerClassPath nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (JR/invoke this :jm_setEventListenerClassPath_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "New" this " Constructor"))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEmailEventConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'UserEmailEventConfigurationData "NAME")))
        (JR/invoke this :jm_setEventListenerClassPath_1 (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'UserEmailEventConfigurationData "LISTENER_CLASSPATH")))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Log: ") (JR/s (JR/invoke this :jm_log_0))) this " Constructor"))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'UserEmailEventConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'UserEmailEventConfiguration :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getEventListenerClassPath_0 [this]
  (let []
        (JR/fget this :eventListenerClassPath)))

    
(defn jm_setEventListenerClassPath_1 [this p_eventListenerClassPath]
  (let [ l_eventListenerClassPath (volatile! p_eventListenerClassPath)]
        (JR/fset this :eventListenerClassPath @l_eventListenerClassPath)))
(JR/signature 'UserEmailEventConfiguration :jm_setEventListenerClassPath_1 "Ljava/lang/String;" 'jm_setEventListenerClassPath_1)

    
(defn jm_log_0 [this]
  (let []
        (str (JR/s (str (JR/s (str (JR/s (str (JR/s "\nUser Email Event Log Info:") (JR/s "\nName: "))) (JR/s (JR/invoke this :jm_getName_0)))) (JR/s "\nEventListenerClassPath: "))) (JR/s (JR/invoke this :jm_getEventListenerClassPath_0)))))



