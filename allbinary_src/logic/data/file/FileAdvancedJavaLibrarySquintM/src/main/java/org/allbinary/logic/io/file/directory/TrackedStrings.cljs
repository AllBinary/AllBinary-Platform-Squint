;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2026 AllBinary 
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
;; package org.allbinary.logic.io.file.directory

(ns TrackedStrings (:require-macros [JR]))

(JR/register 'TrackedStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TrackedStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :TARGET_PATH_WINDOWS nil)
  (JR/fdefault this :TARGET_PATH_UNIX nil)
  (JR/fdefault this :HTML_TEMP nil)
  (JR/fdefault this :APPLICATION nil)
  (JR/fdefault this :APP nil)
  (JR/fdefault this :GIT_COMMAND nil)
  (JR/fdefault this :CHANGE_DIRECTORY_OPTION nil)
  (JR/fdefault this :LIST_FILES_COMMAND nil)
  (JR/fdefault this :ERROR_UNMATCH_OPTION nil)
  (JR/fdefault this :PATHSPEC_SEPARATOR nil)
  (JR/fdefault this :SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE nil)
    (JR/fset this :TARGET_PATH_WINDOWS "\\target\\")
    (JR/fset this :TARGET_PATH_UNIX "/target/")
    (JR/fset this :HTML_TEMP "HTMLTemp")
    (JR/fset this :APPLICATION "Application")
    (JR/fset this :APP "\\app")
    (JR/fset this :GIT_COMMAND "git")
    (JR/fset this :CHANGE_DIRECTORY_OPTION "-C")
    (JR/fset this :LIST_FILES_COMMAND "ls-files")
    (JR/fset this :ERROR_UNMATCH_OPTION "--error-unmatch")
    (JR/fset this :PATHSPEC_SEPARATOR "--")
    (JR/fset this :SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE "-z")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TrackedStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TrackedStrings/jstatic_instance)))



