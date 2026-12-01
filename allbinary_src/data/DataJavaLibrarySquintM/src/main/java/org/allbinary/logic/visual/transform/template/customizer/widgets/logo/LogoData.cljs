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
;; package org.allbinary.logic.visual.transform.template.customizer.widgets.logo

(ns LogoData (:require-macros [JR]))

(JR/register 'LogoData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LogoData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :IMAGEPATH nil)
  (JR/fdefault this :IMAGEFILENAME nil)
  (JR/fdefault this :IMAGE nil)
    (JR/fset this :NAME "LOGO_NAME")
    (JR/fset this :IMAGEPATH "LOGO_IMAGE_PATH")
    (JR/fset this :IMAGEFILENAME "LOGO_IMAGE_FILE_NAME")
    (JR/fset this :IMAGE "LOGO_IMAGE")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LogoData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogoData)] (jinit_0 o) o))



