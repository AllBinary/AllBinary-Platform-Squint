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
;; package dynamic

(ns NativeLibraryHelper (:require-macros [JR]))

(JR/register 'NativeLibraryHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :library nil)
  this)

    
(defn jinit_1 [this p_library]
  (let [ l_library (volatile! p_library)]
    nil (jinitfields this)
        (JR/fset this :library @l_library))
  this)

(defn jnew_1 [p_library ]
  (let [o (JR/alloc 'NativeLibraryHelper)] (jinit_1 o p_library) o))

    
(defn jm_load_0 [this]
  (let []
        (JR/jni-system-load "loadLibrary" (JR/fget this :library))))



