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
;; package org.allbinary.logic.communication.smtp.configuration.server

(ns EmailServerConfigurationMapping (:require-macros [JR]))

(JR/register 'EmailServerConfigurationMapping nil '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :emailServerConfigurationInterface nil)
  this)

    
(defn jinit_1 [this p_emailServerConfigurationInterface]
  (let [ l_emailServerConfigurationInterface (volatile! p_emailServerConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :emailServerConfigurationInterface @l_emailServerConfigurationInterface))
  this)

(defn jnew_1 [p_emailServerConfigurationInterface ]
  (let [o (JR/alloc 'EmailServerConfigurationMapping)] (jinit_1 o p_emailServerConfigurationInterface) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailServerConfigurationData "SERVER") (JR/invoke (JR/fget this :emailServerConfigurationInterface) :jm_getSmtpServer_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailServerConfigurationData "ACCOUNT") (JR/invoke (JR/fget this :emailServerConfigurationInterface) :jm_getAccountName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'EmailServerConfigurationData "PASSWORD") (JR/invoke (JR/fget this :emailServerConfigurationInterface) :jm_getPassword_0))
        @l_hashMap))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/sget 'EmailServerConfigurationData "NAME")))

    
(defn jm_toVector_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/fget this :emailServerConfigurationInterface) :jm_getSmtpServer_0))
        @l_vector))



