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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfosData (:require-macros [JR]))

(JR/register 'TransformInfosData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfosData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :GROUP nil)
  (JR/fdefault this :ALL nil)
  (JR/fdefault this :PREVIEW nil)
  (JR/fdefault this :SMALL_PREVIEW nil)
    (JR/fset this :NAME "TRANSFORM_INFOS_NAME")
    (JR/fset this :GROUP "TRANSFORM_INFOS_GROUP")
    (JR/fset this :ALL "TRANSFORM_INFOS_ALL")
    (JR/fset this :PREVIEW "TRANSFORM_INFOS_PREVIEW")
    (JR/fset this :SMALL_PREVIEW "TRANSFORM_INFOS_SMALL_PREVIEW")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfosData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfosData/jstatic_instance)))



