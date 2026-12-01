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
;; package org.allbinary.business.user.commerce.money.payment.types

(ns AuthorizationTypeFactory (:require-macros [JR]))

(JR/register 'AuthorizationTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AuthorizationTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NONE nil)
  (JR/fdefault this :VOICE nil)
  (JR/fdefault this :RETINAL nil)
  (JR/fdefault this :IMAGE nil)
  (JR/fdefault this :DNA nil)
  (JR/fdefault this :PRINT nil)
  (JR/fdefault this :CHIP nil)
    (JR/fset this :NONE (AuthorizationType/jnew_1 "None"))
    (JR/fset this :VOICE (AuthorizationType/jnew_1 "Voice"))
    (JR/fset this :RETINAL (AuthorizationType/jnew_1 "Retinal"))
    (JR/fset this :IMAGE (AuthorizationType/jnew_1 "Image"))
    (JR/fset this :DNA (AuthorizationType/jnew_1 "DNA"))
    (JR/fset this :PRINT (AuthorizationType/jnew_1 "Print"))
    (JR/fset this :CHIP (AuthorizationType/jnew_1 "Chip"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AuthorizationTypeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AuthorizationTypeFactory/jstatic_instance)))



