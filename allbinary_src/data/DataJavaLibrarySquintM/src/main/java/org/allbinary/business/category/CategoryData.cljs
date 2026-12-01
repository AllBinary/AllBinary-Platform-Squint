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
;; package org.allbinary.business.category

(ns CategoryData (:require-macros [JR]))

(JR/register 'CategoryData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CategoryData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :PARENT nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :PATH nil)
  (JR/fdefault this :LABEL nil)
  (JR/fdefault this :VIEW nil)
  (JR/fdefault this :LEVEL nil)
  (JR/fdefault this :REQUEST nil)
  (JR/fdefault this :ROOTCATEGORY nil)
  (JR/fdefault this :UNCRYPTED_EXTENSION nil)
  (JR/fdefault this :ENCRYPTED_EXTENSION nil)
    (JR/fset this :PARENT "CATEGORY_PARENT")
    (JR/fset this :NAME "CATEGORY_NAME")
    (JR/fset this :PATH "CATEGORY_PATH")
    (JR/fset this :LABEL "CATEGORY_LABEL")
    (JR/fset this :VIEW "CATEGORY_VIEW_CATEGORY")
    (JR/fset this :LEVEL "CATEGORY_LEVEL")
    (JR/fset this :REQUEST "request")
    (JR/fset this :ROOTCATEGORY "Category")
    (JR/fset this :UNCRYPTED_EXTENSION (JR/fget (JR/scall 'CommonDataFileStrings :jm_getInstance_0) :UNCRYPTED_EXTENSION))
    (JR/fset this :ENCRYPTED_EXTENSION (JR/fget (JR/scall 'CommonDataFileStrings :jm_getInstance_0) :ENCRYPTED_EXTENSION))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CategoryData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CategoryData)] (jinit_0 o) o))



