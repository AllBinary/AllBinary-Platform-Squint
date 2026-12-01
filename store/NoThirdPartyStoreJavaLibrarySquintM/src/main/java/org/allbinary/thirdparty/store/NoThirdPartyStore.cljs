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

(ns NoThirdPartyStore (:require-macros [JR]))

(JR/register 'NoThirdPartyStore 'ThirdPartyStore '[])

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
        (ThirdPartyStore/jinit_1 this (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NoThirdPartyStore)] (jinit_0 o) o))

    
(defn jm_authorize_1 [this p_clientInformationInterface]
  (let [ l_clientInformationInterface (volatile! p_clientInformationInterface)]
        (JR/invoke this :jm_setAuthorized_1 true)))
(JR/signature 'NoThirdPartyStore :jm_authorize_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_authorize_1)



