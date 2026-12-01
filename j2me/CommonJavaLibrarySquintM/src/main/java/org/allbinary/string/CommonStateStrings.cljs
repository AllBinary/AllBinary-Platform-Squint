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
;; package org.allbinary.string

(ns CommonStateStrings (:require-macros [JR]))

(JR/register 'CommonStateStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CommonStateStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :CONTEXT nil)
  (JR/fdefault this :FINISH nil)
  (JR/fdefault this :CREATE nil)
  (JR/fdefault this :START nil)
  (JR/fdefault this :RESTART nil)
  (JR/fdefault this :RESUME nil)
  (JR/fdefault this :PAUSE nil)
  (JR/fdefault this :STOP nil)
  (JR/fdefault this :DESTROY nil)
  (JR/fdefault this :BIND nil)
  (JR/fdefault this :ON_SAVE_INSTANCE_STATE nil)
  (JR/fdefault this :ON_START_COMMAND nil)
    (JR/fset this :CONTEXT "Context: ")
    (JR/fset this :FINISH "finish")
    (JR/fset this :CREATE "onCreate")
    (JR/fset this :START "onStart")
    (JR/fset this :RESTART "onRestart")
    (JR/fset this :RESUME "onResume")
    (JR/fset this :PAUSE "onPause")
    (JR/fset this :STOP "onStop")
    (JR/fset this :DESTROY "onDestroy")
    (JR/fset this :BIND "onBind")
    (JR/fset this :ON_SAVE_INSTANCE_STATE "onSaveInstanceState")
    (JR/fset this :ON_START_COMMAND "onStartCommand")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CommonStateStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CommonStateStrings/jstatic_instance)))



