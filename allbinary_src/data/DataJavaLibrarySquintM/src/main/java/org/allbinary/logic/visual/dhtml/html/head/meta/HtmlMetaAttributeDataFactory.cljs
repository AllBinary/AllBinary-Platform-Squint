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
;; package org.allbinary.logic.visual.dhtml.html.head.meta

(ns HtmlMetaAttributeDataFactory (:require-macros [JR]))

(JR/register 'HtmlMetaAttributeDataFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HtmlMetaAttributeDataFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :HTTP_EQUIV nil)
  (JR/fdefault this :CONTENT nil)
    (JR/fset this :NAME (HtmlMetaAttributeData/jnew_2 0 "HTMLMETA_ATTRIBUTE_NAME"))
    (JR/fset this :HTTP_EQUIV (HtmlMetaAttributeData/jnew_2 1 "HTMLMETA_ATTRIBUTE_HTTPEQUIV"))
    (JR/fset this :CONTENT (HtmlMetaAttributeData/jnew_2 2 "HTMLMETA_ATTRIBUTE_CONTENT"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HtmlMetaAttributeDataFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HtmlMetaAttributeDataFactory)] (jinit_0 o) o))



