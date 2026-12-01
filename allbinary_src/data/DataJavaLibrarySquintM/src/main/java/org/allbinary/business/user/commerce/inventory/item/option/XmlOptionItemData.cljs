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
;; package org.allbinary.business.user.commerce.inventory.item.option

(ns XmlOptionItemData (:require-macros [JR]))

(JR/register 'XmlOptionItemData nil '[])

(def jsv_XML_FILE_STATUS (atom nil))
(def jsv_OPTION_XML_FILE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_XML_FILE_STATUS [] (JR/ensure-init jclinit-state jclinit) @jsv_XML_FILE_STATUS)
(defn jstatic_set_XML_FILE_STATUS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XML_FILE_STATUS v))
(defn jstatic_OPTION_XML_FILE [] (JR/ensure-init jclinit-state jclinit) @jsv_OPTION_XML_FILE)
(defn jstatic_set_OPTION_XML_FILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_OPTION_XML_FILE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_XML_FILE_STATUS "XMLOPTIONITEM_XML_FILE_STATUS")
    (reset! jsv_OPTION_XML_FILE "XMLOPTIONITEM_OPTION_XML_FILE")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'XmlOptionItemData)] (jinit_0 o) o))



