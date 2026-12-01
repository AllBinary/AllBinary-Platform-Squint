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
;; package org.allbinary.logic.system.os.linux

(ns LinuxOS (:require-macros [JR]))

(JR/register 'LinuxOS 'GenericOperatingSystem '[])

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
    (GenericOperatingSystem/jinit_0 this) (jinitfields this)
        (JR/fset this :scalable true))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LinuxOS)] (jinit_0 o) o))

    
(defn jm_isAutoHide_0 [this]
  (let []
        true))



