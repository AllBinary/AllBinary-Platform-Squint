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

(ns CommonStrings (:require-macros [JR]))

(JR/register 'CommonStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (CommonStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :EMPTY nil)
  (JR/fdefault this :CREATE_IMAGE nil)
  (JR/fdefault this :PLEASE_WAIT nil)
  (JR/fdefault this :PLEASE_WAIT_FOR_SERVER nil)
  (JR/fdefault this :PERIODS nil)
  (JR/fdefault this :LOADING nil)
  (JR/fdefault this :CONSTRUCTOR nil)
  (JR/fdefault this :START nil)
  (JR/fdefault this :END nil)
  (JR/fdefault this :EXCEPTION nil)
  (JR/fdefault this :EXCEPTION_LABEL nil)
  (JR/fdefault this :CLEANUP nil)
  (JR/fdefault this :INIT nil)
  (JR/fdefault this :CLOSE nil)
  (JR/fdefault this :UP nil)
  (JR/fdefault this :DOWN nil)
  (JR/fdefault this :LEFT nil)
  (JR/fdefault this :RIGHT nil)
  (JR/fdefault this :DIRECTION_NAME nil)
  (JR/fdefault this :CREATE nil)
  (JR/fdefault this :REMOVE nil)
  (JR/fdefault this :UPDATE nil)
  (JR/fdefault this :DELETE nil)
  (JR/fdefault this :delete nil)
  (JR/fdefault this :LOAD nil)
  (JR/fdefault this :SAVE nil)
  (JR/fdefault this :ADD nil)
  (JR/fdefault this :DROP nil)
  (JR/fdefault this :INSERT nil)
  (JR/fdefault this :VISIT nil)
  (JR/fdefault this :START_METHOD_NAME nil)
  (JR/fdefault this :END_METHOD_NAME nil)
  (JR/fdefault this :GET nil)
  (JR/fdefault this :PROCESS nil)
  (JR/fdefault this :GET_INSTANCE nil)
  (JR/fdefault this :GET_LIST nil)
  (JR/fdefault this :RUN nil)
  (JR/fdefault this :START_RUNNABLE nil)
  (JR/fdefault this :RUNNING nil)
  (JR/fdefault this :END_RUNNABLE nil)
  (JR/fdefault this :DISABLE nil)
  (JR/fdefault this :ENABLE nil)
  (JR/fdefault this :SUCCESS nil)
  (JR/fdefault this :FAILURE nil)
  (JR/fdefault this :NOT_IMPLEMENTED nil)
  (JR/fdefault this :UNKNOWN nil)
  (JR/fdefault this :ON_EVENT nil)
  (JR/fdefault this :IS_VALID nil)
  (JR/fdefault this :TOSTRING nil)
  (JR/fdefault this :ADD_LISTENER nil)
  (JR/fdefault this :REMOVE_LISTENER nil)
  (JR/fdefault this :SIZE nil)
    (JR/fset this :EMPTY "Empty")
    (JR/fset this :CREATE_IMAGE "createImage")
    (JR/fset this :PLEASE_WAIT "Please Wait")
    (JR/fset this :PLEASE_WAIT_FOR_SERVER "Please Wait Getting Data From Server...")
    (JR/fset this :PERIODS "...")
    (JR/fset this :LOADING "Loading...")
    (JR/fset this :CONSTRUCTOR "Constructor")
    (JR/fset this :START "Start")
    (JR/fset this :END "End")
    (JR/fset this :EXCEPTION "Exception")
    (JR/fset this :EXCEPTION_LABEL "Exception: ")
    (JR/fset this :CLEANUP "cleanup")
    (JR/fset this :INIT "init")
    (JR/fset this :CLOSE "close")
    (JR/fset this :UP "up")
    (JR/fset this :DOWN "down")
    (JR/fset this :LEFT "left")
    (JR/fset this :RIGHT "right")
    (JR/fset this :DIRECTION_NAME (JR/afrom "String" 1 [(JR/fget this :DOWN) (JR/fget this :LEFT) (JR/fget this :RIGHT) (JR/fget this :UP)]))
    (JR/fset this :CREATE "Create")
    (JR/fset this :REMOVE "Remove")
    (JR/fset this :UPDATE "Update")
    (JR/fset this :DELETE "Delete")
    (JR/fset this :delete "delete")
    (JR/fset this :LOAD "load")
    (JR/fset this :SAVE "save")
    (JR/fset this :ADD "Add")
    (JR/fset this :DROP "Drop")
    (JR/fset this :INSERT "Insert")
    (JR/fset this :VISIT "visit")
    (JR/fset this :START_METHOD_NAME (JR/fget this :START))
    (JR/fset this :END_METHOD_NAME "end")
    (JR/fset this :GET "get")
    (JR/fset this :PROCESS "process")
    (JR/fset this :GET_INSTANCE "getInstance")
    (JR/fset this :GET_LIST "getList")
    (JR/fset this :RUN "run")
    (JR/fset this :START_RUNNABLE "Start Runnable")
    (JR/fset this :RUNNING "Running")
    (JR/fset this :END_RUNNABLE "End Runnable")
    (JR/fset this :DISABLE "disable")
    (JR/fset this :ENABLE "enable")
    (JR/fset this :SUCCESS "Command Success")
    (JR/fset this :FAILURE "Command Failed")
    (JR/fset this :NOT_IMPLEMENTED "Not Implemented")
    (JR/fset this :UNKNOWN "Unknown")
    (JR/fset this :ON_EVENT "onEvent")
    (JR/fset this :IS_VALID "isValid")
    (JR/fset this :TOSTRING "toString")
    (JR/fset this :ADD_LISTENER "addListener")
    (JR/fset this :REMOVE_LISTENER "removeListener")
    (JR/fset this :SIZE "size")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'CommonStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (CommonStrings/jstatic_instance)))



