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
;; package org.allbinary.business.init

(ns InitInfo2 (:require-macros [JR]))

(JR/register 'InitInfo2 nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InitInfo2/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :directory nil)
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InitInfo2)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InitInfo2/jstatic_instance)))

    
(defn jm_isTestHtmlPathValid_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :directory) :jm_create_1 @l_value)))
(JR/signature 'InitInfo2 :jm_isTestHtmlPathValid_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_isTestHtmlPathValid_1)

    
(defn jm_isMainPathValid_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :directory) :jm_create_1 @l_value)))
(JR/signature 'InitInfo2 :jm_isMainPathValid_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_isMainPathValid_1)



