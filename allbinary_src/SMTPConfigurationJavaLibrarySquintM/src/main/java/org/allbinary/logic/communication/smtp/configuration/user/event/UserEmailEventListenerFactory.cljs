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

(ns UserEmailEventListenerFactory (:require-macros [JR]))

(JR/register 'UserEmailEventListenerFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserEmailEventListenerFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [p_abeClientInformation p_userEmailEventConfigurationInterface p_userInterface]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_userEmailEventConfigurationInterface (volatile! p_userEmailEventConfigurationInterface) l_userInterface (volatile! p_userInterface) l_params (volatile! nil) l_classes (volatile! nil)]
        (vreset! l_params (JR/anew "Object" 1 1))
        (vreset! l_classes (JR/anew "Object" 1 1))
        (JR/aset* @l_classes 0 (JR/class-literal 'UserInterface))
        (JR/aset* @l_params 0 @l_userInterface)
        (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation (JR/invoke @l_userEmailEventConfigurationInterface :jm_getEventListenerClassPath_0) @l_classes @l_params)))



