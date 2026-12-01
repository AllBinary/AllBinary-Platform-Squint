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

(ns TransformInfoData (:require-macros [JR]))

(JR/register 'TransformInfoData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :PARENT nil)
  (JR/fdefault this :MAPPED nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :DESCRIPTION nil)
  (JR/fdefault this :CATEGORY nil)
  (JR/fdefault this :OBJECTFILENAME nil)
  (JR/fdefault this :OBJECT nil)
  (JR/fdefault this :OBJECTCONFIGFILENAME nil)
  (JR/fdefault this :OBJECTCONFIG nil)
  (JR/fdefault this :TEMPLATEFILENAME nil)
  (JR/fdefault this :TEMPLATE nil)
  (JR/fdefault this :DATAFILENAME nil)
  (JR/fdefault this :DATA nil)
  (JR/fdefault this :LABEL nil)
  (JR/fdefault this :OWNER nil)
  (JR/fdefault this :PARTIAL nil)
    (JR/fset this :PARENT "TRANSFORM_INFO_PARENT")
    (JR/fset this :MAPPED "TRANSFORM_INFO_MAPPED")
    (JR/fset this :NAME "TRANSFORM_INFO_NAME")
    (JR/fset this :DESCRIPTION "TRANSFORM_INFO_DESCRIPTION")
    (JR/fset this :CATEGORY "TRANSFORM_INFO_CATEGORY")
    (JR/fset this :OBJECTFILENAME "TRANSFORM_INFO_OBJECTFILENAME")
    (JR/fset this :OBJECT "TRANSFORM_INFO_OBJECT")
    (JR/fset this :OBJECTCONFIGFILENAME "TRANSFORM_INFO_OBJECTCONFIGFILENAME")
    (JR/fset this :OBJECTCONFIG "TRANSFORM_INFO_OBJECTCONFIG")
    (JR/fset this :TEMPLATEFILENAME "TRANSFORM_INFO_TEMPLATEFILENAME")
    (JR/fset this :TEMPLATE "TRANSFORM_INFO_TEMPLATE")
    (JR/fset this :DATAFILENAME "TRANSFORM_INFO_DATAFILENAME")
    (JR/fset this :DATA "TRANSFORM_INFO_DATA")
    (JR/fset this :LABEL "TRANSFORM_INFO_LABEL")
    (JR/fset this :OWNER (str (JR/s "OWNER_") (JR/s (JR/fget this :NAME))))
    (JR/fset this :PARTIAL (str (JR/s "PARTIAL_") (JR/s (JR/fget this :NAME))))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoData)] (jinit_0 o) o))



