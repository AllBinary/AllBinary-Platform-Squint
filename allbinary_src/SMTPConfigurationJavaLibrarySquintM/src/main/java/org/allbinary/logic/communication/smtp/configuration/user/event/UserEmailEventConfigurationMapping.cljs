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

(ns UserEmailEventConfigurationMapping (:require-macros [JR]))

(JR/register 'UserEmailEventConfigurationMapping nil '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :userEmailEventConfigurationInterface nil)
  this)

    
(defn jinit_1 [this p_userEmailEventConfigurationInterface]
  (let [ l_userEmailEventConfigurationInterface (volatile! p_userEmailEventConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :userEmailEventConfigurationInterface @l_userEmailEventConfigurationInterface))
  this)

(defn jnew_1 [p_userEmailEventConfigurationInterface ]
  (let [o (JR/alloc 'UserEmailEventConfigurationMapping)] (jinit_1 o p_userEmailEventConfigurationInterface) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'UserEmailEventConfigurationData "NAME") (JR/invoke (JR/fget this :userEmailEventConfigurationInterface) :jm_getName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'UserEmailEventConfigurationData "LISTENER_CLASSPATH") (JR/invoke (JR/fget this :userEmailEventConfigurationInterface) :jm_getEventListenerClassPath_0))
        @l_hashMap))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/sget 'UserEmailEventConfigurationData "NAME")))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :userEmailEventConfigurationInterface) :jm_getName_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :userEmailEventConfigurationInterface) :jm_getEventListenerClassPath_0))
        @l_vector))



