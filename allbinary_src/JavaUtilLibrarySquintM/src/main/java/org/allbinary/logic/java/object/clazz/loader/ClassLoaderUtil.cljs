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
;; package org.allbinary.logic.java.anyType.clazz.loader

(ns ClassLoaderUtil (:require-macros [JR]))

(JR/register 'ClassLoaderUtil nil '[])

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
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ClassLoaderUtil)] (jinit_0 o) o))

    
(defn jm_getName_1 [p_anyType]
  (let [this nil l_anyType (volatile! p_anyType) l_classLoader (volatile! nil)](JR/method
        (vreset! l_classLoader (JR/invoke (JR/class-name @l_anyType) :jm_getClassLoader_0))
        (if (some? @l_classLoader)
            (do
            (JR/jreturn (str (JR/s "ClassLoader: ") (JR/s (JR/class-name @l_classLoader))))))
        (JR/jthrow (JR/jvm-new java.lang.Exception "Unable to get ClassLoader")))))



