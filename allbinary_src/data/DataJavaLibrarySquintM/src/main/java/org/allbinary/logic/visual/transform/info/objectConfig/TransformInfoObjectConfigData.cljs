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
;; package org.allbinary.logic.visual.transform.info.objectConfig

(ns TransformInfoObjectConfigData (:require-macros [JR]))

(JR/register 'TransformInfoObjectConfigData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoObjectConfigData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :VARKEY nil)
  (JR/fdefault this :UNCRYPTED_EXTENSION nil)
  (JR/fdefault this :ENCRYPTED_EXTENSION nil)
    (JR/fset this :NAME "OBJECTCONFIG_NAME")
    (JR/fset this :VARKEY "$")
    (JR/fset this :UNCRYPTED_EXTENSION (JR/fget (JR/scall 'CommonDataFileStrings :jm_getInstance_0) :UNCRYPTED_EXTENSION))
    (JR/fset this :ENCRYPTED_EXTENSION (JR/fget (JR/scall 'CommonDataFileStrings :jm_getInstance_0) :ENCRYPTED_EXTENSION))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoObjectConfigData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoObjectConfigData)] (jinit_0 o) o))



