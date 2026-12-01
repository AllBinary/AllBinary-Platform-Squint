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
;; package org.allbinary.thirdparty.store

(ns ThirdPartyStore (:require-macros [JR]))

(JR/register 'ThirdPartyStore nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :authorized false)
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :name @l_name))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'ThirdPartyStore)] (jinit_1 o p_name) o))

    
(defn jm_authorize_1 [this p_clientInformationInterface]
  (let [ l_clientInformationInterface (volatile! p_clientInformationInterface)]
        nil))
(JR/signature 'ThirdPartyStore :jm_authorize_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_authorize_1)

    
(defn jm_isAuthorized_0 [this]
  (let []
        (JR/fget this :authorized)))

    
(defn jm_setAuthorized_1 [this p_authorized]
  (let [ l_authorized (volatile! p_authorized)]
        (JR/fset this :authorized @l_authorized)))
(JR/signature 'ThirdPartyStore :jm_setAuthorized_1 "Z" 'jm_setAuthorized_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))



