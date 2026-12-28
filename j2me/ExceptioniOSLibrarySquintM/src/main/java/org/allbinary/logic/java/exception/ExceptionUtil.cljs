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
;; package org.allbinary.logic.java.exception

;;ActualPlatform
(ns ExceptionUtil (:require-macros [JR]))

(JR/register 'ExceptionUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ExceptionUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :PRETEND_EXCEPTION nil)
  (JR/fdefault this :NONE nil)
    (JR/fset this :PRETEND_EXCEPTION (JR/jvm-new java.lang.Exception "Not Really An Exception"))
    (JR/fset this :NONE "No Stack Trace")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ExceptionUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ExceptionUtil)] (jinit_0 o) o))

    
(defn jm_getStackTrace_1 [this p_e]
  (let [ l_e p_e l_bs (volatile! nil) l_output (volatile! nil)](JR/method
        (if (some? l_e)
            (do
            (vreset! l_bs (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/invoke l_e :jm_printStackTrace_0)
            (vreset! l_output (JR/to-string-of @l_bs))
            (if (some? @l_output)
                (do
                (JR/jreturn (JR/new-string @l_output))))))
        (JR/fget this :NONE))))
(JR/signature 'ExceptionUtil :jm_getStackTrace_1 "Ljava/lang/Throwable;" 'jm_getStackTrace_1)



