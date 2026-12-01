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
;; package org.allbinary.business.context.configuration

(ns ContextConfiguration (:require-macros [JR]))

(JR/register 'ContextConfiguration nil '[ContextConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :emailServerConfigurationInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "ContextConfiguration")
        (JR/invoke this :jm_setEmailServerConfigurationInterface_1 (EmailServerConfiguration/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ContextConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "ContextConfiguration(HashMap)")
        (JR/invoke this :jm_setEmailServerConfigurationInterface_1 (EmailServerConfiguration/jnew_1 @l_hashMap)))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'ContextConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jm_getEmailServerConfigurationInterface_0 [this]
  (let []
        (JR/fget this :emailServerConfigurationInterface)))

    
(defn jm_setEmailServerConfigurationInterface_1 [this p_emailServerConfigurationInterface]
  (let [ l_emailServerConfigurationInterface (volatile! p_emailServerConfigurationInterface)]
        (JR/fset this :emailServerConfigurationInterface @l_emailServerConfigurationInterface)))
(JR/signature 'ContextConfiguration :jm_setEmailServerConfigurationInterface_1 "Lorg/allbinary/logic/communication/smtp/configuration/server/EmailServerConfigurationInterface;" 'jm_setEmailServerConfigurationInterface_1)



