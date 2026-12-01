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
;; package org.allbinary.logic.system.loader

(ns NativeLibraryClassLoader (:require-macros [JR]))

(JR/register 'NativeLibraryClassLoader 'java.lang.ClassLoader '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :message nil)
    (JR/fset this :message "This Class Loader Does Not Load Classes - Only For Loading and Unloading of Native Libraries")
  this)

    
(defn jinit_1 [this p_parent]
  (let [ l_parent (volatile! p_parent)]
        (JR/jsuper-init this 'java.lang.ClassLoader [@l_parent]) (jinitfields this))
  this)

(defn jnew_1 [p_parent ]
  (let [o (JR/alloc 'NativeLibraryClassLoader)] (jinit_1 o p_parent) o))



